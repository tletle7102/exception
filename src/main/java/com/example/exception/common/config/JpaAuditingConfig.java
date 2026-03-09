package com.example.exception.common.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * JPA Auditing 설정 클래스
 *
 * JPA Auditing이란?
 * - 엔티티의 생성일시, 수정일시 등을 자동으로 관리해주는 기능
 * - @CreatedDate, @LastModifiedDate 어노테이션과 함께 사용
 *
 * @EnableJpaAuditing 어노테이션이 없으면:
 * - BaseEntity의 createdDttm, updatedDttm 필드가 자동으로 채워지지 않음
 * - 데이터 저장 시 해당 필드들이 null로 남게 됨
 *
 * 왜 별도 설정 클래스로 분리하는가?
 * - 메인 애플리케이션 클래스를 깔끔하게 유지
 * - 설정의 역할과 책임을 명확히 분리
 * - 테스트 시 필요에 따라 이 설정만 제외할 수 있음
 */
@Configuration
@EnableJpaAuditing
public class JpaAuditingConfig {
    // 설정만 활성화하면 되므로 메서드 내용은 비어있음
}
