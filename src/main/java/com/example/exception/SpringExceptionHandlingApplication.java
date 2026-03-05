package com.example.exception;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 애플리케이션의 시작점(Entry Point)
 *
 * @SpringBootApplication 어노테이션은 다음 3가지를 포함함:
 * - @Configuration: 이 클래스가 설정 클래스임을 표시
 * - @EnableAutoConfiguration: Spring Boot의 자동 설정 기능 활성화
 * - @ComponentScan: 현재 패키지와 하위 패키지의 컴포넌트를 자동 스캔
 */
@SpringBootApplication
public class SpringExceptionHandlingApplication {

    public static void main(String[] args) {
        // Spring Boot 애플리케이션 실행
        // 내장 톰캣 서버가 시작되고, 모든 빈(Bean)이 초기화됨
        SpringApplication.run(SpringExceptionHandlingApplication.class, args);
    }

}
