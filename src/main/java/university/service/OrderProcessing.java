package university.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import university.exceptions.*;
import university.domain.*;

public abstract class OrderProcessing {

    protected static final Logger log = LoggerFactory.getLogger(OrderProcessing.class);
    protected final PaymentMethod paymentMethod;

    protected OrderProcessing(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public final void process(Order order) {
        try {
            log.info("Початок обробки замовлення №{}", order.getId());
            validate(order);
            calculate(order);
            pay(order);
            generateCheck(order);
            complete(order);
        } catch (AppException e) {
            log.warn("Бізнес-помилка: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Критичний збій системи", e);
            throw new OrderProcessingException("Помилка інфраструктури", e);
        }
    }

    protected void validate(Order order) {
        if (order.getTotalAmount() < 500) {
            throw new ValidationException("Сума замовлення замала (min = 500)");
        }
    }

    private void calculate(Order order) {
        double base = order.getTotalAmount();
        double fee = paymentMethod.calculateFee(base);
        double discount = paymentMethod.calculateDiscount(base);
        order.setTotalAmount(base + fee - discount);
        log.info("Розраховано: комісія {}, знижка {}. Разом: {}", fee, discount, order.getTotalAmount());
    }

    private void pay(Order order) throws PaymentException {
        paymentMethod.pay(order.getTotalAmount());
        order.setStatus("Paid");
        log.info("Оплата успішна. Статус: Paid");
    }


    protected abstract void generateCheck(Order order) throws CheckGenerationException;

    protected void complete(Order order) {
        order.setStatus("Check sent");
        log.info("Замовлення завершено. Статус: {}", order.getStatus());
    }
}

