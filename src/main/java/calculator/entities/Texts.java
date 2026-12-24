package calculator.entities;

/**
 * Texts
 * <p>
 * This class defines all texts used within the Calculator application.
 * <p>
 * Unicode values from <a href="https://www.compart.com/en/unicode/html">Unicodes</a>
 *
 * @author Michael Ball
 * @version 4.0
 */
public class Texts
{
    // Calculator
    public static final String BLANK = " ";
    public static final String SEGOE_UI = "Segoe UI";
    public static final String VERDANA = "Verdana";
    public static final String ZERO = "0";
    public static final String ONE = "1";
    public static final String TWO = "2";
    public static final String THREE = "3";
    public static final String FOUR = "4";
    public static final String FIVE = "5";
    public static final String SIX = "6";
    public static final String SEVEN = "7";
    public static final String EIGHT = "8";
    public static final String NINE = "9";
    public static final String STAR = "*";
    public static final String CLEAR = "C";
    public static final String CLEAR_ENTRY = "CE";
    public static final String DELETE = "⌫";
    public static final String DECIMAL = ".";
    public static final String DECIMAL_TEXT = "Decimal";
    public static final String FRACTION = "⅟x";
    public static final String PERCENT = "%";
    public static final String SQUARE_ROOT = "√";
    public static final String MEMORY_CLEAR = "MC";
    public static final String MEMORY_RECALL = "MR";
    public static final String MEMORY_STORE = "MS";
    public static final String MEMORY_ADD = "M+";
    public static final String MEMORY_SUBTRACT = "M-";
    public static final String HISTORY_CLOSED = "H▼";
    public static final String HISTORY_OPEN = "H▲";
    public static final String HISTORY = "History";
    public static final String ADDITION = "+";
    public static final String SUBTRACTION = "-";
    public static final String MULTIPLICATION = "✕";
    public static final String DIVISION = "÷";
    public static final String EQUALS = "=";
    public static final String NEGATE = "±";
    public static final String EMPTY = "";
    public static final String SPACE = " ";
    public static final String SQUARED = "x²";
    public static final String CUBED = "x³";
    public static final String X_TO_THE_POWER_OF_Y = "xʸ";
    public static final String EXPONENT_TWO = "²";
    public static final String YES = "YES";
    public static final String NO = "NO";
    public static final String ARGUMENT_SEPARATOR = "|";
    public static final String ARGUMENT_REGEX = "\\|";
    // Menu Choices
    public static final String STYLE = "Style";
    public static final String VIEW = "View";
    public static final String EDIT = "Edit";
    public static final String HELP = "Help";
    public static final String MENU = "Menu";
    // Look Menu Options
    public static final String METAL = "Metal";
    public static final String SYSTEM = "System";
    public static final String WINDOWS = "Windows";
    public static final String MOTIF = "Motif";
    public static final String GTK = "Gtk";
    public static final String APPLE = "Apple";
    // Edit Menu Options
    public static final String COPY = "Copy";
    public static final String PASTE = "Paste";
    public static final String CLEAR_HISTORY = "Clear History";
    public static final String SHOW_MEMORIES = "Show Memories";
    public static final String CHANGE_K_DELIMITER = "Change K Delimiter";
    public static final String NO_MEMORIES_STORED = "No Memories Stored";
    public static final String MEMORIES = "Memories:";
    public static final String RESULT = "Result: ";
    public static final String SAVED_MEMORY = "Saved: %s to memory position %s";
    public static final String ADDED_TO_MEMORY = "Added: %s to memories[%s] = %s";
    public static final String SUBTRACTED_FROM_MEMORY = "Subtracted: %s from memories[%s] = %s";
    // Help Menu Options
    public static final String VIEW_HELP = "View Help";
    public static final String ABOUT_CALCULATOR = "About Calculator";
    // Error Messages
    public static final String CANNOT_DIVIDE_BY_ZERO = "Cannot divide by 0";
    public static final String NOT_A_NUMBER = "Not a Number";
    public static final String NUMBER_TOO_BIG = "Number too big";
    public static final String ENTER_A_NUMBER = "Enter a Number";
    public static final String ONLY_POSITIVES = "Only positive numbers";
    public static final String ERROR = "Error";
    public static final String INFINITY = "Infinity";
    public static final String CANNOT_PERFORM_OPERATION = "Cannot perform %s operation";
    public static final String PERFORMED_OPERATION = "Performed %s operation";
    // Test Error Messages
    public static final String TEXT_PANE_WRONG_VALUE = "Text Pane has the wrong value";
    //public static final String PRESSED = "Pressed";
    public static final String PRESSED_TEXT = "Pressed %s";
    public static final String COMMA = ",";
    public static final String COMMA_TEXT = "Comma";
    // Programmer
    public static final String MODULUS = "MOD";
    public static final String LEFT_PARENTHESIS = "(";
    public static final String RIGHT_PARENTHESIS = ")";
    public static final String LEFT_BRACKET = "[";
    public static final String RIGHT_BRACKET = "]";
    public static final String ROL = "ROL";
    public static final String ROR = "ROR";
    public static final String OR = "OR";
    public static final String XOR = "XOR";
    public static final String AND = "AND";
    public static final String LSH = "LSH";
    public static final String RSH = "RSH";
    public static final String NOT = "NOT";
    public static final String A = "A";
    public static final String B = "B";
    public static final String C = "C";
    public static final String D = "D";
    public static final String E = "E";
    public static final String F = "F";
    public static final String BYTE = "Byte";
    public static final String WORD = "Word";
    public static final String DWORD = "DWord";
    public static final String QWORD = "QWord";
    public static final String BASE = "Base";
    public static final String BIN = "Bin";
    public static final String DEC = "Dec";
    public static final String OCT = "Oct";
    public static final String HEX = "Hex";
    public static final String SHIFT = "↑";
    // Date
    public static final String SAME = "Same";
    public static final String YEAR = "Year";
    public static final String MONTH = "Month";
    public static final String WEEK = "Week";
    public static final String DAY = "Day";
    public static final String ADD_OR_SUB_RESULT = "Result";

    // Scientific
    public static final String LOWER_CASE_S = "s";
    public static final String PUSHED_CLEAR = "Pushed clear";
    public static final String NEWLINE = "\n";
    public static final String UNDERSCORE = "_";
    public static final String SIN = "sin";
    public static final String COS = "cos";
    public static final String TAN = "tan";
    public static final String SINH = "sinh";
    public static final String COSH = "cosh";
    public static final String TANH = "tanh";
    public static final String SQUARE_ROOT_SYMBOL = "√";
    public static final String TEN_TO_THE_POWER_OF_X = "10ˣ";
    public static final String LOG = "log";
    public static final String EXPONENT = "eˣ";
    public static final String RAD = "RAD";
    public static final String DEG = "DEG";
    public static final String GRAD = "GRAD";
    public static final String HYPERBOLIC = "HYP";
    public static final String EXPONENTIAL = "F-E";
    public static final String PI = "π";
    public static final String FACTORIAL = "!";
    // TODO: Update values according to ??
    public static final String MAX_VALUE = "9999999";
    public static final String MIN_VALUE = "-9999999";

    /**
     * Returns 'Saved: <memory> to memory position <position>'
     * @param memory the memory value that was saved
     * @param position the position in memory where the value was saved
     * @return a string indicating the saved memory value and its position
     */
    public static String savedMemory(String memory, int position) { return String.format(SAVED_MEMORY, memory, position); }

    /**
     * Returns 'Added: <oldValue> to memories[<position>] = <newValue>'
     * @param oldValue the old value that was added to memory
     * @param position the position in memory where the addition occurred
     * @param newValue the new value after the addition
     * @return a string indicating the addition to memory
     */
    public static String addedToMemory(String oldValue, int position, String newValue) { return String.format(ADDED_TO_MEMORY, oldValue, position, newValue); }

    /**
     * Returns 'Subtracted: <oldValue> from memories[<position>] = <newValue>'
     * @param oldValue the old value that was subtracted from memory
     * @param position the position in memory where the subtraction occurred
     * @param newValue the new value after the subtraction
     * @return a string indicating the subtraction from memory
     */
    public static String subtractedFromMemory(String oldValue, int position, String newValue) { return String.format(SUBTRACTED_FROM_MEMORY, oldValue, position, newValue); }

    /**
     * Returns 'Cannot perform <operation> operation
     * @param operation the operation that cannot be performed
     * @return a string indicating which operation cannot be performed
     */
    public static String cannotPerformOperation(String operation) { return String.format(CANNOT_PERFORM_OPERATION, operation); }

    /**
     * Returns 'Performed <operation> operation'
     * @param operation the operation that was performed
     * @return a string indicating which operation was performed
     */
    public static String performedOperation(String operation) { return String.format(PERFORMED_OPERATION, operation); }

    /**
     * Returns 'Pressed <buttonChoice>'
     * @param buttonChoice the button that was pressed
     * @return a string indicating which button was pressed
     */
    public static String pressedButton(String buttonChoice) { return String.format(PRESSED_TEXT, buttonChoice); }

}
