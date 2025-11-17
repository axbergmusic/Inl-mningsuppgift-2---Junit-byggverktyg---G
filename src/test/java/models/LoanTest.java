package models;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import utilities.GenderType;
import utilities.LoanStatus;

import java.time.LocalDate;

/**
 * Test for the {@link Loan} class.
 * <p>
 * Tests if the due date assigned upon a loan extends 14 days.
 * </p>
 */
public class LoanTest {
    /**
     * Tests that the due date is 14 days after loan object is created.
     */
	//VG
	@Test
	public void testDueDate() {
        Book book = new Book(1, "Drakarna", "Pelle", "2348", "", 500);
        Customer customer = new Customer("Mr", "Anders",
                "Andersson", "Vägen 11", "0733847534",
                "andersandersson@gmail.com", 12, GenderType.MALE);
        Loan loan = new Loan(1, customer, book);
        assertEquals(LocalDate.now().plusDays(14), loan.getDueDate());
   }
}