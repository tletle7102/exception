package com.example.exception.global.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 전역 예외 처리기 (Global Exception Handler)
 *
 * @RestControllerAdvice란?
 * - 모든 @RestController에서 발생하는 예외를 한 곳에서 처리
 * - 각 컨트롤러마다 try-catch를 작성할 필요 없음
 * - 예외 처리 로직을 중앙에서 관리하여 코드 중복 방지
 *
 * 동작 방식:
 * 1. 컨트롤러에서 예외 발생 (throw new AppException(...))
 * 2. Spring이 예외를 감지하고 이 클래스의 핸들러 메서드를 찾음
 * 3. 예외 타입에 맞는 @ExceptionHandler 메서드가 실행됨
 * 4. ErrorResponse 객체가 JSON으로 변환되어 클라이언트에게 반환됨
 *
 * 예외 처리 우선순위:
 * - 더 구체적인 예외 타입의 핸들러가 먼저 실행됨
 * - AppException 핸들러 → Exception 핸들러 순서로 매칭 시도
 */
@RestControllerAdvice  // 전역 예외 처리 + JSON 응답
public class CustomExceptionHandler {

    // 로깅을 위한 Logger 객체
    // 로그 레벨: TRACE < DEBUG < INFO < WARN < ERROR
    private static final Logger log = LoggerFactory.getLogger(CustomExceptionHandler.class);

    /**
     * AppException 처리 핸들러
     *
     * 개발자가 의도적으로 발생시킨 비즈니스 예외를 처리
     * 예: 사용자 없음, 권한 없음, 중복 데이터 등
     *
     * @ExceptionHandler: 이 메서드가 처리할 예외 타입 지정
     *
     * @param ex 발생한 AppException 객체
     * @return HTTP 응답 (상태 코드 + ErrorResponse 본문)
     */
    @ExceptionHandler(AppException.class)
    public ResponseEntity<ErrorResponse> handleAppException(AppException ex) {

        log.error("AppException 발생: domain={}, code={}, message={}",
                ex.getDomain(),           // 어느 도메인에서 발생했는지
                ex.getErrorCode().getCode(),  // 에러 코드
                ex.getMessage());         // 에러 메시지

        // ErrorResponse 객체 생성
        ErrorResponse errorResponse = new ErrorResponse(
                ex.getDomain(),
                ex.getErrorCode(),
                ex.getMessage()  // 사용자 정의 메시지가 있으면 사용
        );

        // ResponseEntity로 HTTP 응답 생성
        // - status(): HTTP 상태 코드 설정 (예: 404, 500)
        // - body(): 응답 본문 설정 (JSON으로 변환
        return ResponseEntity
                .status(ex.getErrorCode().gethttpStatus())
                .body(errorResponse);
    }

    /**
     * 일반 Exception 처리 핸들러 (Fallback Handler)
     *
     * AppException이 아닌 예상치 못한 예외를 처리
     * 예: NullPointerException, IllegalArgumentException 등
     *
     * 왜 필요한가?
     * - 예상치 못한 예외도 깔끔한 JSON 형식으로 응답
     * - 민감한 에러 정보(스택 트레이스 등)가 클라이언트에 노출되지 않도록 방지
     * - 500 Internal Server Error로 일관되게 처리
     *
     * @param ex 발생한 Exception 객체
     * @return HTTP 500 응답
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex) {
        // 예외 로그 출력 (스택 트레이스 포함)
        // 세 번째 인자로 ex를 전달하면 전체 스택 트레이스가 로그에 기록됨
        log.error("예상치 못한 예외 발생: message={}", ex.getMessage(), ex);

        // 일반적인 서버 에러 응답 생성
        // 도메인은 NONE (특정 도메인에서 발생한 것이 아니므로)
        ErrorResponse errorResponse = new ErrorResponse(
                Domain.NONE,
                ErrorCode.INTERNAL_SERVER_ERROR
        );

        // 500 Internal Server Error 응답 반환
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(errorResponse);
    }
}
