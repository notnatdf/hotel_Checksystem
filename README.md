# 🏨 Hotel Guest Management System

호텔 투숙객 관리 시스템 - Spring Boot, MyBatis, MariaDB를 사용한 웹 애플리케이션

## 📋 프로젝트 개요

이 프로젝트는 호텔의 투숙객 정보를 관리하는 시스템입니다. 투숙객 등록, 조회, 수정, 퇴실 처리 및 객실 청소 상태 관리 기능을 제공합니다.

## ✨ 주요 기능

- **투숙객 관리**
  - 투숙객 등록 (이름, 연락처, 객실 번호, 메모)
  - 투숙객 목록 조회
  - 투숙객 정보 수정
  - 퇴실 처리

- **객실 관리**
  - 객실 상태 조회 (투숙 중 / 빈 객실)
  - 청소 상태 관리 (CLEAN / DIRTY)
  - 층별 객실 요금 정책

- **AI 채팅 지원**
  - 토끼 매니저 AI 챗봇
  - Anthropic Claude API 연동 또는 Mock 모드

- **히스토리 관리**
  - 퇴실 고객 이력 조회

## 🛠️ 기술 스택

- **Backend**: Spring Boot 3.4.5
- **Database**: MariaDB
- **ORM**: MyBatis
- **Template Engine**: Thymeleaf
- **Build Tool**: Gradle
- **Java Version**: 21

## 📦 설치 및 실행

### 1. 사전 요구사항

- Java 21 이상
- MariaDB 10.x 이상
- Gradle 8.x 이상

### 2. 데이터베이스 설정

MariaDB에 데이터베이스를 생성합니다:

```sql
CREATE DATABASE guest_list;
```

테이블 생성 및 초기 설정:

```sql
CREATE TABLE guest_list (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    room_number VARCHAR(10) NOT NULL,
    status VARCHAR(20) DEFAULT 'STAYING',
    check_in_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    memo TEXT,
    cleaning_status VARCHAR(20) DEFAULT 'CLEAN'
);
```

**중요**: `cleaning_status` 컬럼이 없는 경우, `src/main/resources/schema.sql` 파일을 실행하여 추가하세요. 자세한 내용은 `MIGRATION_INSTRUCTIONS.md`를 참조하세요.

### 3. 애플리케이션 설정

`src/main/resources/application.properties` 파일에서 데이터베이스 연결 정보를 수정합니다:

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/guest_list
spring.datasource.username=root
spring.datasource.password=1234
```

### 4. 애플리케이션 실행

```bash
./gradlew bootRun
```

또는 Windows에서:

```bash
gradlew.bat bootRun
```

### 5. 접속

브라우저에서 `http://localhost:8080`으로 접속합니다.

## 📁 프로젝트 구조

```
hotellist/
├── src/
│   ├── main/
│   │   ├── java/org/example/hotellist/
│   │   │   ├── controller/     # 컨트롤러 (웹 요청 처리)
│   │   │   ├── service/        # 비즈니스 로직
│   │   │   ├── mapper/         # MyBatis 매퍼 인터페이스
│   │   │   ├── model/          # 도메인 모델
│   │   │   └── config/         # 설정 클래스
│   │   └── resources/
│   │       ├── mapper/         # MyBatis XML 매퍼
│   │       ├── templates/      # Thymeleaf 템플릿
│   │       ├── static/         # 정적 리소스 (CSS, JS, 이미지)
│   │       └── application.properties
│   └── test/
└── build.gradle
```

## 🔧 주요 설정

### AI 채팅 설정

`application.properties`에서 AI 제공자를 선택할 수 있습니다:

```properties
# mock: 로컬 모의 응답 (무료/개발용)
# anthropic: Anthropic Claude API 사용
ai.provider=mock
```

### 객실 요금 정책

```properties
room.price.floor5=150000      # 5층 객실
room.price.floor3to4=80000    # 3-4층 객실
room.price.default=50000      # 기본 요금 (1-2층)
```

## 🚨 문제 해결

### 데이터베이스 연결 오류

- MariaDB가 실행 중인지 확인
- `application.properties`의 데이터베이스 연결 정보 확인
- 데이터베이스와 사용자 권한 확인

### cleaning_status 컬럼 오류

`MIGRATION_INSTRUCTIONS.md` 파일을 참조하여 데이터베이스 마이그레이션을 실행하세요.

## 📝 라이선스

이 프로젝트는 개인 학습 및 포트폴리오 목적으로 제작되었습니다.

## 👨‍💻 개발자

개발 기간: 2026년 1-2월
