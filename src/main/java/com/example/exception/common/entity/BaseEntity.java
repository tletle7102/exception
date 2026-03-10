package com.example.exception.common.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * 모든 엔티티의 공통 필드를 정의하는 추상 클래스 (기본 엔티티)
 *
 * 이 클래스를 상속받으면 자동으로 생성일시와 수정일시가 관리됨
 *
 * 왜 사용하는가?
 * - 모든 엔티티에 createdDttm, updatedDttm을 반복적으로 작성할 필요가 없음
 * - 코드 중복을 줄이고 일관성을 유지
 * - 생성일시와 수정일시가 자동으로 채워지므로 실수 방지
 *
 * 사용 방법:
 * public class User extends BaseEntity {
 *     // User 엔티티만의 필드들...
 * }
 *
 * 어노테이션 설명:
 * - @MappedSuperclass: 이 클래스 자체는 테이블이 아니지만, 상속받는 클래스에 필드를 물려줌
 * - @EntityListeners: 엔티티의 변경사항을 감지하는 리스너 지정
 * - @CreatedDate: 엔티티가 처음 저장될 때 자동으로 현재 시간 저장
 * - @LastModifiedDate: 엔티티가 수정될 때마다 자동으로 현재 시간 갱신
 */
@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseEntity {

    /**
     * 생성일시 - 엔티티가 처음 생성(저장)된 시간
     *
     * @CreatedDate: Spring Data JPA가 자동으로 현재 시간을 넣어줌
     * @Column(updatable = false): 한 번 저장되면 수정 불가 (생성일시는 변하면 안 됨)
     */
    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdDttm;

    /**
     * 수정일시 - 엔티티가 마지막으로 수정된 시간
     *
     * @LastModifiedDate: 엔티티가 수정될 때마다 Spring Data JPA가 자동으로 현재 시간으로 갱신
     */
    @LastModifiedDate
    private LocalDateTime lastModifiedDttm;
}
