package com.example.exception.global.exception;

/**
 * 애플리케이션 전체에서 사용하는 커스텀 예외 클래스
 *
 * 왜 커스텀 예외를 만드는가?
 * 1. 비즈니스 로직에 맞는 예외 표현: "사용자를 찾을 수 없음"은 NullPointerException보다 의미가 명확함
 * 2. 일관된 에러 처리: 모든 비즈니스 예외가 동일한 형식으로 처리됨
 * 3. 추가 정보 포함: 도메인, 에러코드 등 디버깅에 필요한 정보를 함께 전달
 *
 * RuntimeException을 상속받는 이유:
 * - RuntimeException은 "언체크 예외(Unchecked Exception)"
 * - try-catch로 감싸거나 throws 선언을 강제하지 않음
 * - 비즈니스 로직 예외는 대부분 RuntimeException으로 처리하는 것이 관례
 *
 * 사용 예시:
 * // 사용자를 찾지 못했을 때
 * throw new AppException(Domain.USER, ErrorCode.USER_NOT_FOUND);
 *
 * // 커스텀 메시지와 함께
 * throw new AppException(Domain.USER, ErrorCode.USER_NOT_FOUND, "ID가 123인 사용자를 찾을 수 없습니다.");
 */
public class AppException extends RuntimeException {

    // 예외가 발생한 도메인 (예: USER, BOARD 등)
    private final Domain domain;

    // 예외의 상세 정보를 담고 있는 ErrorCode
    private final ErrorCode errorCode;

    /**
     * 사용자 정의 메시지를 포함하는 생성자
     *
     * @param domain    예외가 발생한 도메인
     * @param errorCode 에러 코드 (에러 메시지, HTTP 상태 포함)
     * @param message   사용자 정의 에러 메시지 (null이면 ErrorCode의 기본 메시지 사용)
     */
    public AppException(Domain domain, ErrorCode errorCode, String message) {
        // super()로 부모 클래스(RuntimeException)의 생성자 호출
        // RuntimeException에 메시지를 전달하면 getMessage()로 조회 가능
        // message가 null이면 ErrorCode의 기본 메시지 사용
        super(message != null ? message : errorCode.getMessage());

        this.domain = domain;
        this.errorCode = errorCode;
    }

    /**
     * 메시지 없이 ErrorCode의 기본 메시지를 사용하는 생성자
     *
     * @param domain    예외가 발생한 도메인
     * @param errorCode 에러 코드
     */
    public AppException(Domain domain, ErrorCode errorCode) {
        // this()로 위의 생성자를 호출하면서 message에 null 전달
        this(domain, errorCode, null);
    }

    /**
     * 도메인 반환
     *
     * @return 예외가 발생한 도메인
     */
    public Domain getDomain() {
        return domain;
    }

    /**
     * 에러 코드 반환
     *
     * @return 에러 코드 객체
     */
    public ErrorCode getErrorCode() {
        return errorCode;
    }
}
