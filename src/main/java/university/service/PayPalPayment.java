package university.service;

import university.exceptions.PaymentException;

public class PayPalPayment implements PaymentMethod {
    @Override
    public void pay(double amount) throws PaymentException {
        if (amount < 200) throw new PaymentException("Мінімальна сума для PayPal - 200");
    }
}
