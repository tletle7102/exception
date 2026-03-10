package com.example.exception.global.exception;

/**
 * 에러가 발생한 도메인(영역)을 구분하는 열거형(Enum)
 *
 * 왜 사용하는가?
 * - 에러 응답에서 "어느 영역에서 문제가 발생했는지"를 명확히 알려줌
 * - 프론트엔드에서 도메인별로 다른 처리를 할 수 있음
 * - 로그 분석 시 문제 영역을 빠르게 파악 가능
 *
 * 예시:
 * - 사용자 로그인 실패 → Domain.USER
 * - 게시글 조회 실패 → Domain.BOARD
 * - 시스템 내부 오류 → Domain.NONE
 *
 * 열거형(Enum)이란?
 * - 미리 정의된 상수들의 집합
 * - 정해진 값들 중에서만 선택할 수 있어 타입 안전성 보장
 * - 예: Domain.USER라고 쓰면 "USER"라는 문자열 대신 타입이 보장된 값 사용
 */
public enum Domain {

    NONE("없음"),

    // 사용자 관련 에러 (로그인, 회원가입, 프로필 등)
    USER("사용자"),

    // 게시글 관련 에러 (작성, 수정, 삭제, 조회 등)
    BOARD("게시글"),

    // 댓글 관련 에러
    COMMENT("댓글"),

    // 좋아요 관련 에러
    LIKE("좋아요"),

    // 인증/인가 관련 에러 (JWT 토큰, 권한 등)
    AUTH("인증");

    // 도메인의 한글 설명 (예: USER → "사용자")
    private final String description;

    /**
     * 열거형 생성자
     * - 각 열거형 상수가 생성될 때 호출됨
     * - 예: NONE("없음")이 정의되면 이 생성자가 "없음"을 인자로 받아 호출됨
     *
     * @param description 도메인의 한글 설명
     */
    Domain(String description) {
        this.description = description;
    }

    /**
     * 도메인의 한글 설명을 반환
     *
     * @return 도메인 설명 (예: "사용자", "게시글")
     */
    public String getDescription() {
        return description;
    }
}
