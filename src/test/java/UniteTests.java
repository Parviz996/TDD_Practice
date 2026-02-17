import org.example.Calculator;
import org.junit.*;

import static org.junit.Assert.assertEquals;

public class UniteTests {


    Calculator calculator = new Calculator();

    @BeforeClass
    public static void beforeAll() {
        System.out.println("Testler Bashladi...");
    }

    @Before
    public void beforeEach() {
        System.out.println("Open the ChromeDriver...");
    }

    @Test
    public void testAdd() {
        assertEquals(5, calculator.add(3, 2), 0.00001);
    }

    @Test
    public void testSubtract() {
        assertEquals(5, calculator.sub(15, 10), 0.0001);
    }

    @Test
    public void testPower() {
        double result = calculator.add(5, 6) + calculator.sub(10, 7);
        assertEquals(14, result, 0.0001);
    }

    @After
    public void afterEach() {
        System.out.println("Quit the ChromeDriver...");
    }

    @AfterClass
    public static void afterAll() {
        System.out.println("Testler Bitdi...");


    }

}
