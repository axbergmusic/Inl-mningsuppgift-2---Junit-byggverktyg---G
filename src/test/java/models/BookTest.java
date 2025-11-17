package models;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests for the {@link Book} class.
 * <p>
 * Tests if the equal method is working based on book id.
 * </p>
 */
class BookTest {
    /**
     * Tests if the two book objects with the same book id are equal.
     */
	//G
	@Test
	public void test2EqualBooks() {
        Book book1 = new Book(1, "A book", "Someone", "1337", " ", 500);
        Book book2 = new Book(1, "A book", "Someone", "1337", " ", 500);
        assertEquals(book1, book2, "Books with same id should be equal");
	}

    /**
     * Tests if the two book objects with different book id are not equal.
     */
	//G
	@Test
	public void test2NonEqualBooks() {
        Book book1 = new Book(1, "A book", "Someone", "1337", " ", 500);
        Book book2 = new Book(2, "A book", "Someone", "1337", " ", 500);
        assertNotEquals(book1, book2, "Books without same id should not be equal");
	}

}
