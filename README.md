# Spring Exception Handling

Spring Boot에서 `@RestControllerAdvice`를 활용한 중앙집중식 예외 처리 구조를 구현한 프로젝트

## 기술 스택

| 구분 | 기술 |
|------|------|
| Language | Java 21 |
| Framework | Spring Boot 3.4.1 |
| ORM | Spring Data JPA |
| Database | H2 (In-Memory) |
| Build Tool | Gradle |

## 프로젝트 구조

```
src/main/java/com/example/exception/
├── ExceptionHandlingApplication.java        # 애플리케이션 진입점
├── api/
│   └── controller/
│       └── TestController.java              # 테스트용 REST API
├── common/
│   ├── config/
│   │   └── JpaAuditingConfig.java           # JPA Auditing 설정
│   └── entity/
│       └── BaseEntity.java                  # 공통 엔티티 (생성/수정 일시)
└── global/
    └── exception/
        ├── AppException.java                # 커스텀 예외 클래스
        ├── CustomExceptionHandler.java      # 전역 예외 핸들러
        ├── Domain.java                      # 도메인 열거형
        ├── ErrorCode.java                   # 에러 코드 열거형
        ├── ErrorResponse.java               # 에러 응답 DTO
        └── Response.java                    # 성공 응답 DTO
```

## 시작하기

### 사전 준비

- Java 21 이상

### 실행

```bash
./gradlew bootRun
```

서버가 기동되면 `http://localhost:8080`에서 접속 가능

## API 엔드포인트

### 성공 응답 테스트

```
GET /api/test/success
```

Response (200)

```json
{
  "result": "SUCCESS",
  "data": {
    "message": "안녕하세요!",
    "timestamp": "2026-03-04T10:30:00"
  },
  "message": "테스트 성공 응답입니다.",
  "status": 200
}
```

### 404 에러 테스트

```
GET /api/test/not-found
```

Response (404)

```json
{
  "domain": "USER",
  "code": "USER_001",
  "message": "사용자를 찾을 수 없습니다.",
  "status": 404
}
```

### 400 에러 테스트

```
GET /api/test/bad-request
```

Response (400)

```json
{
  "domain": "NONE",
  "code": "COMMON_001",
  "message": "잘못된 요청입니다.",
  "status": 400
}
```

### 500 에러 테스트

```
GET /api/test/server-error
```

Response (500)

```json
{
  "domain": "NONE",
  "code": "COMMON_002",
  "message": "서버 내부 오류가 발생했습니다.",
  "status": 500
}
```

### 예상치 못한 에러 테스트

```
GET /api/test/unexpected-error
```

Response (500) — 일반 RuntimeException이 발생하면 fallback 핸들러가 처리

```json
{
  "domain": "NONE",
  "code": "COMMON_002",
  "message": "서버 내부 오류가 발생했습니다.",
  "status": 500
}
```

## 주요 구현 사항

### AppException 커스텀 예외

`RuntimeException`을 상속한 `AppException`에 `Domain` 열거형과 `ErrorCode` 열거형을 조합하여 에러 발생 위치와 종류를 명확히 식별
선택적으로 커스텀 메시지를 전달할 수 있으며, 기본값은 `ErrorCode`에 정의된 메시지를 사용

### Domain 열거형을 통한 에러 출처 분류

`NONE`, `USER`, `BOARD`, `COMMENT`, `LIKE`, `AUTH` 등 도메인별로 에러 출처를 분류
에러 응답에 `domain` 필드가 포함되어 클라이언트에서 에러 출처를 쉽게 파악 가능

### ErrorCode 열거형 기반 에러 코드 체계

`USER_NOT_FOUND(404)`, `USER_ALREADY_EXISTS(409)`, `BOARD_NOT_FOUND(404)`, `BOARD_UNAUTHORIZED(403)`, `AUTHENTICATION_FAILED(401)` 등 HTTP 상태 코드와 에러 코드 문자열, 기본 메시지를 하나의 열거형으로 관리
새로운 에러 추가 시 `ErrorCode`에 값만 추가하면 됨

### 성공/에러 응답 분리

성공 시 `Response<T>` (result, data, message, status), 에러 시 `ErrorResponse` (domain, code, message, status)로 응답 구조를 명확히 분리
`@RestControllerAdvice`의 `CustomExceptionHandler`에서 `AppException`과 일반 `Exception`을 각각 처리
