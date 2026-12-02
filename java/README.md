# 문제해결 및 실습 JAVA

## 실습

| 주제 | 코드 |
|---|---|
| 기본 문법·입출력 | [basics](practice/basics/) |
| 사전 프로그램 | [dictionary](practice/dictionary/) |
| 컬렉션 | [collections](practice/collections/) |
| Swing 배치·화면 구성 | [swing-layouts](practice/swing-layouts/) |
| 마우스·키보드 이벤트 | [swing-events](practice/swing-events/) |
| Swing 컴포넌트 | [swing-components](practice/swing-components/) |
| 스레드·애니메이션 | [threads](practice/threads/) |

## 과제·퀴즈

- [과제](assignments/): AM01~AM04
- [퀴즈](quizzes/): Quiz06~Quiz12 및 개별 실습

## 실행

각 예제의 패키지명으로 실행합니다. 예를 들어 저장소 루트에서:

```sh
cd java
javac -encoding UTF-8 -d /tmp/sejong-java-classes practice/collections/chap07_02/SumPositives.java
java -cp /tmp/sejong-java-classes chap07_02.SumPositives
```

이미지를 사용하는 Swing 예제도 `java/`를 작업 디렉터리로 실행합니다. 공용 이미지는 `images/`에 있습니다.
