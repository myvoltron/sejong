"""CNN 문장 분류기(NSMC) 학습 스크립트.

사용 예 (제공된 ko_word2vec.bin을 이 스크립트와 같은 디렉터리에 둘 것):
    python train.py                                # CNN-non-static (기본값)
    python train.py --embedding_mode static
    python train.py --embedding_mode rand
    python train.py --w2v_path path/to/ko_word2vec.bin

TODO (9)~(12)만 구현 대상 (나머지 전체 파이프라인은 구현 완료 상태).
"""
import argparse
import os

import torch
import torch.nn as nn
import torch.nn.functional as F
from torch.utils.data import DataLoader

from data import NSMCDataset, build_vocab, download_nsmc, encode, load_nsmc, simple_tokenize
from model import TextCNN
from utils import compute_metrics, load_pretrained_embeddings, set_seed

# TODO (12): 직접 작성한 영화 리뷰 5개 입력 (긍정/부정을 섞어서)
MY_REVIEWS = [
    "",
    "",
    "",
    "",
    "",
]


def parse_args():
    parser = argparse.ArgumentParser()
    parser.add_argument(
        "--embedding_mode",
        choices=["rand", "static", "non-static"],
        default="non-static",
        help="embedding setting to compare: CNN-rand / CNN-static / CNN-non-static",
    )
    parser.add_argument(
        "--w2v_path",
        type=str,
        default="ko_word2vec.bin",
        help="path to the provided pretrained word2vec (gensim binary format)",
    )
    parser.add_argument(
        "--embed_dim", type=int, default=200, help="must match the vector dimension of ko_word2vec.bin"
    )
    parser.add_argument("--num_filters", type=int, default=100)
    parser.add_argument("--filter_sizes", type=int, nargs="+", default=[3, 4, 5])
    parser.add_argument("--dropout", type=float, default=0.5)
    parser.add_argument("--max_len", type=int, default=40)
    parser.add_argument("--min_freq", type=int, default=2)
    parser.add_argument("--batch_size", type=int, default=50)
    parser.add_argument("--lr", type=float, default=1e-3)
    parser.add_argument("--epochs", type=int, default=10)
    parser.add_argument("--seed", type=int, default=42)
    parser.add_argument("--data_dir", type=str, default="data")
    return parser.parse_args()


def train_one_epoch(model, loader, optimizer, criterion, device):
    model.train()
    total_loss = 0.0
    for x, y in loader:
        x, y = x.to(device), y.to(device)

        # TODO (9): 한 mini-batch에 대한 학습 step 구현
        #   1. 이전 step에서 누적된 gradient 초기화
        #   2. forward pass: model에 입력 x를 넣어 logits 계산
        #   3. logits와 정답 y로 loss 계산 (criterion 사용)
        #   4. backward pass: loss에 대한 각 parameter의 gradient 계산
        #   5. 계산된 gradient로 optimizer가 parameter 갱신
        loss = None  # <- 위 5단계 구현 후 loss 변수에 스칼라 tensor 대입

        total_loss += loss.item() * x.size(0)
    return total_loss / len(loader.dataset)


@torch.no_grad()
def evaluate(model, loader, device):
    model.eval()
    all_preds, all_labels = [], []
    for x, y in loader:
        x = x.to(device)

        # TODO (10): logits을 계산하고 argmax로 예측 class를 구해
        #            all_preds, all_labels 리스트에 누적
        #   (all_labels에는 y를 그대로 CPU list/array로 누적)

        pass

    return compute_metrics(all_preds, all_labels)


@torch.no_grad()
def predict_reviews(model, sentences, vocab, max_len, device):
    """직접 입력한 문장 리스트의 감성(0: 부정, 1: 긍정)과 긍정 확률을 예측하고 출력.

    Returns:
        list of (label: int, pos_prob: float), 입력 문장 순서와 동일
    """
    model.eval()

    # TODO (11): 입력 문장을 모델 입력 tensor로 변환해 예측
    #   1. 각 문장을 simple_tokenize -> encode(tokens, vocab, max_len)로 index 시퀀스 변환
    #   2. (num_sentences, max_len) LongTensor로 만들어 device로 이동
    #   3. model(x)로 logits 계산 -> F.softmax(..., dim=1)로 확률 변환
    #   4. argmax로 예측 class, 확률의 [:, 1]로 긍정 확률을 구해
    #      (label, pos_prob) 튜플을 results 리스트에 추가
    results = []  # <- 이 부분 구현

    for sentence, (label, pos_prob) in zip(sentences, results):
        name = "positive" if label == 1 else "negative"
        print(f"[{name}] P(positive)={pos_prob:.4f} | {sentence}")
    return results


def main():
    args = parse_args()
    assert os.path.exists(args.w2v_path), f"{args.w2v_path} not found. Please upload it first."

    set_seed(args.seed)
    device = torch.device("cuda" if torch.cuda.is_available() else "cpu")
    print(f"device: {device}, embedding_mode: {args.embedding_mode}")

    train_path, valid_path = download_nsmc(args.data_dir)
    train_sentences, train_labels = load_nsmc(train_path)
    valid_sentences, valid_labels = load_nsmc(valid_path)

    tokenized = [simple_tokenize(s) for s in train_sentences]
    vocab = build_vocab(tokenized, min_freq=args.min_freq)
    print(f"vocab size: {len(vocab)}")

    train_set = NSMCDataset(train_sentences, train_labels, vocab, args.max_len)
    valid_set = NSMCDataset(valid_sentences, valid_labels, vocab, args.max_len)
    train_loader = DataLoader(train_set, batch_size=args.batch_size, shuffle=True)
    valid_loader = DataLoader(valid_set, batch_size=args.batch_size)

    pretrained = None
    freeze = False
    if args.embedding_mode != "rand":
        pretrained = load_pretrained_embeddings(vocab, args.embed_dim, args.w2v_path)
        freeze = args.embedding_mode == "static"

    model = TextCNN(
        vocab_size=len(vocab),
        embed_dim=args.embed_dim,
        num_classes=2,
        filter_sizes=args.filter_sizes,
        num_filters=args.num_filters,
        dropout=args.dropout,
        pretrained_embeddings=pretrained,
        freeze_embeddings=freeze,
    ).to(device)

    criterion = nn.CrossEntropyLoss()
    optimizer = torch.optim.Adam(model.parameters(), lr=args.lr)

    for epoch in range(1, args.epochs + 1):
        train_loss = train_one_epoch(model, train_loader, optimizer, criterion, device)
        metrics = evaluate(model, valid_loader, device)
        print(
            f"[epoch {epoch}] train_loss={train_loss:.4f} "
            f"valid_acc={metrics['accuracy']:.4f} valid_f1={metrics['f1']:.4f}"
        )

    predict_reviews(model, MY_REVIEWS, vocab, args.max_len, device)


if __name__ == "__main__":
    main()
