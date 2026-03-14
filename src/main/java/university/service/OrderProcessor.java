package university.service;

import university.domain.Order;
import university.exceptions.CheckGenerationException;

public class OrderProcessor extends OrderProcessing {
    public OrderProcessor(PaymentMethod paymentMethod) {
        super(paymentMethod);
    }

    @Override
    protected void generateCheck(Order order) throws CheckGenerationException {
        if (order.getItems().length == 0) {
            throw new CheckGenerationException("Неможливо створити чек для порожнього замовлення");
        }
        log.info("Чек згенеровано для {}", order.getEmail());
    }
}

