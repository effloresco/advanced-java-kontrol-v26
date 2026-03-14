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

class CardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) throws PaymentException {
        if (amount > 25000) throw new PaymentException("Сума перевищує ліміт 25000");
    }
}

class PayPalPayment implements PaymentMethod {
    @Override
    public void pay(double amount) throws PaymentException {
        if (amount < 200) throw new PaymentException("Мінімальна сума для PayPal - 200");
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

