package ua.kpi.comsys.dop;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderProcessorTest {

    private OrderProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new OrderProcessor();
    }

    @Test
    @DisplayName("process() throws IllegalArgumentException with exact message when status is null")
    void shouldThrowWhenStatusIsNull() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> processor.process(null)
        );
        assertEquals("Status cannot be null", exception.getMessage());
    }

    @Test
    @DisplayName("process() formats Pending status strictly according to specification")
    void shouldProcessPendingStatus() {
        OrderStatus status = new Pending();

        String expected = """
                Order Status: PENDING
                Details: Order is currently pending processing.""";

        assertEquals(expected, processor.process(status));
    }

    @Test
    @DisplayName("process() formats Paid status strictly according to specification")
    void shouldProcessPaidStatus() {
        OrderStatus status = new Paid("PAY-98765", new BigDecimal("250.50"));

        String expected = """
                Order Status: PAID
                Details: Payment ID: PAY-98765, Amount: $250.50""";

        assertEquals(expected, processor.process(status));
    }

    @Test
    @DisplayName("process() formats Shipped status strictly according to specification")
    void shouldProcessShippedStatus() {
        OrderStatus status = new Shipped("TRK-554433", LocalDate.of(2026, 12, 13));

        String expected = """
                Order Status: SHIPPED
                Details: Tracking Code: TRK-554433, Dispatch Date: 2026-12-13""";

        assertEquals(expected, processor.process(status));
    }

    @Test
    @DisplayName("process() formats Cancelled status strictly according to specification")
    void shouldProcessCancelledStatus() {
        OrderStatus status = new Cancelled("Out of stock");

        String expected = """
                Order Status: CANCELLED
                Details: Reason: Out of stock""";

        assertEquals(expected, processor.process(status));
    }
}
