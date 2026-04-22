# SS12_5

## Phan 1 - Scenario Analysis

1. Avatar dat sai vi tri
- Neu anh dai dien khong nam trong `src/main/resources/static/images` thi khi render `img`, duong dan se tra ve `404`, giao dien van len nhung avatar khong hien thi.

2. Sai hoac thieu dependency trong `build.gradle`
- Neu quen `spring-boot-starter-web` thi ung dung se khong co day du web stack de chay controller va web server nhu de bai yeu cau.
- Neu quen `spring-boot-starter-thymeleaf` thi view HTML se khong render duoc.
- Neu quen `spring-boot-starter-validation` thi cac annotation validate tren form se khong hoat dong dung.

3. Cau hinh `server.port` hoac `server.servlet.context-path` sai
- Neu port bi trung voi ung dung khac, Spring Boot se khong khoi dong duoc.
- Neu context path dat sai, nguoi dung truy cap nham URL se thay `404`, vi du bai nay can truy cap theo `/med-manager`.

4. Sai key trong `application.properties` khi doc bang `@Value`
- Neu viet sai ten key nhu `hospital.hotline` hoac `med.app.title`, bean doc cau hinh co the khoi tao loi, lam app khong start duoc hoac hien thi sai thong tin cau hinh tren giao dien.

## Phan 2 - San pham hoan chinh

- Project `SS12_5` da duoc to chuc dung chuan Gradle, co day du `build.gradle`, `gradlew`, `gradlew.bat` va `settings.gradle`.
- Ma nguon Java duoc tach trong `src/main/java` theo cac nhom `controllers`, `services`, `repositories`, `models`, `dtos`, `components`.
- Giao dien HTML va `application.properties` nam trong `src/main/resources`.
- Avatar bac si nam trong `src/main/resources/static/images/doctors`.
- Ung dung da hoan thanh cac chuc nang:
  - Hien thi danh sach bac si duoi dang bang.
  - Them moi bac si bang form HTML day du thuoc tinh.
  - Cap nhat thong tin bac si theo ma bac si.
  - Tim kiem nhanh theo so dien thoai.
  - Doc cau hinh bang `@Value` va hien thi lai tren giao dien.

## Phan 3 - Cau hinh dang su dung

- `server.port=8081`
- `server.servlet.context-path=/med-manager`
- Chay ung dung va truy cap: `http://localhost:8081/med-manager`
