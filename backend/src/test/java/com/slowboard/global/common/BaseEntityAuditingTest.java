package com.slowboard.global.common;

import com.slowboard.member.domain.Member;
import com.slowboard.member.repository.MemberRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@SpringBootTest
@Transactional
public class BaseEntityAuditingTest {
    @Autowired
    private MemberRepository memberRepository;
    @Autowired
    private EntityManager entityManager;
    @Autowired
    private Clock clock;

    @Test
    void 저장하면_생성시각과_수정시각이_채워진다() {
        LocalDateTime before = LocalDateTime.now(clock).truncatedTo(ChronoUnit.MICROS);

        // saveAndFlush: 저장 후 바로 DB 반영
        Member saved = memberRepository.saveAndFlush(
                Member.create("audit@test.com", "encoded-password", "audit-tester")
        );

        Assertions.assertThat(saved.getCreatedAt()).isNotNull();
        Assertions.assertThat(saved.getCreatedAt()).isAfterOrEqualTo(before);
        Assertions.assertThat(saved.getUpdatedAt()).isEqualTo(saved.getCreatedAt());
    }

    @Test
    void DB에서_다시_읽은_시각이_저장한_시각과_같다() {
        Member saved = memberRepository.saveAndFlush(
                Member.create("audit2@test.com", "encoded-password", "audit-tester2")
        );

        // 엔티티가 영속성 컨텍스트에 남아있으므로 비워줘야 DB에 저장된 값을 확인 가능
        entityManager.clear();

        Member found = memberRepository.findById(saved.getId()).orElseThrow();

        Assertions.assertThat(found.getCreatedAt()).isEqualTo(saved.getCreatedAt());
    }
}
