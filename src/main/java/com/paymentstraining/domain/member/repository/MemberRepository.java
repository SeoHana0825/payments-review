package com.paymentstraining.domain.member.repository;

import com.paymentstraining.domain.member.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member,Long> {

}
