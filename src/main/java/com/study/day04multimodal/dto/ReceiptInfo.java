package com.study.day04multimodal.dto;

import java.util.Date;
import java.util.List;

public record ReceiptInfo(
        String vendor,
        String totalAmount, // 금액은 String (또는 Long)
        Date date,          // 날짜를 Date 타입으로 변경
        List<String> items
) {
}