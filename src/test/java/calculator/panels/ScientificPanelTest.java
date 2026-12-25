package calculator.panels;

import calculator.entities.Calculator;
import calculator.entities.SystemDetector;
import calculator.test.ArgumentsForTests;
import calculator.test.TestParent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.MockitoAnnotations;

import javax.swing.*;
import java.lang.reflect.InvocationTargetException;
import java.util.prefs.Preferences;
import java.util.stream.Stream;

import static calculator.entities.CalculatorView.VIEW_SCIENTIFIC;
import static calculator.entities.Texts.*;
import static calculator.utilities.CalculatorUtility.addThousandsDelimiter;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.when;

/**
 * ScientificPanelTest
 * <p>
 * This class tests the {@link ScientificPanel} class.
 *
 * @author Michael Ball
 * @version 4.0
 */
public class ScientificPanelTest extends TestParent
{
    private static final Logger LOGGER = LogManager.getLogger(ScientificPanelTest.class);

    static {
        System.setProperty("appName", ScientificPanelTest.class.getSimpleName());
    }

    @BeforeAll
    static void beforeAll()
    {
        mocks = MockitoAnnotations.openMocks(ScientificPanelTest.class);
    }

    @AfterAll
    static void afterAll()
    {
        LOGGER.info("Finished running {}", ScientificPanelTest.class.getSimpleName());
    }

    @BeforeEach
    void beforeEach() throws InterruptedException, InvocationTargetException
    {
        SwingUtilities.invokeAndWait(() -> {
            try {
                LOGGER.info("Starting test");
                calculator = spy(new Calculator());
                calculator.performViewMenuAction(actionEvent, VIEW_SCIENTIFIC);
                Preferences.userNodeForPackage(Calculator.class).clear(); // remove keys
                calculator.setSystemDetector(new SystemDetector());
                calculator.getScientificPanel().setCalculator(calculator); // links spyCalc to ScientificPanel
            }
            catch (Exception ignored) {
            }
        });
    }

    @AfterEach
    void afterEach() throws InterruptedException, InvocationTargetException
    {
        SwingUtilities.invokeAndWait(() -> {
            LOGGER.info("Test complete. Closing the calculator...");
            try {
                calculator.setVisible(false);
                calculator.dispose();
            }
            catch (Exception ignored) {}
        });
    }

    /* Valid Exponent */
    @ParameterizedTest()
    @MethodSource("getValidExponentCases")
    @DisplayName("Test Valid Exponent Button")
    void testExponentButton(String input, String expected)
    {
        when(actionEvent.getActionCommand())
                .thenReturn(input)
                .thenReturn(SQUARED);

        calculator.performNumberButtonAction(actionEvent);
        calculator.performSquaredButtonAction(actionEvent);

        assertEquals(addThousandsDelimiter(expected, calculator.getThousandsDelimiter()), calculator.getTextPaneValue(), "Text Pane result not as expected");
        assertEquals(expected, calculator.getValueAt(0), "values[0] result should be " + expected);
        assertEquals(EMPTY, calculator.getValueAt(1), "values[1] result` should be " + EMPTY);
        assertEquals(EMPTY, calculator.getValueAt(2), "values[2] result should be " + EMPTY);
    }

    private static Stream<Arguments> getValidExponentCases()
    {
        return Stream.of(
                Arguments.of(ZERO, ZERO),
                Arguments.of(FOUR, "16"),
                Arguments.of("4.1", "16.81"),
                Arguments.of("125", "15625")
        );
    }

    /* Invalid Exponent */
    @ParameterizedTest()
    @MethodSource("getInvalidExponentCases")
    @DisplayName("Test Invalid Exponent Button")
    void testInvalidExponentButton(String input, String expected)
    {
        when(actionEvent.getActionCommand())
                .thenReturn(input)
                .thenReturn(SQUARED);

        calculator.performNumberButtonAction(actionEvent);
        calculator.performSquaredButtonAction(actionEvent);

        assertEquals(expected, calculator.getTextPaneValue(), "Text Pane result not as expected");
        assertEquals(EMPTY, calculator.getValueAt(0), "values[0] result should be " + EMPTY);
        assertEquals(EMPTY, calculator.getValueAt(1), "values[1] result should be " + EMPTY);
        assertEquals(EMPTY, calculator.getValueAt(2), "values[2] result should be " + EMPTY);
    }

    private static Stream<Arguments> getInvalidExponentCases()
    {
        return Stream.of(
                Arguments.of(EMPTY, ENTER_A_NUMBER)
        );
    }
}
