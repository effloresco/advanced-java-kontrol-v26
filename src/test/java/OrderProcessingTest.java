
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import university.domain.Order;
import university.exceptions.*;
import university.domain.*;
import university.service.*;

import static org.junit.jupiter.api.Assertions.*;

class OrderProcessingTest {
    private OrderService orderService;
    private OrderItem[] defaultItems;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
        defaultItems = new OrderItem[]{ new OrderItem("book", 600) };
    }

    @Test
    void testCycle() {
        Order order = new Order(1, "6@m.com", defaultItems);
        OrderProcessor processor = new OrderProcessor(new PayPalPayment());
        processor.process(order);
        assertEquals("Check sent", order.getStatus());
    }

    @ParameterizedTest
    @CsvSource({"499, false", "500, true"})
    void testMinAmount(double price, boolean shouldPass) {
        Order order = new Order(2, "5@m.com", new OrderItem[]{new OrderItem("toy", price)});
        OrderProcessing processor = new OrderProcessor(new CardPayment());

        if (shouldPass) assertDoesNotThrow(() -> processor.process(order));
        else assertThrows(ValidationException.class, () -> processor.process(order));
    }

    @Test
    void testCardLimit() {
        Order order = new Order(3, "4@m.com", new OrderItem[]{new OrderItem("PC", 30000)});
        OrderProcessing processor = new OrderProcessor(new CardPayment());
        assertThrows(PaymentException.class, () -> processor.process(order));
    }

    @Test
    void testCheckException() {
        Order emptyOrder = new Order(4, "3@m.com", new OrderItem[0]);
        OrderProcessing processor = new OrderProcessor(new PayPalPayment());
        assertThrows(ValidationException.class, () -> processor.process(emptyOrder));
    }

    @Test
    void testSearch() {
        Order order = new Order(10, "2@m.com", defaultItems);
        orderService.save(order);
        assertTrue(orderService.findById(10).isPresent());
        assertTrue(orderService.findById(99).isEmpty());
    }


    @Test
    void testCopying() {
        OrderItem[] items = { new OrderItem("apple", 100) };
        Order order = new Order(1, "1@m.com", items);
        items[0] = new OrderItem("banana", 200);
        assertNotEquals(200, order.getItems()[0].getPrice());
    }
}
