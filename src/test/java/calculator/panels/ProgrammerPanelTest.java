package calculator.panels;

import calculator.entities.Calculator;
import calculator.exceptions.CalculatorError;
import calculator.test.ArgumentsForTests;
import calculator.test.TestParent;
import calculator.entities.CalculatorBase;
import calculator.entities.SystemDetector;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.MockitoAnnotations;

import javax.swing.*;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.ParseException;
import java.util.prefs.Preferences;
import java.util.stream.Stream;

import static calculator.entities.CalculatorBase.*;
import static calculator.entities.CalculatorByte.*;
import static calculator.entities.CalculatorView.VIEW_PROGRAMMER;
import static calculator.entities.Texts.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.when;

/**
 * ProgrammerPanelTest
 * <p>
 * This class tests the {@link ProgrammerPanel} class.
 *
 * @author Michael Ball
 * @version 4.0
 */
class ProgrammerPanelTest extends TestParent
{
    private static final Logger LOGGER = LogManager.getLogger(ProgrammerPanelTest.class);

    static {
        System.setProperty("appName", ProgrammerPanelTest.class.getSimpleName());
    }

    @BeforeAll
    static void beforeAll()
    {
        mocks = MockitoAnnotations.openMocks(BasicPanelTest.class);
    }

    @AfterAll
    static void afterAll()
    {
        LOGGER.info("Finished running {}", ProgrammerPanel.class.getSimpleName());
    }

    @BeforeEach
    void beforeEach() throws InterruptedException, InvocationTargetException
    {
        SwingUtilities.invokeAndWait(() -> {
            try {
                LOGGER.info("Starting test");
                calculator = spy(new Calculator());
                calculator.performViewMenuAction(actionEvent, VIEW_PROGRAMMER);
                Preferences.userNodeForPackage(Calculator.class).clear(); // remove keys
                calculator.setSystemDetector(new SystemDetector());
                calculator.getProgrammerPanel().setCalculator(calculator); // links spyCalc to ProgrammerPanel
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

    /* Valid OR */
    @ParameterizedTest
    @DisplayName("Test Valid OR Button Cases")
    @MethodSource("validOrButtonCases")
    void testValidOrButtonCases(ArgumentsForTests arguments)
    {
        postConstructCalculator();

        setupWhenThen(actionEvent, arguments);

        String previousHistory = calculator.getHistoryTextPaneValue();
        previousHistory = performTest(arguments, previousHistory, LOGGER);

        assertHistory(arguments, previousHistory);
    }

    private static Stream<ArgumentsForTests> validOrButtonCases()
    {
        return Stream.of(
                ArgumentsForTests.builder(OR)
                        .firstNumber("5").secondUnaryResult(OR).firstUnaryResult("5 OR").build(),
                ArgumentsForTests.builder(OR)
                        .firstNumber("5").firstBinaryOperator(OR).firstBinaryResult("5 OR")
                        .secondNumber("7").secondBinaryOperator(EQUALS).secondBinaryResult("7").build(),
                ArgumentsForTests.builder(OR).testName("Test 5.5 OR 7.4 =")
                        .firstNumber("5.5").firstBinaryOperator(OR).firstBinaryResult("5.5 OR")
                        .secondNumber("7.4").secondBinaryOperator(EQUALS).secondBinaryResult("7").build()
        );
    }

    /* Invalid NOT */

    /* Invalid OR */
    @ParameterizedTest
    @DisplayName("Test Invalid OR Button Cases")
    @MethodSource("invalidOrButtonCases")
    void testPushOrWhenValuesAtZeroNotSet(ArgumentsForTests arguments)
    {
        postConstructCalculator();

        setupWhenThen(actionEvent, arguments);

        String previousHistory = calculator.getHistoryTextPaneValue();
        previousHistory = performTest(arguments, previousHistory, LOGGER);

        assertHistory(arguments, previousHistory);
    }

    private static Stream<ArgumentsForTests> invalidOrButtonCases()
    {
        return Stream.of(
                ArgumentsForTests.builder(OR).firstBinaryResult(OR).firstBinaryResult(EMPTY + ARGUMENT_SEPARATOR + ENTER_A_NUMBER).build()
                //, more
        );
    }

    /* Invalid XOR */
    @ParameterizedTest
    @DisplayName("Test Invalid XOR Button Cases")
    @MethodSource("invalidXorButtonCases")
    void testInvalidXorButtonCases(ArgumentsForTests arguments)
    {
        postConstructCalculator();

        setupWhenThen(actionEvent, arguments);

        String previousHistory = calculator.getHistoryTextPaneValue();
        previousHistory = performTest(arguments, previousHistory, LOGGER);

        assertHistory(arguments, previousHistory);
    }

    private static Stream<ArgumentsForTests> invalidXorButtonCases()
    {
        return Stream.of(
                // TODO: Add cases
                ArgumentsForTests.builder(XOR).firstBinaryResult(XOR).firstBinaryResult(EMPTY + ARGUMENT_SEPARATOR + ENTER_A_NUMBER).build()
        );
    }

    /* Valid NOT */
    @ParameterizedTest
    @DisplayName("Test Valid NOT Button Cases")
    @MethodSource("validNotButtonCases")
    void testValidNotButtonCases(ArgumentsForTests arguments)
    {
        postConstructCalculator();

        setupWhenThen(actionEvent, arguments);

        calculator.setCalculatorBase(arguments.getCurrentBase());
        calculator.setPreviousBase(arguments.getPreviousBase());
        calculator.setCalculatorByte(arguments.getCalculatorByte());
        // copilot edit
        if (!arguments.getFirstNumber().isEmpty()) {
            String firstNumber = arguments.getFirstNumber().replace(BLANK, EMPTY);
            if (calculator.getCalculatorBase() != BASE_DECIMAL) {
                // Convert from the explicitly set current base to decimal
                calculator.getValues()[0] = calculator.convertFromBaseToBase(calculator.getCalculatorBase(), BASE_DECIMAL, firstNumber);
            } else {
                // Already in decimal format, use as-is
                calculator.getValues()[0] = firstNumber;
            }
        }
        if (!arguments.getSecondNumber().isEmpty()) {
            String secondNumber = arguments.getSecondNumber().replace(BLANK, EMPTY);
            if (calculator.getCalculatorBase() != BASE_DECIMAL) {
                calculator.getValues()[1] = calculator.convertFromBaseToBase(calculator.getCalculatorBase(), BASE_DECIMAL, secondNumber);
            } else {
                calculator.getValues()[1] = secondNumber;
            }
        }
        String previousHistory = calculator.getHistoryTextPaneValue();
        previousHistory = performTest(arguments, previousHistory, LOGGER);

        assertHistory(arguments, previousHistory);
    }

    private static Stream<ArgumentsForTests> validNotButtonCases()
    {
        // TODO: Need a way to set the base and byte
        return Stream.of(
                ArgumentsForTests.builder(NOT)
                        .currentBase(BASE_BINARY)
                        .previousBase(BASE_HEXADECIMAL)
                        .calculatorByte(BYTE_BYTE)
                        .firstNumber("0000 1011")
                        .firstUnaryOperator(NOT)
                        .firstUnaryResult("-12|1111 0100").build(),
                ArgumentsForTests.builder(NOT)
                        .currentBase(BASE_DECIMAL)
                        .previousBase(BASE_OCTAL)
                        .calculatorByte(BYTE_BYTE)
                        .firstNumber("5").firstUnaryResult("...11111010").build()
        );
    }

    /* Valid AND */
    @ParameterizedTest
    @DisplayName("Test Valid AND Button Cases")
    @MethodSource("validAndButtonCases")
    void testPerformAdd(ArgumentsForTests arguments)
    {
        postConstructCalculator();

        setupWhenThen(actionEvent, arguments);

        String previousHistory = calculator.getHistoryTextPaneValue();
        previousHistory = performTest(arguments, previousHistory, LOGGER);

        assertHistory(arguments, previousHistory);
    }

    private static Stream<ArgumentsForTests> validAndButtonCases()
    {
        return Stream.of(
                ArgumentsForTests.builder(AND).firstNumber("5").firstBinaryOperator(AND).firstBinaryResult("5|5 " + AND)
                        .secondNumber("6").secondBinaryOperator(EQUALS).secondBinaryResult(EMPTY + "|4").build()
        );
    }

    /* Invalid AND */
    @ParameterizedTest
    @DisplayName("Test Invalid AND Button Cases")
    @MethodSource("invalidAndButtonCases")
    void testClickedButtonAndWhenTextPaneBlank(ArgumentsForTests arguments)
    {
        postConstructCalculator();

        setupWhenThen(actionEvent, arguments);

        String previousHistory = calculator.getHistoryTextPaneValue();
        previousHistory = performTest(arguments, previousHistory, LOGGER);

        assertHistory(arguments, previousHistory);
    }

    private static Stream<ArgumentsForTests> invalidAndButtonCases()
    {
        /*
         * case 1: Clicked AND when textPane is blank, expect prompt to enter a number
         * case 2: Clicked AND when textPane contains badText (ENTER_A_NUMBER), expect prompt to enter a number
         * case 3: Enter 1 number. Click AND. Click AND again. Expect prompt to enter a number
         */
        return Stream.of(
                ArgumentsForTests.builder(AND).firstBinaryOperator(AND).firstBinaryResult(EMPTY + ARGUMENT_SEPARATOR + ENTER_A_NUMBER).build(),
                ArgumentsForTests.builder(AND).firstNumber(ENTER_A_NUMBER).firstUnaryResult(AND).firstUnaryResult(EMPTY + ARGUMENT_SEPARATOR + ENTER_A_NUMBER).build(),
                ArgumentsForTests.builder(AND).firstNumber(FIVE).firstBinaryOperator(AND).firstBinaryResult("5|5 " + AND)
                        .secondBinaryOperator(AND).secondBinaryResult(EMPTY + ARGUMENT_SEPARATOR + ENTER_A_NUMBER).build()
        );
    }

    /* Programmer Binary Operators After Equals */
    @ParameterizedTest(name = "Test {0} button after previous = result uses textPane value as first operand")
    @DisplayName("Programmer binary operators after = should move textPane result to values[0]")
    @MethodSource("programmerBinaryOperatorAfterEqualsResultCases")
    void testProgrammerBinaryOperatorAfterEqualsResult(String operator, String secondNumber, String expectedResult)
    {
        when(actionEvent.getActionCommand())
                .thenReturn(ONE)
                .thenReturn(ADDITION)
                .thenReturn(TWO)
                .thenReturn(EQUALS)
                .thenReturn(operator)
                .thenReturn(secondNumber)
                .thenReturn(EQUALS);

        // 1 + 2 = 3 (all values cleared by resetValues after =)
        calculator.performNumberButtonAction(actionEvent);
        calculator.performAddButtonAction(actionEvent);
        calculator.performNumberButtonAction(actionEvent);
        calculator.performEqualsButtonAction(actionEvent);
        assertEquals(THREE, calculator.getTextPaneValue(), "textPane should show 3 after 1 + 2 =");
        assertEquals(EMPTY, calculator.getValues()[0], "values[0] should be empty after =");

        // Press the programmer binary operator — the bug was here
        performNextOperatorAction(calculator, actionEvent, LOGGER, operator);
        assertEquals(THREE + SPACE + operator, calculator.getTextPaneValue(),
                "textPane should show result + operator after pressing " + operator);
        assertEquals(THREE, calculator.getValues()[0],
                "values[0] should be 3 (from textPane) after pressing " + operator);
        assertEquals(EMPTY, calculator.getValues()[3],
                "values[3] should be EMPTY after pressing " + operator);
        assertEquals(EMPTY, calculator.getValues()[1],
                "values[1] should be EMPTY after pressing " + operator);

        // Complete the operation with a second number and equals
        calculator.performNumberButtonAction(actionEvent);
        calculator.performEqualsButtonAction(actionEvent);
        assertEquals(expectedResult, calculator.getTextPaneValue(),
                "Final result not as expected for 3 " + operator + " " + secondNumber);
    }

    private static Stream<Arguments> programmerBinaryOperatorAfterEqualsResultCases()
    {
        return Stream.of(
                Arguments.of(OR, FIVE, SEVEN),  // 3 OR 5  = 7  (011 | 101 = 111)
                Arguments.of(AND, SIX, TWO),    // 3 AND 6 = 2  (011 & 110 = 010)
                Arguments.of(XOR, FIVE, SIX)    // 3 XOR 5 = 6  (011 ^ 101 = 110)
        );
    }

    // TODO: Place these single tests within their corresponding Parameterized test.
    @Test
    @DisplayName("Test OR with negative decimal and positive decimal")
    void testPerformOrWithNegativeDecimalValue()
    {
        calculator.setCalculatorBase(BASE_DECIMAL);
        calculator.getValues()[0] = SUBTRACTION + ONE + FOUR + FIVE;
        calculator.getValues()[1] = EIGHT;

        String result = calculator.getProgrammerPanel().performOr();

        assertEquals(SUBTRACTION + ONE + FOUR + FIVE, result, "Expected -145 OR 8 to be -145");
    }

    @Test
    @DisplayName("Test AND with negative decimal and positive decimal")
    void testPerformAndWithNegativeDecimalValue()
    {
        calculator.setCalculatorBase(BASE_DECIMAL);
        calculator.getValues()[0] = SUBTRACTION + ONE + FOUR + FIVE;
        calculator.getValues()[1] = EIGHT;

        String result = calculator.getProgrammerPanel().performAnd();

        assertEquals(EIGHT, result, "Expected -145 AND 8 to be 8");
    }

    @Test
    @DisplayName("Test XOR with negative decimal and positive decimal")
    void testPerformXorWithNegativeDecimalValue()
    {
        calculator.setCalculatorBase(BASE_DECIMAL);
        calculator.getValues()[0] = SUBTRACTION + ONE + FOUR + FIVE;
        calculator.getValues()[1] = EIGHT;

        String result = calculator.getProgrammerPanel().performXor();

        assertEquals(SUBTRACTION + ONE + FIVE + THREE, result, "Expected -145 XOR 8 to be -153");
    }

    @Test
    @DisplayName("Test And Button continued operation")
    void testPerformAndContinuedOperation()
    {
        when(actionEvent.getActionCommand())
                .thenReturn(FIVE)
                .thenReturn(AND)
                .thenReturn(SIX)
                .thenReturn(AND);
        calculator.performNumberButtonAction(actionEvent);
        assertEquals(FIVE, calculator.getTextPaneValue(), "Expected textPane to be 5");

        calculator.getProgrammerPanel().performAndButtonAction(actionEvent);
        assertEquals("5 AND", calculator.getTextPaneValue(), "Expected textPane to be 5 AND");
        assertEquals(AND, calculator.getValueAt(2), "Expecting AND at values[2]");

        calculator.performNumberButtonAction(actionEvent);
        assertEquals(SIX, calculator.getTextPaneValue(), "Expected textPane to contain 6");
        assertEquals(AND, calculator.getValueAt(2), "Expecting AND at values[2]");

        calculator.getProgrammerPanel().performAndButtonAction(actionEvent);
        assertEquals("4 AND", calculator.getTextPaneValue(), "Expected textPane to be 4 AND");
        assertEquals(AND, calculator.getValueAt(2), "Expecting AND at values[2]");
    }

    // Why could 0 AND some other number not work?
    @Test
    void testClickedButtonAndWhenValuesAtZeroIsEmpty()
    {
        when(actionEvent.getActionCommand()).thenReturn(AND);
        calculator.getProgrammerPanel().performAndButtonAction(actionEvent);
        assertEquals(EMPTY, calculator.getValues()[0], "Expected values[0] to be empty");
        assertEquals(ENTER_A_NUMBER, calculator.getTextPaneValue(), "Expected textPane to say " + ENTER_A_NUMBER);
    }
    // END TODO

    /* Valid MODULUS */
    @ParameterizedTest()
    @MethodSource("getValidModulusCases")
    @DisplayName("Test Modulus Button")
    void testModulusButton(CalculatorBase base, String firstNumber, String secondNumber,
                           String nextOperator, String expectedResult)
    {
        calculator.setCalculatorBase(base);
        calculator.getValues()[0] = firstNumber;
        calculator.getValues()[1] = secondNumber;
        calculator.getValues()[2] = MODULUS;
        calculator.setValuesPosition(1);
        calculator.appendTextToPane(calculator.getValueAt());
        when(actionEvent.getActionCommand())
                .thenReturn(nextOperator); // can be any button push
        performNextOperatorAction(calculator, actionEvent, LOGGER, nextOperator);

        assertEquals(expectedResult, calculator.getTextPaneValue(), "Text Pane result not as expected");
        assertEquals(EMPTY, calculator.getValueAt(0), "values[0] result should be EMPTY");
        assertEquals(EMPTY, calculator.getValueAt(1), "values[1] result should be EMPTY");
        assertEquals(EMPTY, calculator.getValueAt(2), "values[2] result should be EMPTY");
    }

    private static Stream<Arguments> getValidModulusCases()
    {
        return Stream.of(
                Arguments.of(BASE_BINARY, FIVE, THREE, EQUALS, "0000 0010"),
                Arguments.of(BASE_DECIMAL, FIVE, THREE, EQUALS, TWO),
                Arguments.of(BASE_DECIMAL, FOUR, THREE, EQUALS, ONE),
                Arguments.of(BASE_DECIMAL, FOUR, ZERO, EQUALS, INFINITY),
                Arguments.of(BASE_DECIMAL, SUBTRACTION + FOUR, TWO, EQUALS, ZERO),
                Arguments.of(BASE_DECIMAL, ONE + ZERO, THREE, EQUALS, ONE),
                Arguments.of(BASE_DECIMAL, ONE + SEVEN, FIVE, EQUALS, TWO),
                Arguments.of(BASE_DECIMAL, THREE, SEVEN, EQUALS, THREE),
                Arguments.of(BASE_DECIMAL, FOUR, ONE + ZERO, EQUALS, FOUR),
                Arguments.of(BASE_DECIMAL, SEVEN, SEVEN, EQUALS, ZERO),
                Arguments.of(BASE_DECIMAL, TWO + FIVE, FOUR, EQUALS, ONE),
                Arguments.of(BASE_DECIMAL, ONE + ZERO + ZERO, THREE + ZERO, EQUALS, ONE + ZERO),
                Arguments.of(BASE_DECIMAL, TWO + FOUR, SIX, EQUALS, ZERO),
                Arguments.of(BASE_DECIMAL, EIGHT + ONE, NINE, EQUALS, ZERO),
                Arguments.of(BASE_DECIMAL, SUBTRACTION + ONE + ZERO, THREE, EQUALS, TWO),
                Arguments.of(BASE_DECIMAL, SUBTRACTION + FIVE, SEVEN, EQUALS, TWO),
                Arguments.of(BASE_DECIMAL, ONE + ZERO, SUBTRACTION + THREE, EQUALS, ONE),
                Arguments.of(BASE_DECIMAL, SUBTRACTION + TWO + ZERO, SUBTRACTION + SIX, EQUALS, FOUR),
                Arguments.of(BASE_DECIMAL, ONE + ZERO.repeat(5), SEVEN, EQUALS, FIVE),
                Arguments.of(BASE_DECIMAL, TWO + TWO, FIVE, EQUALS, TWO),
                Arguments.of(BASE_DECIMAL, TWO + ZERO, SIX, EQUALS, TWO),
                Arguments.of(BASE_DECIMAL, TWO, FOUR, EQUALS, TWO)
        );
    }

    /* Invalid MODULUS */

    /* Valid CLEAR_ENTRY */

    /* Invalid CLEAR_ENTRY */

    /* Valid CLEAR */

    /* Invalid CLEAR */

    /* Valid DELETE */

    /* Invalid DELETE */

    /* Valid ADD */

    /* Invalid ADD */

    /* Valid SUBTRACT */

    /* Invalid SUBTRACT */

    /* Valid MULTIPLY */

    /* Invalid MULTIPLY */

    /* Valid DIVIDE */

    /* Invalid DIVIDE */

    /* Valid NUMBERS */
    @Test
    @DisplayName("Test A + 4 = E In Hexadecimal, Then E Clicked Twice Shows E Then EE")
    void testAPlus4EqualsEInHexadecimalThenEClickedTwice() throws CalculatorError, UnsupportedLookAndFeelException, ParseException, IOException
    {
        // Setup: Programmer panel in hexadecimal base
        calculator = new Calculator(VIEW_PROGRAMMER, BASE_HEXADECIMAL, BYTE_BYTE);
        postConstructCalculator();
        assertEquals(BASE_HEXADECIMAL, calculator.getCalculatorBase(), "Expected base to be hexadecimal");

        // Enter A (hex 10 in decimal)
        when(actionEvent.getActionCommand()).thenReturn(A);
        calculator.performNumberButtonAction(actionEvent);
        assertEquals(A, calculator.getTextPaneValue(), "textPane should show A after entering A");
        assertEquals("10", calculator.getValueAt(), "values[vP] should be 10 (decimal for hex A)");

        // Press + (addition) — textPane shows the decimal value "10" followed by the operator
        when(actionEvent.getActionCommand()).thenReturn(ADDITION);
        calculator.performAddButtonAction(actionEvent);
        assertEquals("10 " + ADDITION, calculator.getTextPaneValue(), "textPane should show 10 + after pressing addition");

        // Enter 4
        when(actionEvent.getActionCommand()).thenReturn(FOUR);
        calculator.performNumberButtonAction(actionEvent);
        assertEquals(FOUR, calculator.getTextPaneValue(), "textPane should show 4 after entering 4");

        // Press = (equals) — A + 4 = 14 decimal = E hex
        when(actionEvent.getActionCommand()).thenReturn(EQUALS);
        calculator.performEqualsButtonAction(actionEvent);
        assertEquals(E, calculator.getTextPaneValue(), "textPane should show E (14 in hex) as result of A + 4");

        // After equals, values are reset — confirming this is a complete, separate operation
        assertTrue(calculator.getValues()[0].isEmpty(), "values[0] should be empty after equals resets state");
        assertTrue(calculator.getValues()[1].isEmpty(), "values[1] should be empty after equals resets state");
        assertTrue(calculator.getValues()[2].isEmpty(), "values[2] should be empty after equals resets state");

        // New independent operation: first press of E starts fresh after the previous result
        when(actionEvent.getActionCommand()).thenReturn(E);
        calculator.performNumberButtonAction(actionEvent);
        assertEquals(E, calculator.getTextPaneValue(), "textPane should show E after first E press");
        assertEquals("14", calculator.getValueAt(), "values[vP] should be 14 (decimal for hex E) after first E press");

        // Second press of E — textPane should accumulate to EE (238 in decimal)
        when(actionEvent.getActionCommand()).thenReturn(E);
        calculator.performNumberButtonAction(actionEvent);
        assertEquals(E + E, calculator.getTextPaneValue(), "textPane should show EE after second E press");
        assertEquals("238", calculator.getValueAt(), "values[vP] should be 238 (decimal for hex EE) after second E press");
    }

    /* Invalid NUMBERS ?? */

    /* Valid OPENING ( */
    @ParameterizedTest
    @DisplayName("Test Valid ( Button Action")
    @MethodSource("validLeftParenthesisButtonCases")
    void testValidLeftParenthesisButtonCases(ArgumentsForTests arguments)
    {
        postConstructCalculator();

        setupWhenThen(actionEvent, arguments);
        calculator.setCalculatorBase(BASE_DECIMAL);

        String previousHistory = calculator.getHistoryTextPaneValue();
        previousHistory = performTest(arguments, previousHistory, LOGGER);

        assertHistory(arguments, previousHistory);
    }

    private static Stream<ArgumentsForTests> validLeftParenthesisButtonCases() {
        return Stream.of(
                ArgumentsForTests.builder(LEFT_PARENTHESIS).testName("Test ( button shows () in textPane")
                        .firstUnaryOperator(LEFT_PARENTHESIS + ARGUMENT_SEPARATOR + EMPTY)
                        .firstUnaryResult(EMPTY).build(),
                ArgumentsForTests.builder(LEFT_PARENTHESIS).testName("Test 12,345 Then ( Keeps Delimiter")
                        .firstNumber("12,345")
                        .firstUnaryOperator(LEFT_PARENTHESIS)
                        .firstUnaryResult("12345" + ARGUMENT_SEPARATOR + "12,345" + SPACE + LEFT_PARENTHESIS + RIGHT_PARENTHESIS).build()
        );
    }

    /* Invalid CLOSING ) */

    /* Valid NEGATE */

    /* Invalid NEGATE */

    /* Valid DECIMAL */

    /* Invalid DECIMAL */

    /* Valid EQUALS */

    /* Invalid EQUALS (that's it) */

}