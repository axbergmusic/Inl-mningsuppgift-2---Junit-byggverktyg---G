package models;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Tests for the {@link BookCatalog} class.
 * <p>
 * Verifies that books can be added, found by title independent of upper/lowercase or trailing white spaces, not found.
 * </p>
 */
public class BookCatalogTest {

    private BookCatalog bc;
    private Book book1;

    public BookCatalogTest() {
        bc = new BookCatalog();
        book1 = new Book(1, "Learning Java", "", "", "", 0);
        bc.addBook(book1);
    }

    /**
     * Verifies a book object has been added to the book catalog array.
     */
    //G
    @Test
    public void testAddABook() {
        Book book2 = new Book(2, "Test", "", "", "", 0);

        bc.addBook(book2);

        assertEquals(2, bc.getNumberOfBooks(), "Number of books should be 2");
        assertEquals(book2, bc.getBookArray()[1], "Array slot 1 should be equal to book2");
    }

    /**
     * Verifies a book object can be found based on a given string as a search word.
     */
    //G
    @Test
    public void testFindBook() {
        String title = "Learning Java";

        assertDoesNotThrow(() -> {
            Book compare = bc.findBook(title);
            assertEquals(title, compare.getTitle(), "Title should be equal to compare title");
        });
    }

    /**
     * Verifies a book object can be found based on a given string as a search
     * word independent of upper/lower case letters.
     */
    //G
    @Test
    public void testFindBookIgnoringCase() {
        String title = "learning java";

        assertDoesNotThrow(() -> {
            Book compare = bc.findBook(title);
            assertEquals(book1.getTitle(), compare.getTitle(), "Title should be equal to compare title");
        });
    }

    /**
     * Verifies a book object can be found based on a given string as a search
     * word independent of leading/trailing white spaces.
     */
    //G
    @Test
    public void testFindBookWithExtraSpaces() {
        String title = "Learning Java  ";

        assertDoesNotThrow(() -> {
            Book compare = bc.findBook(title);
            assertEquals(book1.getTitle(), compare.getTitle(), "Title should be equal to compare title");
        });
    }

    /**
     * Verifies that if a string given as search word does not match any of the book object's titles in the catalog
     * it throws an error.
     * @throws BookNotFoundException
     */
    //VG
    // This test should throw BookNotFoundException in order to pass.
    @Test
    public void testFindBookThatDoesntExist() throws BookNotFoundException {
        String title = "This is not a Book";

        assertThrows(BookNotFoundException.class, () -> bc.findBook(title));
    }

}
