package university.service;

import university.exceptions.PaymentException;

public class CardPayment implements PaymentMethod {
    @Override
    public void pay(double amount) throws PaymentException {
        if (amount > 25000) throw new PaymentException("Сума перевищує ліміт 25000");
    }
}