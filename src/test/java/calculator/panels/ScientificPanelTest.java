package calculator.panels;

import calculator.entities.Calculator;
import calculator.entities.SystemDetector;
import calculator.test.TestParent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.MockitoAnnotations;

import javax.swing.*;
import javax.swing.text.StyleConstants;
import java.lang.reflect.InvocationTargetException;
import java.util.prefs.Preferences;
import java.util.stream.Stream;

import static calculator.entities.CalculatorView.VIEW_SCIENTIFIC;
import static calculator.entities.Texts.*;
import static calculator.utilities.CalculatorUtility.addThousandsDelimiter;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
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

    /* Valid X_TO_THE_POWER_OF_Y */
    @ParameterizedTest(name = "({0})^({1}) = {2}")
    @MethodSource("getValidPowerCases")
    @DisplayName("Test Valid x^y Button")
    void testValidPowerButton(String base, String exponent, String expected) throws Exception
    {
        SwingUtilities.invokeAndWait(() -> {
            enterSignedInteger(base);
            calculator.getScientificPanel().getButtonVariableSquared().doClick(0);
            enterSignedInteger(exponent);

            assertEquals(base + "^" + exponent, calculator.getValueAt());
            assertPowerDisplay(base + exponent, base.length());
            calculator.getButtonEquals().doClick(0);
            assertFalse(calculator.isSuperScriptActive());
            assertPowerDisplay(expected, expected.length());
        });
    }

    private static Stream<Arguments> getValidPowerCases()
    {
        return Stream.of(
                Arguments.of(TWO, FOUR, "16"),
                Arguments.of(TWO, "-2", "0.25"),
                Arguments.of("-2", FOUR, "16"),
                Arguments.of("-2", "-2", "0.25"),
                Arguments.of("-2", THREE, "-8"),
                Arguments.of(TWO, ZERO, ONE),
                Arguments.of(TWO, "10", "1,024")
        );
    }

    private void enterSignedInteger(String number)
    {
        for (String digit : number.replace(SUBTRACTION, EMPTY).split("")) {
            calculator.getNumberButtons().stream()
                    .filter(button -> digit.equals(button.getText()))
                    .findFirst().orElseThrow().doClick(0);
        }
        if (number.startsWith(SUBTRACTION)) calculator.getButtonNegate().doClick(0);
    }

    @Test
    void exponentFormattingSurvivesNegationAndResetsAfterEquals() throws Exception
    {
        SwingUtilities.invokeAndWait(() -> {
            JButton power = calculator.getScientificPanel().getButtonVariableSquared();
            calculator.getButton2().doClick(0);
            power.doClick(0);
            calculator.getButton2().doClick(0);
            calculator.getButtonNegate().doClick(0);
            assertEquals("2^-2", calculator.getValueAt());
            assertPowerDisplay("2-2", 1);
            calculator.getButtonEquals().doClick(0);
            assertFalse(calculator.isSuperScriptActive());
            assertPowerDisplay("0.25", 4);

            calculator.getButton2().doClick(0);
            power.doClick(0);
            calculator.getButton4().doClick(0);
            assertPowerDisplay("24", 1);
            calculator.getButtonEquals().doClick(0);
            assertFalse(calculator.isSuperScriptActive());
            assertPowerDisplay("16", 2);

            calculator.getButton2().doClick(0);
            power.doClick(0);
            calculator.getButton4().doClick(0);
            power.doClick(0);
            assertFalse(calculator.isSuperScriptActive());
            assertPowerDisplay("24", 1);
            calculator.getButtonAdd().doClick(0);
            calculator.getButton1().doClick(0);
            calculator.getButtonEquals().doClick(0);
            assertPowerDisplay("17", 2);
        });
    }

    private void assertPowerDisplay(String expected, int normalLength)
    {
        assertEquals(expected, calculator.getTextPaneValue());
        var document = calculator.getTextPane().getStyledDocument();
        int start = document.getLength() - expected.length();
        for (int i = 0; i < expected.length(); i++) {
            var attributes = document.getCharacterElement(start + i).getAttributes();
            assertEquals(i >= normalLength, StyleConstants.isSuperscript(attributes), "Character " + i);
        }
    }

    /* Invalid X_TO_THE_POWER_OF_Y */
    @ParameterizedTest(name = "{0}")
    @MethodSource("getInvalidPowerCases")
    @DisplayName("Test Invalid x^y Button")
    void testInvalidPowerButton(String scenario, String base, String exponent) throws Exception
    {
        SwingUtilities.invokeAndWait(() -> {
            if (!base.isEmpty()) enterSignedInteger(base);
            calculator.getScientificPanel().getButtonVariableSquared().doClick(0);
            if (base.isEmpty()) {
                assertEquals(ENTER_A_NUMBER, calculator.getTextPaneValue());
                assertFalse(calculator.isSuperScriptActive());
                assertEquals(EMPTY, calculator.getActiveOperator());
                assertEquals(EMPTY, calculator.getValueAt());
            } else {
                if (SUBTRACTION.equals(exponent)) calculator.getButtonNegate().doClick(0);
                assertEquals(base + "^" + exponent, calculator.getValueAt());
                assertEquals(EMPTY, calculator.getScientificPanel().performXToThePowerOfY());
                assertPowerDisplay(base + exponent, base.length());
            }
        });
    }

    private static Stream<Arguments> getInvalidPowerCases()
    {
        return Stream.of(
                Arguments.of("Missing base", EMPTY, EMPTY),
                Arguments.of("Missing exponent", TWO, EMPTY),
                Arguments.of("Exponent sign without digits", TWO, SUBTRACTION)
        );
    }
}
