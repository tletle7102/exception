package com.example.exception.api.controller;

import com.example.exception.global.exception.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 예외 처리 테스트용 컨트롤러
 *
 * 이 컨트롤러는 예외 처리 시스템이 정상 동작하는지 확인하기 위한 테스트 엔드포인트를 제공
 *
 * 테스트 시나리오:
 * 1. 성공 응답 - Response 클래스 사용
 * 2. 404 에러 - NOT_FOUND ErrorCode로 예외 발생
 * 3. 400 에러 - BAD_REQUEST ErrorCode로 예외 발생
 * 4. 500 에러 - INTERNAL_SERVER_ERROR ErrorCode로 예외 발생
 *
 * @RestController란?
 * - @Controller + @ResponseBody의 조합
 * - 메서드의 반환값이 자동으로 JSON으로 변환되어 응답 본문에 포함됨
 * - View(HTML)를 반환하지 않고 데이터(JSON)를 직접 반환
 *
 * @RequestMapping("/api/test")란?
 * - 이 컨트롤러의 모든 엔드포인트 앞에 "/api/test" 경로가 붙음
 * - 예: @GetMapping("/success") → GET /api/test/success
 */
@RestController
@RequestMapping("/api/test")
public class TestController {

    /**
     * 성공 응답 테스트 엔드포인트
     *
     * URL: GET /api/test/success
     *
     * 동작:
     * - Response.success()를 사용하여 성공 응답 반환
     * - 예시 데이터와 함께 200 OK 응답
     *
     * 응답 예시:
     * {
     *   "result": "SUCCESS",
     *   "data": {
     *     "message": "안녕하세요!",
     *     "timestamp": "2024-01-15T10:30:00"
     *   },
     *   "message": "요청이 성공적으로 처리되었습니다.",
     *   "status": 200
     * }
     */
    @GetMapping("/success")
    public Response<Map<String, Object>> testSuccess() {

        // 응답으로 보낼 데이터 생성
        Map<String, Object> data = new HashMap<>();
        data.put("message", "안녕하세요!");
        data.put("timestamp", java.time.LocalDateTime.now().toString());

        // Response.success()로 성공 응답 생성하여 반환
        return Response.success(data, "테스트 성공 응답입니다.");
    }

    /**
     * 404 Not Found 에러 테스트 엔드포인트
     *
     * URL: GET /api/test/not-found
     *
     * 동작:
     * - AppException을 발생시켜 404 에러 응답 유도
     * - CustomExceptionHandler가 이 예외를 잡아서 ErrorResponse로 변환
     *
     * 응답 예시:
     * {
     *   "domain": "USER",
     *   "code": "USER_001",
     *   "message": "사용자를 찾을 수 없습니다.",
     *   "status": 404
     * }
     */
    @GetMapping("/not-found")
    public Response<?> testNotFound() {
        // AppException을 throw하면 CustomExceptionHandler가 처리함
        // Domain.USER: 사용자 관련 에러
        // ErrorCode.USER_NOT_FOUND: 404 상태 코드와 메시지를 포함
        throw new AppException(Domain.USER, ErrorCode.USER_NOT_FOUND);

        // 주의: throw 뒤의 코드는 실행되지 않음 (Unreachable code)
        // return 문이 없어도 되는 이유: 예외가 발생하면 메서드가 즉시 종료됨
    }

    /**
     * 400 Bad Request 에러 테스트 엔드포인트
     *
     * URL: GET /api/test/bad-request
     *
     * 동작:
     * - 잘못된 요청 에러(400)를 발생시킴
     * - 커스텀 메시지를 포함하여 예외 발생
     *
     * 응답 예시:
     * {
     *   "domain": "NONE",
     *   "code": "GLOBAL_001",
     *   "message": "필수 파라미터가 누락되었습니다.",
     *   "status": 400
     * }
     */
    @GetMapping("/bad-request")
    public Response<?> testBadRequest() {
        // 세 번째 인자로 커스텀 메시지 전달
        // ErrorCode의 기본 메시지 대신 이 메시지가 사용됨
        throw new AppException(
                Domain.NONE,              // 특정 도메인이 아닌 일반적인 에러
                ErrorCode.BAD_REQUEST,    // 400 Bad Request
                "필수 파라미터가 누락되었습니다."  // 커스텀 메시지
        );
    }

    /**
     * 500 Internal Server Error 테스트 엔드포인트
     *
     * URL: GET /api/test/server-error
     *
     * 동작:
     * - 서버 내부 에러(500)를 발생시킴
     * - 실제 운영 환경에서는 예상치 못한 에러 상황을 시뮬레이션
     *
     * 응답 예시:
     * {
     *   "domain": "NONE",
     *   "code": "GLOBAL_002",
     *   "message": "서버 내부 오류가 발생했습니다.",
     *   "status": 500
     * }
     */
    @GetMapping("/server-error")
    public Response<?> testServerError() {
        throw new AppException(
                Domain.NONE,
                ErrorCode.INTERNAL_SERVER_ERROR
        );
    }

    /**
     * 예상치 못한 예외 테스트 엔드포인트 (추가)
     *
     * URL: GET /api/test/unexpected-error
     *
     * 동작:
     * - AppException이 아닌 일반 RuntimeException 발생
     * - CustomExceptionHandler의 handleGeneralException()이 처리
     * - 항상 500 에러로 응답
     *
     * 왜 테스트하는가?
     * - 예상치 못한 예외도 깔끔하게 처리되는지 확인
     * - 에러 메시지가 클라이언트에 노출되지 않는지 확인
     */
    @GetMapping("/unexpected-error")
    public Response<?> testUnexpectedError() {
        // AppException이 아닌 일반 예외 발생
        // 이 예외는 handleGeneralException()에서 처리됨
        throw new RuntimeException("이것은 예상치 못한 에러입니다!");
    }
}
