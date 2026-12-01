"""공통 유틸리티: seed 고정, 평가지표 계산, pretrained embedding 로딩 (gensim).

정답 코드가 이미 채워져 있음 (구현 대상 아님).
"""
import random

import numpy as np
import torch
from gensim.models import KeyedVectors
from sklearn.metrics import f1_score

from data import PAD_IDX


def set_seed(seed=42):
    random.seed(seed)
    np.random.seed(seed)
    torch.manual_seed(seed)
    torch.cuda.manual_seed_all(seed)


def compute_metrics(preds, labels):
    """Accuracy와 (binary) F1-score를 계산해 dict로 반환 (정답 코드 제공).

    Args:
        preds, labels: 0/1 값을 갖는 1차원 배열(list/np.array/tensor)

    Returns:
        {"accuracy": float, "f1": float}  (F1은 positive class = 1 기준)
    """
    preds = np.asarray(preds)
    labels = np.asarray(labels)
    accuracy = float((preds == labels).mean())
    f1 = float(f1_score(labels, preds, average="binary"))
    return {"accuracy": accuracy, "f1": f1}


def load_pretrained_embeddings(vocab, embed_dim, w2v_path):
    """gensim으로 pretrained word2vec 벡터(ko_word2vec.bin)를 vocab 순서에 맞춰 로딩.

    CNN-static / CNN-non-static 실험에 사용 (정답 코드 제공).
    vocab의 token 중 pretrained 벡터가 있는 것은 그 벡터로, 없는 것은 무작위 초기화
    값으로 채우고, PAD는 0 벡터로 둠.

    Returns:
        torch.FloatTensor, shape (len(vocab), embed_dim)
    """
    wv = KeyedVectors.load_word2vec_format(w2v_path, binary=True)

    # pretrained 벡터가 없는 token은 무작위 초기화. torch.randn(표준편차 1)을 그대로 쓰면
    # pretrained 벡터(ko_word2vec.bin은 표준편차 약 0.69)와 크기가 달라져 초기 학습이
    # 한쪽에 치우치므로, pretrained 벡터의 표준편차에 맞춰 scale (Kim, 2014와 같은 방식)
    embeddings = torch.randn(len(vocab), embed_dim) * float(wv.vectors.std())
    embeddings[PAD_IDX] = torch.zeros(embed_dim)

    hit = 0
    for token, idx in vocab.items():
        if token in wv and len(wv[token]) == embed_dim:
            embeddings[idx] = torch.tensor(wv[token], dtype=torch.float)
            hit += 1
    print(f"pretrained embedding coverage: {hit}/{len(vocab)}")

    return embeddings
