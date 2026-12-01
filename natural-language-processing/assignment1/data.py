"""NSMC(Naver Sentiment Movie Corpus) 로딩 및 전처리 유틸리티.

정답 코드가 이미 채워져 있음 — 구현 대신 분석 리포트 제출 대상.
"""
import os
import re
import urllib.request
from collections import Counter

import torch
from torch.utils.data import Dataset

NSMC_TRAIN_URL = "https://raw.githubusercontent.com/e9t/nsmc/master/ratings_train.txt"
NSMC_VALID_URL = "https://raw.githubusercontent.com/e9t/nsmc/master/ratings_test.txt"

PAD_TOKEN = "<pad>"
UNK_TOKEN = "<unk>"
PAD_IDX = 0
UNK_IDX = 1


def download_nsmc(data_dir="data"):
    """NSMC train/validation 파일을 data_dir에 다운로드 (이미 있으면 재사용).

    validation은 NSMC 원본의 ratings_test.txt.

    Returns:
        (train_path, valid_path)
    """
    os.makedirs(data_dir, exist_ok=True)
    paths = {}
    for name, url in [
        ("ratings_train.txt", NSMC_TRAIN_URL),
        ("ratings_test.txt", NSMC_VALID_URL),
    ]:
        path = os.path.join(data_dir, name)
        if not os.path.exists(path):
            print(f"Downloading {name} ...")
            urllib.request.urlretrieve(url, path)
        paths[name] = path
    return paths["ratings_train.txt"], paths["ratings_test.txt"]


def load_nsmc(path):
    """tsv 파일(id\\tdocument\\tlabel)을 읽어 (문장 리스트, 라벨 리스트)로 반환.

    빈 문장은 제외.
    """
    sentences, labels = [], []
    with open(path, encoding="utf-8") as f:
        next(f)  # header 건너뛰기
        for line in f:
            parts = line.rstrip("\n").split("\t")
            if len(parts) != 3:
                continue
            _, document, label = parts
            if not document.strip():
                continue
            sentences.append(document)
            labels.append(int(label))
    return sentences, labels


def simple_tokenize(sentence):
    """기본 제공 tokenizer: 한글/영문/숫자 이외 문자를 공백으로 치환한 뒤 공백 기준 분리.

    과제에서는 이 tokenizer를 그대로 사용 (형태소 분석기 등으로 교체하지 않음).
    """
    sentence = re.sub(r"[^가-힣a-zA-Z0-9\s]", " ", sentence)
    return sentence.strip().split()


def build_vocab(tokenized_sentences, min_freq=2, max_size=30000):
    """token frequency를 세어 vocab(dict: token -> index) 생성.

    Returns:
        dict: token(str) -> index(int)
    """
    counter = Counter()
    for tokens in tokenized_sentences:
        counter.update(tokens)

    vocab = {PAD_TOKEN: PAD_IDX, UNK_TOKEN: UNK_IDX}
    for token, freq in counter.most_common():
        if freq < min_freq:
            continue
        if len(vocab) >= max_size:
            break
        vocab[token] = len(vocab)
    return vocab


def encode(tokens, vocab, max_len):
    """token list를 vocab index list로 변환하고 max_len에 맞춰 pad/truncate.

    Returns:
        list[int], length == max_len
    """
    ids = [vocab.get(token, UNK_IDX) for token in tokens]
    ids = ids[:max_len]
    ids = ids + [PAD_IDX] * (max_len - len(ids))
    return ids


class NSMCDataset(Dataset):
    """문장을 index 시퀀스로 변환해 (input, label) 쌍을 돌려주는 Dataset."""

    def __init__(self, sentences, labels, vocab, max_len):
        self.sentences = sentences
        self.labels = labels
        self.vocab = vocab
        self.max_len = max_len

    def __len__(self):
        return len(self.sentences)

    def __getitem__(self, idx):
        tokens = simple_tokenize(self.sentences[idx])
        ids = encode(tokens, self.vocab, self.max_len)
        x = torch.tensor(ids, dtype=torch.long)
        y = torch.tensor(self.labels[idx], dtype=torch.long)
        return x, y
