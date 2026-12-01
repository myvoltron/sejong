"""Kim (2014), "Convolutional Neural Networks for Sentence Classification" 스타일
Sentence CNN 모델.

구조: Embedding -> {Conv1d(kernel=h) -> ReLU -> Max-over-time Pooling}_{h in filter_sizes}
      -> concat -> Dropout -> Fully-connected -> logits

TODO 표시 부분만 구현 대상.
"""
import torch
import torch.nn as nn
import torch.nn.functional as F


class TextCNN(nn.Module):
    def __init__(
        self,
        vocab_size,
        embed_dim=128,
        num_classes=2,
        filter_sizes=(3, 4, 5),
        num_filters=100,
        dropout=0.5,
        pretrained_embeddings=None,
        freeze_embeddings=False,
        pad_idx=0,
    ):
        """
        Args:
            pretrained_embeddings: None이면 CNN-rand.
                torch.FloatTensor (vocab_size, embed_dim)가 주어지면
                CNN-static(freeze_embeddings=True) 또는
                CNN-non-static(freeze_embeddings=False)으로 동작.
        """
        super().__init__()

        # TODO (1): embedding layer 생성
        if pretrained_embeddings is not None:
            # pretrained_embeddings가 주어지면 nn.Embedding.from_pretrained(...) 사용,
            # freeze 인자를 freeze_embeddings 값으로 설정
            self.embedding = None  # <- 이 부분 구현
        else:
            # 주어지지 않으면 nn.Embedding(vocab_size, embed_dim, padding_idx=pad_idx)로
            # 무작위 초기화 (CNN-rand)
            self.embedding = None  # <- 이 부분 구현

        # TODO (2): filter_sizes 각각에 대한 1D convolution을 nn.ModuleList로 생성
        #   - in_channels = embed_dim, out_channels = num_filters, kernel_size = h
        #   - nn.Conv1d의 입력 shape은 (batch, embed_dim, seq_len)이어야 함에 유의
        self.convs = None  # <- 이 부분 구현

        self.dropout = nn.Dropout(dropout)

        # TODO (3): fully-connected layer 생성
        #   - in_features = num_filters * len(filter_sizes)
        #   - out_features = num_classes
        self.fc = None  # <- 이 부분 구현

    def forward(self, x):
        """
        Args:
            x: LongTensor, shape (batch, seq_len) — token index 시퀀스
        Returns:
            logits: FloatTensor, shape (batch, num_classes)
        """
        # TODO (4): embedding lookup
        #   x: (batch, seq_len) -> embedded: (batch, seq_len, embed_dim)
        embedded = None

        # TODO (5): Conv1d 입력 형식에 맞게 축 순서 변경
        #   (batch, seq_len, embed_dim) -> (batch, embed_dim, seq_len)
        embedded = None

        # TODO (6): 각 conv layer에 대해 conv -> ReLU -> max-over-time pooling 수행
        #   conv(embedded): (batch, num_filters, seq_len - h + 1)
        #   max-over-time pooling: 마지막 축(시간축)에서 최댓값 -> (batch, num_filters)
        #   각 filter size 결과를 pooled 리스트에 append
        pooled = []

        # TODO (7): pooled의 원소들을 이어붙여(concat) 하나의 feature vector로 생성
        #   결과 shape: (batch, num_filters * len(filter_sizes))
        features = None

        features = self.dropout(features)

        # TODO (8): fully-connected layer를 통과시켜 logits 계산
        logits = None

        return logits
