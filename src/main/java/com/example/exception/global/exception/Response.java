package com.example.exception.global.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * API 성공 응답을 감싸는 제네릭 래퍼 클래스
 *
 * 왜 응답을 래핑(감싸기)하는가?
 * 1. 일관성: 모든 API 응답이 동일한 구조를 가짐
 * 2. 확장성: 나중에 공통 필드(예: 타임스탬프)를 추가하기 쉬움
 * 3. 클라이언트 편의: 프론트엔드에서 응답 파싱 로직을 통일할 수 있음
 *
 * 응답 구조 예시:
 * {
 *   "result": "SUCCESS",
 *   "data": { ... },        // 실제 응답 데이터
 *   "message": "요청이 성공적으로 처리되었습니다.",
 *   "status": 200
 * }
 *
 * 제네릭(Generic)이란?
 * - <T>는 "어떤 타입이든 될 수 있다"는 의미
 * - Response<User>면 data가 User 타입
 * - Response<List<Board>>면 data가 Board 리스트 타입
 * - 다양한 타입의 데이터를 하나의 클래스로 감쌀 수 있음
 */
@Getter  // Lombok: 모든 필드의 getter 메서드 자동 생성
public class Response <T>{

    // 요청 처리 결과 ("SUCCESS" 또는 "ERROR")
    private final String result;

    // 실제 응답 데이터 (성공 시에만 포함)
    private final T data;

    // 응답 메시지 (성공/실패 메시지)
    private final String message;

    // HTTP 상태 코드 (숫자로 저장, 예: 200, 404)
    private final int status;

    /**
     * 성공 응답을 위한 생성자
     *
     * @param data    응답 데이터
     * @param message 성공 메시지
     * @param status  HTTP 상태 코드
     */
    public Response(T data, String message, HttpStatus status) {
        this.result = "SUCCESS";
        this.data = data;
        this.message = message;
        this.status = status.value();
    }

    /**
     * 에러 응답을 위한 생성자
     * - 컨트롤러에서 간단한 에러 상황을 직접 처리할 때 사용
     *
     * @param message 에러 메시지
     * @param status  HTTP 상태 코드
     */
    public Response(String message, HttpStatus status) {
        this.result = "ERROR";
        this.data = null;
        this.message = message;
        this.status = status.value();
    }

    /**
     * 성공 응답을 간편하게 생성하는 정적 메서드 (커스텀 메시지 사용)
     *
     * 사용 예시:
     * return Response.success(user, "사용자 조회 성공");
     *
     * @param data    응답 데이터
     * @param message 성공 메시지
     * @return 성공 응답 객체
     */
    public static <T> Response<T> success(T data, String message) {
        return new Response<>(data, message, HttpStatus.OK);
    }

    /**
     * 성공 응답을 간편하게 생성하는 정적 메서드 (기본 메시지 사용)
     *
     * 사용 예시:
     * return Response.success(userList);
     *
     * @param data 응답 데이터
     * @return 성공 응답 객체 (기본 메시지 포함)
     */
    public static <T> Response<T> success(T data) {
        return new Response<>(data, "요청이 성공적으로 처리되었습니다.", HttpStatus.OK);
    }

    /**
     * 에러 응답을 간편하게 생성하는 정적 메서드
     *
     * 사용 예시:
     * return Response.error("잘못된 요청입니다.", HttpStatus.BAD_REQUEST);
     *
     * @param message 에러 메시지
     * @param status  HTTP 상태 코드
     * @return 에러 응답 객체
     */
    public static Response<?> error(String message, HttpStatus status) {
        return new Response<>(message, status);
    }

}
