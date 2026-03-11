package com.example.exception.global.exception;

import lombok.Getter;


/**
 * 에러 응답의 구조를 정의하는 클래스
 *
 * AppException이 발생했을 때 클라이언트에게 반환되는 응답 형식
 * CustomExceptionHandler에서 AppException을 잡아서 이 객체로 변환함
 *
 * 응답 구조 예시:
 * {
 *   "domain": "USER",           // 어느 영역에서 에러가 발생했는지
 *   "code": "USER_001",         // 에러 식별 코드
 *   "message": "사용자를 찾을 수 없습니다.",  // 에러 메시지
 *   "status": 404               // HTTP 상태 코드
 * }
 *
 * 왜 Response<T>와 별도로 ErrorResponse를 만드는가?
 * - Response는 성공 응답에 최적화된 구조 (result, data 필드 포함)
 * - ErrorResponse는 에러 상황에 필요한 정보만 포함 (domain, code 필드 포함)
 * - 클라이언트가 성공/실패를 구분하여 처리하기 용이함
 */
@Getter  // Lombok: 모든 필드의 getter 메서드 자동 생성
public class ErrorResponse {

    // 에러가 발생한 도메인 (예: USER, BOARD 등)
    private final Domain domain;

    // 에러 식별 코드 (예: "USER_001")
    private final String code;

    // 에러 메시지 (예: "사용자를 찾을 수 없습니다.")
    private final String message;

    // HTTP 상태 코드 (예: 404, 500)
    private final int status;

    /**
     * Jackson 라이브러리를 위한 기본 생성자
     *
     * Jackson이란?
     * - JSON ↔ Java 객체 변환을 담당하는 라이브러리
     * - Spring Boot에서 자동으로 사용됨
     * - JSON을 객체로 변환할 때 기본 생성자가 필요할 수 있음
     *
     * protected로 선언한 이유:
     * - 외부에서 빈 객체를 직접 생성하는 것을 방지
     * - Jackson만 이 생성자를 사용할 수 있도록 제한
     */
    protected ErrorResponse() {
        this.domain = null;
        this.code = null;
        this.message = null;
        this.status = 0;
    }

    /**
     * 모든 필드를 받는 전체 생성자
     *
     * @param domain    에러가 발생한 도메인
     * @param errorCode 에러 코드 객체 (코드, 메시지, HTTP 상태 포함)
     * @param message   사용자 정의 메시지 (null이면 ErrorCode의 기본 메시지 사용)
     */
    public ErrorResponse(Domain domain, ErrorCode errorCode, String message) {
        this.domain = domain;
        this.code = errorCode.getMessage(); ;  // ErrorCode에서 코드 문자열 추출

        // 메시지 처리: 사용자 정의 메시지가 있으면 사용, 없으면 ErrorCode의 기본 메시지 사용
        // 삼항 연산자: (조건) ? 참일때값 : 거짓일때값
        this.message = message != null ? message : errorCode.getMessage();

        this.status = errorCode.gethttpStatus().value();  // HttpStatus → int 변환
    }

    /**
     * 메시지 없이 생성하는 간편 생성자
     * - ErrorCode에 정의된 기본 메시지를 사용
     *
     * @param domain    에러가 발생한 도메인
     * @param errorCode 에러 코드 객체
     */
    public ErrorResponse(Domain domain, ErrorCode errorCode) {
        // this()로 위의 전체 생성자를 호출하면서 message에 null 전달
        // → 전체 생성자에서 ErrorCode의 기본 메시지를 사용하게 됨
        this(domain, errorCode, null);
    }
}
