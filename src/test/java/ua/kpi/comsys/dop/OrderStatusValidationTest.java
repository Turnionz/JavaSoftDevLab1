package ua.kpi.comsys.dop;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class OrderStatusValidationTest {

    @Test
    @DisplayName("Pending record creates successfully")
    void shouldCreatePending() {
        Pending pending = assertDoesNotThrow(Pending::new);
        assertEquals(new Pending(), pending);
    }

    @Test
    @DisplayName("Paid record creates successfully with valid arguments")
    void shouldCreatePaidWithValidData() {
        Paid paid = assertDoesNotThrow(() -> new Paid("PAY-2026-001", new BigDecimal("149.99")));
        assertEquals("PAY-2026-001", paid.paymentID());
        assertEquals(new BigDecimal("149.99"), paid.amount());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   ", "\t\n"})
    @DisplayName("Paid throws IllegalArgumentException when paymentID is null or blank")
    void shouldThrowWhenPaidPaymentIdIsNullOrBlank(String invalidId) {
        BigDecimal validAmount = BigDecimal.TEN;
        assertThrows(IllegalArgumentException.class, () -> new Paid(invalidId, validAmount));
    }

    @Test
    @DisplayName("Paid throws IllegalArgumentException when amount is null, zero, or negative")
    void shouldThrowWhenPaidAmountIsInvalid() {
        assertThrows(IllegalArgumentException.class, () -> new Paid("PAY-001", null));
        assertThrows(IllegalArgumentException.class, () -> new Paid("PAY-001", BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> new Paid("PAY-001", new BigDecimal("-0.01")));
    }

    @Test
    @DisplayName("Shipped record creates successfully with valid arguments")
    void shouldCreateShippedWithValidData() {
        LocalDate date = LocalDate.of(2026, 12, 13);
        Shipped shipped = assertDoesNotThrow(() -> new Shipped("UA123456789", date));
        assertEquals("UA123456789", shipped.trackingCode());
        assertEquals(date, shipped.dispatchDate());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   ", "\t"})
    @DisplayName("Shipped throws IllegalArgumentException when trackingCode is null or blank")
    void shouldThrowWhenShippedTrackingCodeIsNullOrBlank(String invalidCode) {
        LocalDate validDate = LocalDate.of(2026, 12, 13);
        assertThrows(IllegalArgumentException.class, () -> new Shipped(invalidCode, validDate));
    }

    @Test
    @DisplayName("Shipped throws IllegalArgumentException when dispatchDate is null")
    void shouldThrowWhenShippedDispatchDateIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Shipped("UA123456789", null));
    }

    @Test
    @DisplayName("Cancelled record creates successfully with valid reason")
    void shouldCreateCancelledWithValidData() {
        Cancelled cancelled = assertDoesNotThrow(() -> new Cancelled("Customer requested cancellation"));
        assertEquals("Customer requested cancellation", cancelled.reason());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   ", "\n"})
    @DisplayName("Cancelled throws IllegalArgumentException when reason is null or blank")
    void shouldThrowWhenCancelledReasonIsNullOrBlank(String invalidReason) {
        assertThrows(IllegalArgumentException.class, () -> new Cancelled(invalidReason));
    }
}
