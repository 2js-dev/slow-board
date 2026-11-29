package com.slowboard.global.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;

/**
 * 애플리케이션의 "현재 시각" 기준
 * - LocalDateTime.now()를 인자 없이 호출하지 않고, 항상 이 Clock을 주입받아 LocalDateTime.now(clock)으로 쓴다.
 * - LocalDateTime.now()는 JVM 기본 시간대를 사용하므로 Docker 컨테이너, CI 서버 등에서 다르게 나올 수 있음(UTC 기준)
 */
@Configuration
public class TimeConfig {

    public static final ZoneId ZONE_ID = ZoneId.of("Asia/Seoul");

    @Bean
    public Clock clock() {
        return Clock.system(ZONE_ID);
    }
}
