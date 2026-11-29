package com.slowboard.member.repository;

import com.slowboard.member.domain.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
    /* 기본 메서드는 포함되어 있음(save, findById, delete 등) */
}
