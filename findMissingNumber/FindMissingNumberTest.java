
package findMissingNumber;

import fIndMiissingNumber.Task;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class FindMissingNumberTest {

    @Test
    public void testFindMissingNumber() {
        // Given
        Task number = new Task();

        // When
        int[] numbers = {1, 2, 4, 5, 6};

        // Check
        assertEquals(3, number.findMissingNumber(numbers));
    }

    @Test
    public void testFindDuplicates() {
        // Given
        Task number = new Task();

        // When
        int[] numbers = {1, 2, 3, 2, 4, 3, 5};
        int[] result = {2, 3};

        // Check
        assertArrayEquals(result, number.findDuplicates(numbers));
    }
}

