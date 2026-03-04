package com.paymentstraining.domain.member.entity.Enum;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Grade {
    DIAMOND(15, 300000),
    GOLD(10, 200000),
    SILVER(5, 5000),
    BRONZE(1, 0);

    private final int pointRate; // 포인트 제공
    private final int minAmount; // 포인트 제공 결제 금액 기준

    // totalAmount 에 따라 등급 변경 정적 메소드
    public static Grade determineGrade(Long totalAmount) {
        // Grade 는 values() 에서 반복
        for (Grade grade : values()) {
            // totalAmount 가 grade.getPointRate (위에 조건) 보다 크거나 같으면 grade 로 전환
            if (totalAmount >= grade.getPointRate()) {
                return grade;
            }
        }
        // 정적 메소드 호출부
        return BRONZE;
    }

}
