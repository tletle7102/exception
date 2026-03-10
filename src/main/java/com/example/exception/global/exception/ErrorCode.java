package com.example.exception.global.exception;

import org.springframework.http.HttpStatus;

/**
 * 애플리케이션에서 사용하는 모든 에러 코드를 정의하는 열거형(Enum)
 *
 * 왜 에러 코드를 중앙에서 관리하는가?
 * 1. 일관성: 모든 에러가 동일한 형식으로 관리됨
 * 2. 유지보수: 에러 메시지 변경 시 이 파일만 수정하면 됨
 * 3. 재사용: 같은 에러가 여러 곳에서 발생해도 코드 중복 없음
 * 4. 문서화: 어떤 에러들이 있는지 한눈에 파악 가능
 *
 * 각 에러 코드가 가진 정보:
 * - httpStatus: HTTP 응답 상태 코드 (404, 500 등)
 * - code: 에러 식별 코드 (예: "USER_001")
 * - message: 사용자에게 보여줄 에러 메시지
 *
 * 에러 코드 네이밍 규칙:
 * - {도메인}_{순번} 형식 (예: USER_001, BOARD_001)
 * - 일반적인 에러는 GLOBAL_ 접두사 사용
 */
public enum ErrorCode {

    // ========== 사용자 관련 에러 (USER) ==========

    // 사용자를 찾을 수 없음 (404 Not Found)
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "USER_001", "사용자를 찾을 수 없습니다."),

    // 이미 존재하는 사용자 (409 Conflict)
    USER_ALREADY_EXISTS(HttpStatus.CONFLICT, "USER_002", "이미 존재하는 사용자입니다."),

    // ========== 게시글 관련 에러 (BOARD) ==========

    // 게시글을 찾을 수 없음
    BOARD_NOT_FOUND(HttpStatus.NOT_FOUND, "BOARD_001", "게시글을 찾을 수 없습니다."),

    // 게시글에 대한 권한 없음 (403 Forbidden)
    BOARD_UNAUTHORIZED(HttpStatus.FORBIDDEN, "BOARD_002", "게시글에 대한 권한이 없습니다."),

    // ========== 댓글 관련 에러 (COMMENT) ==========

    // 댓글을 찾을 수 없음
    COMMENT_NOT_FOUND(HttpStatus.NOT_FOUND, "COMMENT_001", "댓글을 찾을 수 없습니다."),

    // ========== 인증/인가 관련 에러 (AUTH) ==========

    // 인증 실패 (401 Unauthorized)
    AUTHENTICATION_FAILED(HttpStatus.UNAUTHORIZED, "AUTH_001", "인증에 실패했습니다."),

    // 접근 권한 없음 (403 Forbidden)
    ACCESS_DENIED(HttpStatus.FORBIDDEN, "AUTH_002", "접근 권한이 없습니다."),

    // ========== 일반 에러 (GLOBAL) ==========

    // 잘못된 요청 (400 Bad Request)
    BAD_REQUEST(HttpStatus.BAD_REQUEST, "GLOBAL_001", "잘못된 요청입니다."),

    // 서버 내부 오류 (500 Internal Server Error)
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "GLOBAL_002", "서버 내부 오류가 발생했습니다.");

    // HTTP 상태 코드 (예: 404, 500)
    private final HttpStatus httpStatus;

    // 에러 식별 코드 (예: "USER_001")
    private final String code;

    // 사용자에게 보여줄 에러 메시지
    private final String message;

    /**
     * 열거형 생성자
     *
     * @param httpStatus HTTP 응답 상태 코드
     * @param code       에러 식별 코드
     * @param message    에러 메시지
     */
    ErrorCode(HttpStatus httpStatus, String code, String message) {
        this.httpStatus = httpStatus;
        this.code = code;
        this.message = message;
    }

    /**
     * HTTP 상태 코드 반환
     * 예: HttpStatus.NOT_FOUND (404)
     */
    public HttpStatus gethttpStatus() {
        return httpStatus;
    }

    /**
     * 에러 식별 코드 반환
     * 예: "USER_001"
     */
    public String getCode() {
        return code;
    }

    /**
     * 에러 메시지 반환
     * 예: "사용자를 찾을 수 없습니다."
     */
    public String getMessage() {
        return message;
    }
}
