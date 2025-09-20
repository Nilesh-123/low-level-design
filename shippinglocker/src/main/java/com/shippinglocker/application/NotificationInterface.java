package com.shippinglocker.application;

import com.shippinglocker.application.account.Account;

public interface NotificationInterface {
    void sendNotification(String message, Account user);
}
