package calculator.panels;

import calculator.entities.Calculator;
import calculator.entities.CalculatorBase;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.Serial;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

import static calculator.entities.Calculator.mainFont;
import static calculator.entities.CalculatorConverterType.ANGLE;
import static calculator.entities.CalculatorView.VIEW_SCIENTIFIC;
import static calculator.entities.CalculatorBase.BASE_DECIMAL;
import static calculator.entities.Texts.*;
import static calculator.utilities.CalculatorUtility.addThousandsDelimiter;
import static calculator.utilities.LoggingUtility.*;

/**
 * ScientificPanel
 * <p>
 * This class contains components and actions
 * for the ScientificPanel of the Calculator.
 *
 * @author Michael Ball
 * @version 4.0
 */
public class ScientificPanel extends JPanel
{
    @Serial
    private static final long serialVersionUID = 4L;
    private static final Logger LOGGER = LogManager.getLogger(ScientificPanel.class.getSimpleName());
    // Scientific specific buttons
    private final JButton buttonAngle = new JButton(RAD);
    private final JButton buttonHyperbolic = new JButton(HYPERBOLIC);
    private final JButton buttonExponential = new JButton(EXPONENTIAL);
    private final JButton buttonSquared = new JButton(SQUARED);
    private final JButton buttonVariableSquared = new JButton(X_TO_THE_POWER_OF_Y);
    private final JButton buttonSin = new JButton(SIN);
    private final JButton buttonCos = new JButton(COS);
    private final JButton buttonTan = new JButton(TAN);
    private final JButton buttonSquareRoot = new JButton(SQUARE_ROOT_SYMBOL);
    private final JButton buttonTenToThePowerOfX = new JButton(TEN_TO_THE_POWER_OF_X);
    private final JButton buttonLog = new JButton(LOG);
    private final JButton buttonExponent = new JButton(EXPONENT);
    private final JButton buttonModulus = new JButton(MODULUS);
    private final JButton buttonPi = new JButton(PI);
    private final JButton buttonFactorial = new JButton(FACTORIAL);

    private Calculator calculator;
    private GridBagConstraints constraints;
    private JPanel scientificPanel,
                   scientificSettingsPanel;
    private boolean isInitialized = false;
    private boolean showAsExponential = false;
    private CalculatorBase calculatorBase = BASE_DECIMAL;
    private CalculatorBase previousBase = null;

    /* CONSTRUCTORS */
    /**
     * A zero argument constructor for creating a ScientificPanel
     */
    public ScientificPanel()
    {
        setName(VIEW_SCIENTIFIC.getView());
        setConstraints(new GridBagConstraints());
        LOGGER.info("Empty Scientific panel created");
    }

    /**
     * The main constructor for creating a ScientificPanel
     *
     * @param calculator the calculator to associate with the panel
     */
    public ScientificPanel(Calculator calculator)
    {
        setupScientificPanel(calculator);
        LOGGER.info("Scientific panel created with calculator");
    }

    /* START OF METHODS */
    /**
     * Sets up the Scientific Panel
     */
    public void setupScientificPanel(Calculator calculator)
    {
        if (!isInitialized) {
            setCalculator(calculator);
            setScientificPanel(new JPanel(new GridBagLayout()));
            setScientificSettingsPanel(new JPanel(new GridBagLayout()));
            scientificPanel.setName("ScientificPanel");
            scientificSettingsPanel.setName("ScientificSettingsPanel");
            setLayout(new GridBagLayout());
            setConstraints(new GridBagConstraints());
            setSize(new Dimension(227, 383)); // sets main size
            setMinimumSize(new Dimension(227, 383)); // sets minimum size
            scientificPanel.setSize(new Dimension(227, 383)); // sets main size
            scientificPanel.setMinimumSize(new Dimension(227, 383)); // sets minimum size
        }
        setupScientificPanelComponents();
        addComponentsToPanel();
        setName(VIEW_SCIENTIFIC.getView());
        isInitialized = true;
        LOGGER.info("Finished setting up {} panel", VIEW_SCIENTIFIC.getView());
    }

    /* BUTTON ACTIONS */
    /**
     * Sets up the scientific panel components
     */
    private void setupScientificPanelComponents()
    {
        calculator.clearButtonActions();
        calculator.setupTextPane();
        calculator.setupScientificPanelButtons();
        this.setupScientificPanelButtons();
        setupHelpString();
        LOGGER.debug("Finished configuring the buttons");
    }

    /**
     * The main method to set up the Help menu item.
     * Sets the help text for the the BasicPanel
     */
    private void setupHelpString()
    {
        LOGGER.debug("Setting up the help string for scientific panel");
        calculator.setHelpString("""
                How to use the %s Calculator
                """
                .formatted(VIEW_SCIENTIFIC.getView()));
        calculator.updateShowHelp();
    }

    /**
     * Specifies where each button is placed on the ScientificPanel.
     */
    private void addComponentsToPanel()
    {
        calculator.addComponent(this, constraints, scientificPanel, calculator.getTextPane(), 0, 0, new Insets(1, 1, 1, 1), 5, 1, 0, 0, GridBagConstraints.HORIZONTAL, 0);

        calculator.addComponent(this, constraints, scientificSettingsPanel, buttonAngle,0, new Insets(1, 1, 0, 0));
        calculator.addComponent(this, constraints, scientificSettingsPanel, buttonHyperbolic, 1, new Insets(1, 0, 0, 0));
        calculator.addComponent(this, constraints, scientificSettingsPanel, buttonExponential, 2, new Insets(1, 0, 0, 1));
        calculator.addComponent(this, constraints, scientificPanel, scientificSettingsPanel, 1, 0, new Insets(0, 0, 0, 0), 5, 1, 0, 0, GridBagConstraints.HORIZONTAL, 0);

        calculator.addComponent(this, constraints, calculator.getMemoryPanel(), calculator.getButtonMemoryStore(), 0, new Insets(0, 1, 0, 0));
        calculator.addComponent(this, constraints, calculator.getMemoryPanel(), calculator.getButtonMemoryRecall(), 1, new Insets(0, 0, 0, 0));
        calculator.addComponent(this, constraints, calculator.getMemoryPanel(), calculator.getButtonMemoryClear(), 2, new Insets(0, 0, 0, 0));
        calculator.addComponent(this, constraints, calculator.getMemoryPanel(), calculator.getButtonMemoryAddition(), 3, new Insets(0, 0, 0, 0));
        calculator.addComponent(this, constraints, calculator.getMemoryPanel(), calculator.getButtonMemorySubtraction(), 4, new Insets(0, 0, 0, 0));
        calculator.addComponent(this, constraints, calculator.getMemoryPanel(), calculator.getButtonHistory(), 5, new Insets(0, 0, 0, 1)); // right:1

        calculator.addComponent(this, constraints, scientificPanel, calculator.getMemoryPanel(), 2, 0, new Insets(0, 0, 0, 0), 1, 1, 0, 0, GridBagConstraints.HORIZONTAL, 0);

        calculator.getButtonsPanel().removeAll();
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), buttonSquared, 0, 0);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), buttonVariableSquared, 0, 1);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), buttonSin, 0, 2);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), buttonCos, 0, 3);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), buttonTan, 0, 4);

        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), buttonSquareRoot, 1, 0);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), buttonTenToThePowerOfX, 1, 1);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), buttonLog, 1, 2);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), buttonExponent, 1, 3);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), buttonModulus, 1, 4);

        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonShift(), 2, 0);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonClearEntry(), 2, 1);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonClear(), 2, 2);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonDelete(), 2, 3);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonDivide(), 2, 4);

        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), buttonPi, 3, 0);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButton7(), 3, 1);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButton8(), 3, 2);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButton9(), 3, 3);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonMultiply(), 3, 4);

        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), buttonFactorial, 4, 0);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButton4(), 4, 1);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButton5(), 4, 2);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButton6(), 4, 3);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonSubtract(), 4, 4);

        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonNegate(), 5, 0);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButton1(), 5, 1);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButton2(), 5, 2);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButton3(), 5, 3);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonAdd(), 5, 4);

        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonLeftParenthesis(), 6, 0);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonRightParenthesis(), 6, 1);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButton0(), 6, 2);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonDecimal(), 6, 3);
        calculator.addComponent(this, constraints, calculator.getButtonsPanel(), calculator.getButtonEquals(), 6, 4);

        calculator.addComponent(this, constraints, scientificPanel, calculator.getButtonsPanel(), 3, 0);

        calculator.addComponent(this, constraints, scientificPanel);
        LOGGER.info("Buttons added to the frame");
    }

    /**
     * The main method to set up the Scientific
     * button panels not in the memory panel
     */
    public void setupScientificPanelButtons()
    {
        LOGGER.debug("Configuring Scientific Panel buttons...");
        Stream.of(getAllScientificOperatorButtons(),
                  calculator.getNumberButtons(),
                  calculator.getCommonButtons())
                .flatMap(Collection::stream)
                .toList().forEach(button -> {
                    button.setFont(mainFont);
                    button.setPreferredSize(new Dimension(35, 35));
                    button.setBorder(new LineBorder(Color.BLACK));
                    button.setEnabled(true);
                });
        buttonAngle.setName(ANGLE.getName());
        buttonAngle.addActionListener(this::performAngleButtonAction);
        LOGGER.debug("Angle button configured");

        buttonHyperbolic.setName(HYPERBOLIC);
        buttonHyperbolic.addActionListener(this::performHyperbolicButtonAction);
        LOGGER.debug("Hyperbolic button configured");

        buttonExponential.setName(EXPONENTIAL);
        buttonExponential.addActionListener(this::performExponentialButtonAction);
        LOGGER.debug("Exponential button configured");

        buttonSquared.setName(SQUARED);
        buttonSquared.addActionListener(calculator::performSquaredButtonAction);
        LOGGER.debug("Squared button configured");

        buttonVariableSquared.setName(X_TO_THE_POWER_OF_Y);
        buttonVariableSquared.addActionListener(this::performVariableSquaredButtonAction);
        LOGGER.debug("Variable Squared button configured");

        buttonSin.setName(SIN);
        buttonSin.addActionListener(this::performSinButtonAction);
        LOGGER.debug("Sin button configured");

        buttonCos.setName(COS);
        buttonCos.addActionListener(this::performCosButtonAction);
        LOGGER.debug("Cos button configured");

        buttonTan.setName(TAN);
        buttonTan.addActionListener(this::performTanButtonAction);
        LOGGER.debug("Tan button configured");

        buttonSquareRoot.setName(SQUARE_ROOT_SYMBOL);
        buttonSquareRoot.addActionListener(this::performSquareRootButtonAction);
        LOGGER.debug("Square Root button configured");

        buttonTenToThePowerOfX.setName(TEN_TO_THE_POWER_OF_X);
        buttonTenToThePowerOfX.addActionListener(this::performTenToThePowerOfXButtonAction);
        LOGGER.debug("Ten to the Power of X button configured");

        buttonLog.setName(LOG);
        buttonLog.addActionListener(this::performLogButtonAction);
        LOGGER.debug("Log button configured");

        buttonExponent.setName(EXPONENT);
        buttonExponent.addActionListener(this::performExponentButtonAction);
        LOGGER.debug("Exponential button configured");

        buttonModulus.setName(MODULUS);
        buttonModulus.addActionListener(this::performModulusButtonAction);
        LOGGER.debug("Modulus button configured");

        buttonPi.setName(PI);
        buttonPi.addActionListener(this::performPiButtonAction);
        LOGGER.debug("Pi button configured");

        buttonFactorial.setName(FACTORIAL);
        buttonFactorial.addActionListener(this::performFactorialButtonAction);
        LOGGER.debug("Factorial button configured");

        calculator.getButtonShift().setName(SHIFT);
        calculator.getButtonShift().addActionListener(this::performShiftButtonAction);
        LOGGER.debug("Shift button configured");

        calculator.getButtonLeftParenthesis().setName(LEFT_PARENTHESIS);
        calculator.getButtonLeftParenthesis().addActionListener(this::performLeftParenthesisButtonAction);
        LOGGER.debug("Left Parenthesis button configured");

        calculator.getButtonRightParenthesis().setName(RIGHT_PARENTHESIS);
        calculator.getButtonRightParenthesis().addActionListener(this::performRightParenthesisButtonAction);
        LOGGER.debug("Right Parenthesis button configured");
    }

    /**
     * Returns the scientific specific calculator buttons. This
     * includes buttonAngle, buttonHyperbolic, buttonExponential,
     * buttonSquared, buttonVariableSquared, buttonSin, buttonCos, buttonTan,
     * buttonSquareRoot, buttonTenToThePowerOfX, buttonLog, buttonExponential,
     * buttonModulus, buttonPi, buttonFactorial, calculator.getButtonShift(),
     * calculator.getButtonLeftParenthesis(), and calculator.getButtonRightParenthesis().
     *
     * @return Collection of buttons
     */
    public List<JButton> getAllScientificOperatorButtons()
    {
        return Arrays.asList(buttonAngle, buttonHyperbolic, buttonExponential,
                buttonSquared, buttonVariableSquared, buttonSin,
                buttonCos, buttonTan, buttonSquareRoot,
                buttonTenToThePowerOfX, buttonLog, buttonExponent,
                buttonModulus, calculator.getButtonShift(), buttonPi, buttonFactorial,
                calculator.getButtonLeftParenthesis(), calculator.getButtonRightParenthesis());
    }

    public void performAngleButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
        switch (buttonChoice) {
            case RAD -> buttonAngle.setText(DEG);
            case DEG -> buttonAngle.setText(GRAD);
            case GRAD -> buttonAngle.setText(RAD);
        }
        confirm(calculator, LOGGER, "Angle button set to " + buttonAngle.getText());
    }

    public void performHyperbolicButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
        if (buttonSin.getName().equals(SIN)) {
            buttonSin.setName(SINH);
            buttonSin.setText(SINH);
            buttonCos.setName(COSH);
            buttonCos.setText(COSH);
            buttonTan.setName(TANH);
            buttonTan.setText(TANH);
            confirm(calculator, LOGGER, "Hyperbolic clicked, showing hyperbolic functions");
        } else {
            buttonSin.setName(SIN);
            buttonSin.setText(SIN);
            buttonCos.setName(COS);
            buttonCos.setText(COS);
            buttonTan.setName(TAN);
            buttonTan.setText(TAN);
            confirm(calculator, LOGGER, "Hyperbolic clicked, showing standard functions");
        }
    }

    public void performExponentialButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
        showAsExponential = !showAsExponential;
        // TODO: Update textPane value to show as exponential or not
        confirm(calculator, LOGGER, "Show as exponential set to " + showAsExponential);
    }

    public void performVariableSquaredButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
        String textPaneValue = calculator.getTextPaneValue();
        if (calculator.textPaneContainsBadText()) {
            confirm(calculator, LOGGER, cannotPerformOperation(buttonChoice));
        }
        else if (textPaneValue.isEmpty()) {
            calculator.appendTextToPane(ENTER_A_NUMBER);
            confirm(calculator, LOGGER, cannotPerformOperation(ADDITION));
        } else {
            calculator.setSuperScriptActive(!calculator.isSuperScriptActive());

            if (calculator.isSuperScriptActive() && !calculator.getValueAt().contains("^")) {
                String base = calculator.getAppropriateValue();
                if (calculator.getValuesPosition() == 0) {
                    calculator.setActiveOperator(X_TO_THE_POWER_OF_Y);
                }
                calculator.setValueAt(base + "^");
                calculator.writeHistory(buttonChoice, false);
            }
        }
    }

    public String performXToThePowerOfY()
    {
        String textPaneValue = calculator.getTextPaneValue();
        if (calculator.textPaneContainsBadText()) {
            confirm(calculator, LOGGER, cannotPerformOperation(X_TO_THE_POWER_OF_Y));
            return EMPTY;
        }
        else if (textPaneValue.isEmpty()) {
            calculator.appendTextToPane(ENTER_A_NUMBER);
            confirm(calculator, LOGGER, cannotPerformOperation(X_TO_THE_POWER_OF_Y));
            return EMPTY;
        } else {
            String[] values = calculator.getValueAt().split("\\^");
            if (values.length == 2) {
                try {
                    double base = Double.parseDouble(values[0]);
                    double exponent = Double.parseDouble(values[1]);
                    String result = String.valueOf(Math.pow(base, exponent));
                    calculator.setSuperScriptActive(false);
                    if (result.endsWith(DECIMAL + ZERO)) {
                        result = new BigDecimal(result).stripTrailingZeros().toPlainString();
                    }
                    return result;
                } catch (NumberFormatException e) {
                    confirm(calculator, LOGGER, "Invalid number format for X^Y operation");
                    return EMPTY;
                }
            } else {
                confirm(calculator, LOGGER, "Incomplete X^Y operation");
                return EMPTY;
            }
        }
    }

    public void appendSuperScriptNumber(String input)
    {
        calculator.setValueAt(calculator.getValueAt() + input);
        displayPower();
    }

    public void displayPower()
    {
        String value = calculator.getValueAt();
        int separator = value.indexOf('^');
        String base = value.substring(0, separator);
        String exponent = value.substring(separator + 1);
        calculator.appendTextToPane(addThousandsDelimiter(base, calculator.getThousandsDelimiter()));
        StyledDocument document = calculator.getTextPane().getStyledDocument();
        SimpleAttributeSet attributes = new SimpleAttributeSet();
        StyleConstants.setSuperscript(attributes, true);
        try {
            document.insertString(document.getLength(), exponent, attributes);
            // Keep the base on its original baseline when superscript increases line height.
            SimpleAttributeSet spacer = new SimpleAttributeSet();
            StyleConstants.setFontSize(spacer, mainFont.getSize() * 2 / 3);
            document.setCharacterAttributes(0, 1, spacer, false);
        } catch (BadLocationException e) {
            throw new IllegalStateException(e);
        }
    }

    public void performSinButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
    }

    public void performCosButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
    }

    public void performTanButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
    }

    public void performSquareRootButtonAction(ActionEvent actionEvent)
    {
        calculator.performSquareRootButtonAction(actionEvent);
    }

    public void performTenToThePowerOfXButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
    }

    public void performLogButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
    }

    public void performExponentButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
    }

    public void performModulusButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
    }

    public void performPiButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
    }

    public void performFactorialButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
    }

    public void performShiftButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
    }

    public void performLeftParenthesisButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
        calculator.getProgrammerPanel().setCalculator(calculator);
        String updatedExpression = calculator.getProgrammerPanel().performLeftParenthesis();
        calculator.appendTextToPane(updatedExpression);
        calculator.writeHistory(buttonChoice, false);
        calculator.setPemdasIsActive(true);
        confirm(calculator, LOGGER, pressedButton(buttonChoice));
    }

    public void performRightParenthesisButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
        String textPaneValue = calculator.getTextPaneValue();
        if (!textPaneValue.contains(LEFT_PARENTHESIS)) {
            confirm(calculator, LOGGER, cannotPerformOperation(buttonChoice) + ". No " + LEFT_PARENTHESIS + " exists yet");
            return;
        }
        calculator.getProgrammerPanel().setCalculator(calculator);
        calculator.getProgrammerPanel().performRightParenthesis(textPaneValue, buttonChoice);
        confirm(calculator, LOGGER, pressedButton(buttonChoice));
    }

    /* GETTERS */

    /**
     * Returns the calculator associated with the ScientificPanel.
     * @return the calculator associated with the ScientificPanel
     */
    public Calculator getCalculator() { return calculator; }

    /**
     * Returns the GridBagConstraints for the ScientificPanel.
     * @return the GridBagConstraints for the ScientificPanel
     */
    public GridBagConstraints getConstraints() { return constraints; }

    /**
     * Returns the JPanel for the ScientificPanel.
     * @return the JPanel for the ScientificPanel
     */
    public JPanel getScientificPanel() { return scientificPanel; }

    /**
     * Returns the current {@link CalculatorBase} for the ScientificPanel.
     *
     * @return the current calculator base
     */
    public CalculatorBase getCalculatorBase() { return calculatorBase; }

    /**
     * Returns the previous {@link CalculatorBase} for the ScientificPanel.
     *
     * @return the previous calculator base
     */
    public CalculatorBase getPreviousBase() { return previousBase; }

    /**
     * Returns whether the ScientificPanel has been initialized.
     * @return true if the ScientificPanel has been initialized, false otherwise
     */
    public boolean isInitialized() { return isInitialized; }

    /**
     * Returns whether the ScientificPanel is set to show numbers as exponential.
     * @return true if the ScientificPanel is set to show numbers as exponential, false otherwise
     */
    public boolean isShowAsExponential() { return showAsExponential; }

    /**
     * Returns the button for the angle operation.
     * @return the button for the angle operation
     */
    public JButton getButtonAngle() { return buttonAngle; }

    /**
     * Returns the button for the hyperbolic operation.
     * @return the button for the hyperbolic operation
     */
    public JButton getButtonHyperbolic() { return buttonHyperbolic; }

    /**
     * Returns the button for the exponential operation.
     * @return the button for the exponential operation
     */
    public JButton getButtonExponential() { return buttonExponential; }

    /**
     * Returns the button for the squared operation.
     * @return the button for the squared operation
     */
    public JButton getButtonSquared() { return buttonSquared; }

    /**
     * Returns the button for the variable squared operation.
     * @return the button for the variable squared operation
     */
    public JButton getButtonVariableSquared() { return buttonVariableSquared; }

    /**
     * Returns the button for the cosine operation.
     * @return the button for the cosine operation
     */
    public JButton getButtonCos() { return buttonCos; }

    /**
     * Returns the button for the sine operation.
     * @return the button for the sine operation
     */
    public JButton getButtonSin() { return buttonSin; }

    /**
     * Returns the button for the tangent operation.
     * @return the button for the tangent operation
     */
    public JButton getButtonTan() { return buttonTan; }

    /**
     * Returns the button for the square root operation.
     * @return the button for the square root operation
     */
    public JButton getButtonSquareRoot() { return buttonSquareRoot; }

    /**
     * Returns the button for the ten to the power of x operation.
     * @return the button for the ten to the power of x operation
     */
    public JButton getButtonTenToThePowerOfX() { return buttonTenToThePowerOfX; }

    /**
     * Returns the button for the logarithm operation.
     * @return the button for the logarithm operation
     */
    public JButton getButtonLog() { return buttonLog; }

    /**
     * Returns the button for the exponent operation.
     * @return the button for the exponent operation
     */
    public JButton getButtonExponent() { return buttonExponent; }

    /**
     * Returns the button for the modulus operation.
     * @return the button for the modulus operation
     */
    public JButton getButtonModulus() { return buttonModulus; }

    /**
     * Returns the button for the Pi operation.
     * @return the button for the Pi operation
     */
    public JButton getButtonPi() { return buttonPi; }

    /**
     * Returns the button for the factorial operation.
     * @return the button for the factorial operation
     */
    public JButton getButtonFactorial() { return buttonFactorial; }

    /* SETTERS */

    /**
     * Sets the calculator for the ScientificPanel.
     * @param calculator the calculator to set
     */
    public void setCalculator(Calculator calculator)
    {
        this.calculator = calculator;
        LOGGER.debug("Calculator set");
    }

    /**
     * Sets the GridBagConstraints for the ScientificPanel.
     * @param constraints the constraints to set
     */
    public void setConstraints(GridBagConstraints constraints)
    {
        this.constraints = constraints;
        LOGGER.debug("Constraints set");
    }

    /**
     * Sets the scientific panel for the ScientificPanel.
     * @param scientificPanel the scientific panel to set
     */
    private void setScientificPanel(JPanel scientificPanel)
    {
        this.scientificPanel = scientificPanel;
        LOGGER.debug("Scientific Panel set");
    }

    /**
     * Sets the scientific settings panel for the ScientificPanel.
     * @param scientificSettingsPanel the scientific settings panel to set
     */
    private void setScientificSettingsPanel(JPanel scientificSettingsPanel)
    {
        this.scientificSettingsPanel = scientificSettingsPanel;
        LOGGER.debug("Scientific Settings Panel set");
    }

    /**
     * Sets the current {@link CalculatorBase} for the ScientificPanel.
     * @param calculatorBase the base to set
     */
    public void setCalculatorBase(CalculatorBase calculatorBase)
    {
        this.calculatorBase = calculatorBase;
        LOGGER.debug("CalculatorBase set to {}", calculatorBase);
    }

    /**
     * Sets the previous {@link CalculatorBase} for the ScientificPanel.
     * @param previousBase the previous base to set
     */
    public void setPreviousBase(CalculatorBase previousBase)
    {
        this.previousBase = previousBase;
        LOGGER.debug("PreviousBase set to {}", previousBase);
    }

}
