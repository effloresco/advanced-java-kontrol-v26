package university.service;

import university.exceptions.*;

public interface PaymentMethod {
    void pay(double amount) throws PaymentException;

    default double calculateFee(double amount) {
        return 0;
    }

    default double calculateDiscount(double amount) {
        return 0;
    }
}

class TransferPayment implements PaymentMethod {
    @Override
    public void pay(double amount) {
    }

    @Override
    public double calculateFee(double amount) {
        return amount * 0.015;
    }

    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.03;
    }
}

