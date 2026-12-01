# 공개키 암호학

암호학 수업의 실습과 과제 원본입니다. 기존 과제 1~5와 실습을 유지하고, 로컬에 남아 있던 실습 6과 과제 6~8의 소스·필수 JSON 데이터를 추가했습니다.

## 자료

| 디렉터리 | 내용 |
|---|---|
| `public_key_cryptography_assignment_1` ~ `public_key_cryptography_assignment_5` | 기존 암호 구현 과제 |
| [실습 6](public_key_cryptography_exercise_6/) | 원시근 탐색, Diffie–Hellman, 미완성 ElGamal 실습 |
| [과제 6](public_key_cryptography_assignment_6/) | Diffie–Hellman 키 교환과 Caesar 암호 GUI |
| [과제 7](public_key_cryptography_assignment_7/) | ElGamal 암호화·복호화 GUI |
| [과제 8](public_key_cryptography_assignment_8/) | RSA 암호화·복호화 GUI |

## 추가 자료 실행

Python 3와 표준 라이브러리를 사용합니다. 과제 6~8의 GUI에는 Tkinter와 그래픽 환경이 필요합니다. 사용 중인 Python에서 `python3 -m tkinter`로 Tkinter 설치 여부를 확인할 수 있습니다.

각 과제 디렉터리를 작업 디렉터리로 사용합니다. 과제 6·7은 같은 디렉터리의 `modp_groups.json`을 상대경로로 읽습니다.

```sh
cd public_key_cryptography_assignment_6
python3 main.py
```

과제 7·8도 해당 디렉터리에서 `python3 main.py`로 실행합니다. 실습 6의 `primitive_roots.py`와 `diffie_hellman.py`는 각각 `python3`로 실행하고 콘솔에 값을 입력합니다.

## 원본 상태와 검증

- 실습 6의 `elgamal.py`는 50행의 `plaintext = y_2 *`가 미완성이라 구문 오류가 납니다. 과제 원본 보존을 위해 수정하지 않았으며 현재 실행할 수 없습니다.
- 추가 Python 소스 12개 중 11개는 구문 검사를 통과했고, 나머지 1개는 위의 원본 구문 오류를 확인했습니다. JSON 데이터 2개도 형식을 검사했습니다.
- 원본과 복사본의 해시가 같은지 확인했습니다. GUI 실행과 암호 연산의 동작 검증은 수행하지 않았습니다.
- 컴파일 실행파일, Python 캐시와 제출 ZIP은 포함하지 않았습니다.
