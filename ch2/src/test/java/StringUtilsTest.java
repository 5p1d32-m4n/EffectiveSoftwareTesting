import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    @Test
    void testBasicSubstringsBetween() {
        String[] result = StringUtils.substringsBetween("a[b]c[d]e", "[", "]");
        assertArrayEquals(new String[]{"b", "d"}, result);
    }

    @Test
    void testNullString() {
        String[] result = StringUtils.substringsBetween(null, "[", "]");
        assertNull(result);
    }

    @Test
    void testEmptyString() {
        String[] result = StringUtils.substringsBetween("", "[", "]");
        assertArrayEquals(new String[0], result);
    }

    @Test
    void testNoMatches() {
        String[] result = StringUtils.substringsBetween("abc", "[", "]");
        assertNull(result);
    }

    // Add your test experiments here!
}
