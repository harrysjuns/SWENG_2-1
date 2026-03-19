# Java 개발 환경

`task` 폴더는 스프링 없이 기본 자바 개발이 가능하도록 설정한 Gradle 기반 예제 프로젝트입니다.

## 현재 기준 설정

- JDK: Homebrew `openjdk@17`
- Build tool: Gradle Wrapper
- Editor: VS Code 기준 `.vscode` 설정 포함

현재 머신에는 Java 8도 잡혀 있어서, 이 프로젝트는 VS Code와 Gradle이 `Java 17`을 쓰도록 워크스페이스 설정과 `gradle.properties`를 함께 넣었습니다.

## 실행 방법

프로젝트 루트는 `task`입니다.

```bash
cd task
./gradlew run
```

테스트와 빌드는 아래처럼 실행하면 됩니다.

```bash
./gradlew test
./gradlew build
```

## VS Code에서 쓰는 방법

1. `task` 폴더를 VS Code로 엽니다.
2. 추천 확장(`Extension Pack for Java`, `Gradle for Java`)을 설치합니다.
3. 좌측 `Run and Debug`에서 `Run Main`을 실행하거나, 터미널에서 `./gradlew run`을 실행합니다.

## 폴더 구조

```text
task
├── .vscode
├── gradle
├── gradlew
├── build.gradle
└── src
    ├── main/java/com/sweng/task/Main.java
    └── test/java/com/sweng/task/MainTest.java
```
