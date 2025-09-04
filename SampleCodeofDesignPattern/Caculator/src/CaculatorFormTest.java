import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.concurrent.ThreadLocalRandom;
import static org.junit.jupiter.api.Assertions.*;

class CaculatorFormTest {
    static CaculatorForm calc = new CaculatorForm();
    private double evalInput(String input) {
        double result = Double.NaN;
        char [] in_array = input.toCharArray();
        try {
            for (char c : in_array) {
                if (c == ' ') // Skip space
                    continue;
                calc.testClick(Character.toString(c));
            }
            result = calc.getResult();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return result;
    }
    private void clearAll() {
        try {
            calc.testClick("Clear");
        } catch (Exception e) {
        }
    }

    @Test
    @DisplayName("Floating points")
    public void testFloatingPoint() {
        clearAll();
        double result = evalInput("0.6*0.7*0.8*0.9/2=");
        assertEquals(0.1512, result, 0);
    }
}