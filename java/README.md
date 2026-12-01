# 문제해결 및 실습 JAVA

Java 컬렉션, Swing, 이벤트 처리, 스레드 관련 실습과 문제 풀이입니다. 프로젝트별 소스와 실행에 쓰이는 이미지를 원래 구조로 보존했습니다.

## 프로젝트

| 프로젝트 | 내용 | 소스 수 |
|---|---|---:|
| [final-exam-study](final-exam-study/) | 장별 연습과 퀴즈, 기말 대비 실습 | 73 |
| [AM20011705](AM20011705/) | AM01~AM04 실습, 이미지 리소스 | 4 |
| [Quiz11_20011705](Quiz11_20011705/) | Swing과 스레드 퀴즈 | 1 |
| [myownproject](myownproject/) | 모듈 기반 사전 검색 연습 | 2 |
| [local-practice](local-practice/) | PrintShop 및 텍스트 파일 입력 연습 | 2 |

각 프로젝트는 독립적으로 컴파일합니다. 같은 이름의 보조 클래스와 프로젝트별 필수 이미지는 해당 프로젝트에 유지했습니다. Eclipse 설정과 컴파일된 `.class` 파일은 포함하지 않습니다.

## 컴파일과 실행

JDK 21과 24에서 확인했습니다. `final-exam-study`의 `chap09_10/WestGridFrame.java`, `chap10_06/AdvancedListenerPractice.java`에는 JDK 24의 `java.lang.classfile.instruction` import가 있어 원본 전체를 검사하려면 JDK 24가 필요합니다.

`AM20011705` 디렉터리에서 다음과 같이 실행합니다. `javac`와 `java`는 같은 JDK를 사용하세요.

```sh
out=$(mktemp -d)
find src -name '*.java' > "$out/sources.txt"
javac -encoding UTF-8 -d "$out" @"$out/sources.txt"
java -cp "$out" AM01.JCAM20011705E1
```

이미지는 `images/` 상대경로로 읽으므로 프로젝트 루트를 작업 디렉터리로 사용합니다. AM02~AM04도 같은 출력 디렉터리에서 해당 패키지의 메인 클래스로 실행할 수 있습니다. Swing 프로그램 실행에는 그래픽 환경이 필요합니다.

`Quiz11_20011705`도 같은 방식으로 컴파일하고 `java -cp "$out" JC20011705Q11`로 실행합니다. `myownproject`는 모듈을 포함해 컴파일한 뒤 `java --module-path "$out" -m myownproject/myownproject.practice`로 실행합니다.

### final-exam-study의 대체 구현

`src/Quiz12/JC20011705Q12.java`와 `src/Quiz12/Practice.java`는 같은 패키지에 `MyLabel` 클래스를 각각 정의합니다. 함께 컴파일하면 중복 클래스 오류가 나므로 두 구현을 별도로 빌드합니다. 다음 명령은 JDK 24를 사용하며 `final-exam-study` 디렉터리에서 실행합니다.

```sh
out=$(mktemp -d)
find src -name '*.java' ! -path 'src/Quiz12/Practice.java' > "$out/sources.txt"
javac -encoding UTF-8 -d "$out" @"$out/sources.txt"
java -cp "$out" chap13_clock.DigitalClockFrame

practice_out=$(mktemp -d)
javac -encoding UTF-8 -d "$practice_out" src/Quiz12/Practice.java
java -cp "$practice_out" Quiz12.Practice
```

### local-practice의 미완성 부분

`src/Num1/JCE1.java`의 `PrintShop` 생성자와 `print`, `printReverse`는 미완성입니다. `ReadText.java`는 `/Users/jiseop/num1.txt`라는 절대경로를 사용하며 입력 파일은 이번 자료에 없습니다. 실행하려면 입력 파일을 별도로 준비하고 해당 경로를 실행 환경에 맞게 조정해야 합니다. 원본 코드는 변경하지 않았습니다.

이 프로젝트는 컴파일되지만 `ReadText.java`에 도달할 수 없는 `IOException` catch 경고가 있습니다. 컴파일 성공은 과제 기능 완성을 의미하지 않습니다.

## 검증 범위

Java 소스 82개를 프로젝트별로 확인했습니다. `final-exam-study`는 위의 두 빌드로 나누어 전체 73개 소스의 컴파일을 확인했습니다. 원본의 TODO, 빈 메서드, 주석과 파일 인코딩은 그대로 보존했으며 GUI는 실행하지 않았습니다.
