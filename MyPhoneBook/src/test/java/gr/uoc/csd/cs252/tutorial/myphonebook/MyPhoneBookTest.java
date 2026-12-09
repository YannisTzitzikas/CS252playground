package gr.uoc.csd.cs252.tutorial.myphonebook;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yannis Marketakis (marketak 'at' ics 'dot' forth 'dot' gr)
 */

public class MyPhoneBookTest {

    private MyPhoneBook phoneBook;

    @BeforeEach
    public void setUp() {
        phoneBook = new MyPhoneBook().loadWithTestData();
    }

    @Test
    public void testLookUpForName() {
        assertEquals("Bob",
                phoneBook.lookUpForName("+30222222222"));
    }

    @Test
    public void testLookUpForPhone() {
        assertTrue(phoneBook.lookUpForPhone("Alice")
                .contains("+30444444444"));
    }

    @Test
    public void testMultiplePhoneNumbers() {
        assertEquals(3, phoneBook.lookUpForPhone(
                "Eve", PhoneBookEntry.PhoneType.MOBILE).size());
    }

    @Test
    public void testUnknownPhoneNumber() {
        assertNull(phoneBook.lookUpForName("+30999999999"));
    }

    @Test
    public void testCaseInsensitiveSearch() {
        assertEquals(phoneBook.lookUpForPhone("Alice"),
                phoneBook.lookUpForPhone("alice"));
    }
}