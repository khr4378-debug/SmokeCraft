# SmokeCraft 자동 빌드용 패키지

대상: Minecraft Java 26.4.1 / Fabric / Java 25

## GitHub에서 자동 빌드하는 방법

1. GitHub 계정으로 로그인하고 새 저장소(Repository)를 만듭니다. 저장소 이름은 `SmokeCraft`로 하면 됩니다.
2. 이 ZIP의 압축을 풀고, 안에 있는 `SmokeCraft` 폴더의 **내용 전체**를 새 저장소에 업로드합니다. `.github` 폴더도 꼭 포함해야 합니다.
3. 업로드한 뒤 저장소의 **Actions** 탭을 엽니다.
4. `Build SmokeCraft`를 선택하고 **Run workflow**를 누릅니다. `main` 브랜치로 올린 경우 업로드 직후 자동으로 시작될 수도 있습니다.
5. 빌드가 성공하면 실행 기록 아래 **Artifacts → SmokeCraft-JAR**에서 JAR을 받을 수 있습니다.
6. JAR을 Modrinth 인스턴스의 `mods` 폴더에 넣습니다. Fabric API도 해당 인스턴스에 설치되어 있어야 합니다.

## 꼭 알아둘 점

이 패키지는 Java 25와 Gradle을 GitHub의 빌드 컴퓨터에서 준비하고 빌드를 시도하도록 만든 자동화 파일입니다. 사용자의 PC에 IntelliJ나 Java를 설치할 필요는 없습니다.

**하지만 현재 들어 있는 SmokeCraft 소스는 완성 모드가 아닙니다.** 기존 소스에는 게임 안에서 연기를 그리는 독립 렌더러와 실제 사용 동작이 구현되어 있지 않습니다. 라이터는 아이템 등록까지만 추가되어 있으며, 아직 담배에 불을 붙이는 기능은 없습니다. 따라서 빌드가 성공하더라도 요청한 완성 기능이 들어간 모드라고 볼 수 없습니다. 이 부분은 별도 코드 구현과 Minecraft 26.4.1에서의 테스트가 필요합니다.

GitHub Actions는 저장소의 코드를 실행하므로, 업로드하는 파일이 본인이 확인한 소스인지 확인하세요.
