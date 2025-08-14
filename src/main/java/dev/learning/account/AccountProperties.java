package dev.learning.account;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AccountProperties {
    private final Integer defaultAccountAmount;
    private final Double transferCommission;

    public AccountProperties(
            @Value("${account.default-amount}") Integer defaultAccountAmount,
            @Value("${account.transfer-commission}") Double transferCommission
    ) {
        this.defaultAccountAmount = defaultAccountAmount;
        this.transferCommission = transferCommission;
    }

    public Integer getDefaultAccountAmount() {
        return defaultAccountAmount;
    }

    public Double getTransferCommission() {
        return transferCommission;
    }
}
