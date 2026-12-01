# 자연어처리

## 과제 1: CNN 문장 분류

[assignment1](assignment1/)은 NSMC 영화 리뷰의 감성을 분류하는 TextCNN 실습입니다.

| 파일 | 역할 |
|---|---|
| `data.py` | NSMC 다운로드, 전처리와 데이터셋 구성 |
| `model.py` | TextCNN 모델 실습 |
| `train.py` | 학습·평가·직접 작성한 리뷰 예측 실습 |
| `utils.py` | 시드 설정, 임베딩 로딩, 평가 지표 |
| `requirements.txt` | PyTorch, NumPy, scikit-learn, gensim 의존성 |

## 준비와 실행

**미완성 과제 원본입니다.** `model.py`의 TODO 1~8과 `train.py`의 TODO 9~12를 구현해야 학습과 평가가 동작합니다. `None`과 `pass`로 남은 부분을 그대로 보존했습니다.

Python 3 환경에서 `assignment1` 디렉터리를 작업 디렉터리로 사용합니다.

```sh
python3 -m venv .venv
. .venv/bin/activate
python3 -m pip install -r requirements.txt
# TODO 구현과 외부 임베딩 파일 준비 후 실행
python3 train.py --w2v_path /path/to/ko_word2vec.bin
```

- 제공된 `ko_word2vec.bin`은 이 저장소에 없습니다. 기본 임베딩 차원은 200이며 별도로 준비해야 합니다.
- 원본 `train.py`는 `rand` 모드에서도 임베딩 파일의 존재를 먼저 검사합니다.
- NSMC는 `data.py`가 실행 중 외부에서 다운로드합니다. 데이터셋과 학습 결과는 포함하지 않았습니다.
- 의존성 버전은 원본 목록을 유지했으며 설치와 모델 학습은 수행하지 않았습니다.

## 검증 범위

Python 소스 4개의 구문과 원본과의 파일 해시 일치를 확인했습니다. 모델 학습, 데이터 다운로드와 예측은 수행하지 않았습니다.
