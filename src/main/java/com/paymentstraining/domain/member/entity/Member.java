package com.paymentstraining.domain.member.entity;

import com.paymentstraining.common.entity.Base;
import com.paymentstraining.domain.member.entity.Enum.Grade;
import com.paymentstraining.domain.member.entity.Enum.MemberRole;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "mambers")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member extends Base {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true) // null 이면 안돼고, 고유번호여야한다.
    private String memberUid;

    @Column(nullable = false, length = 50) // null 이면 안돼고, 길이 50 바이트(영어 50자)까지 가능
    private String name;

    @Column(nullable = false, length = 100) // 길이 100 바이트 (영어 100자)까지 가능
    private String email;

    @Column(nullable = false, length = 100)
    private String password;

    @Column(nullable = false, length = 25) // 길이 25 바이트 (영어 25자)까지 가능 -> 번호 11자 이니까 25까지는 괜찮을 듯
    private String phoneNo;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING) // Enum String 타입 활용
    private MemberRole role;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Grade grade;

    @Column(nullable = false)
    private LocalDateTime gradeAt;

    @Column(nullable = false)
    private Long point;

    @Column(nullable = false)
    private Long totalPriceAmount;

    @Column(nullable = false)
    private boolean deleted;

    private String refreshToken;

    private String refreshJti;

    private LocalDateTime refreshExpiresAt;

    // entity 정적 메소드 호출부
    public static Member register(SaveMemberRequest request, String encodedPassword) {
        Member member = new Member();
        member.name = request.getName();
        member.email =request.getEmail();
        member.password = encodedPassword;
        member.phoneNo = request.getPhoneNo();
        member.role = MemberRole.ROLE_USER;
        member.grade = Grade.BRONZE;
        member.gradeAt = LocalDateTime.now();
        member.point = 0L; // 0포인트 부터 시작 (Long)
        member.totalPriceAmount = 0L; // o원부터 시작 (Long)
        member.deleted = false;
        return member;
    }
}
