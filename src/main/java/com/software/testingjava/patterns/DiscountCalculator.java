package com.software.testingjava.patterns;

import com.software.testingjava.domain.Order;
import java.math.BigDecimal;

public class DiscountCalculator {

    public BigDecimal calculateDiscountedTotal(Order order) {

        BigDecimal total = order.getItems().stream()
                .map(item -> item.getPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (order.getCustomer().isPremiumMember()) {
            total = total.multiply(new BigDecimal("0.90"));
        }

        return total;
    }
}