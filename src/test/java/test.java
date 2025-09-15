import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Arrays;

class FactorizerTest {

    Factorizer PrimeFactors;

    @Test
    public void testNumberLessThanOrEqualToOne() {

        assertEquals(new ArrayList<>(), PrimeFactors.PrimeFactors(0));
        assertEquals(new ArrayList<>(), PrimeFactors.PrimeFactors(1));
        assertEquals(new ArrayList<>(), PrimeFactors.PrimeFactors(-10));
    }

    @Test
    void testPrimeNumber() {

        assertEquals(Arrays.asList(7), PrimeFactors.PrimeFactors(7));
        assertEquals(Arrays.asList(13), PrimeFactors.PrimeFactors(13));
    }

    @Test
    public void testCompositeNumber() {
        assertEquals(Arrays.asList(2, 2, 3), PrimeFactors.PrimeFactors(12));  // 12 = 2 × 2 × 3
        assertEquals(Arrays.asList(3, 5), PrimeFactors.PrimeFactors(15));    // 15 = 3 × 5
        assertEquals(Arrays.asList(2, 2, 2, 2, 5), PrimeFactors.PrimeFactors(80)); // 80 = 2^4 × 5
    }
}



