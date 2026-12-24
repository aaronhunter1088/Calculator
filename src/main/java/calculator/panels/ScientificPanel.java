package calculator.panels;

import calculator.entities.Calculator;
import calculator.entities.CalculatorBase;
import calculator.entities.Texts;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.Serial;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

import static calculator.entities.Calculator.mainFont;
import static calculator.entities.CalculatorView.VIEW_SCIENTIFIC;
import static calculator.entities.CalculatorBase.BASE_DECIMAL;
import static calculator.entities.Texts.*;
import static calculator.utilities.LoggingUtility.logActionButton;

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
    private JButton
            buttonSquared = new JButton(SQUARED),
            buttonVariableSquared = new JButton(X_TO_THE_POWER_OF_Y),
            buttonSin = new JButton(SIN),
            buttonCos = new JButton(COS),
            buttonTan = new JButton(TAN),
            buttonSquareRoot = new JButton(SQUARE_ROOT_SYMBOL),
            buttonTenToThePowerOfX = new JButton(TEN_TO_THE_POWER_OF_X),
            buttonLog = new JButton(LOG),
            buttonExponential = new JButton(EXPONENTIAL),
            buttonModulus = new JButton(MODULUS),
            buttonPi = new JButton(PI),
            buttonFactorial = new JButton(FACTORIAL);

    private Calculator calculator;
    private GridBagConstraints constraints;
    private JPanel scientificPanel;
    private boolean isInitialized;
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
            scientificPanel.setName("ScientificPanel");
            setLayout(new GridBagLayout());
            setConstraints(new GridBagConstraints());
            setSize(new Dimension(200, 336)); // sets main size
            setMinimumSize(new Dimension(200, 336)); // sets minimum size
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

        calculator.addComponent(this, constraints, calculator.getMemoryPanel(), calculator.getButtonMemoryStore(), 0, new Insets(0, 1, 0, 0));
        calculator.addComponent(this, constraints, calculator.getMemoryPanel(), calculator.getButtonMemoryRecall(), 1, new Insets(0, 0, 0, 0));
        calculator.addComponent(this, constraints, calculator.getMemoryPanel(), calculator.getButtonMemoryClear(), 2, new Insets(0, 0, 0, 0));
        calculator.addComponent(this, constraints, calculator.getMemoryPanel(), calculator.getButtonMemoryAddition(), 3, new Insets(0, 0, 0, 0));
        calculator.addComponent(this, constraints, calculator.getMemoryPanel(), calculator.getButtonMemorySubtraction(), 4, new Insets(0, 0, 0, 0)); // right:1
        calculator.addComponent(this, constraints, calculator.getMemoryPanel(), calculator.getButtonHistory(), 5, new Insets(0, 0, 0, 1));

        calculator.addComponent(this, constraints, scientificPanel, calculator.getMemoryPanel(), 1, 0, new Insets(0, 0, 0, 0), 1, 1, 1.0, 1.0, 0, 0);

        calculator.getButtonsPanel().removeAll();

        calculator.addComponent(this, constraints, scientificPanel, calculator.getButtonsPanel(), 2, 0);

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
        Stream.of(getAllScientificOperatorButtons())
                .flatMap(Collection::stream)
                .toList().forEach(button -> {
                    button.setFont(mainFont);
                    button.setPreferredSize(new Dimension(35, 35));
                    button.setBorder(new LineBorder(Color.BLACK));
                    button.setEnabled(true);
                });
        buttonSquared.setName(SQUARED);
        buttonSquared.addActionListener(this::performSquaredButtonAction);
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

        buttonExponential.setName(EXPONENTIAL);
        buttonExponential.addActionListener(this::performExponentialButtonAction);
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
     * includes buttonSquared, buttonVariableSquared, buttonSin, buttonCos, buttonTan,
     * buttonSquareRoot, buttonTenToThePowerOfX, buttonLog, buttonExponential,
     * buttonModulus, buttonPi, buttonFactorial, calculator.getButtonShift(),
     * calculator.getButtonLeftParenthesis(), and calculator.getButtonRightParenthesis().
     *
     * @return Collection of buttons
     */
    public List<JButton> getAllScientificOperatorButtons()
    {
        return Arrays.asList(buttonSquared, buttonVariableSquared, buttonSin,
                buttonCos, buttonTan, buttonSquareRoot,
                buttonTenToThePowerOfX, buttonLog, buttonExponential,
                buttonModulus, calculator.getButtonShift(), buttonPi, buttonFactorial,
                calculator.getButtonLeftParenthesis(), calculator.getButtonRightParenthesis());
    }

    public void performSquaredButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
    }

    public void performVariableSquaredButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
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
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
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

    public void performExponentialButtonAction(ActionEvent actionEvent)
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
    }

    public void performRightParenthesisButtonAction(ActionEvent actionEvent)
    {
        String buttonChoice = actionEvent.getActionCommand();
        logActionButton(buttonChoice, LOGGER);
    }

    /* GETTERS */
    public Calculator getCalculator()
    {
        return calculator;
    }

    public GridBagConstraints getConstraints()
    {
        return constraints;
    }

    public JPanel getScientificPanel()
    {
        return scientificPanel;
    }

    /**
     * Returns the current {@link CalculatorBase} for the ScientificPanel.
     *
     * @return the current calculator base
     */
    public CalculatorBase getCalculatorBase()
    {
        return calculatorBase;
    }

    /**
     * Returns the previous {@link CalculatorBase} for the ScientificPanel.
     *
     * @return the previous calculator base
     */
    public CalculatorBase getPreviousBase()
    {
        return previousBase;
    }

    public boolean isInitialized()
    {
        return isInitialized;
    }

    /* SETTERS */
    public void setCalculator(Calculator calculator)
    {
        this.calculator = calculator;
        LOGGER.debug("Calculator set");
    }

    public void setConstraints(GridBagConstraints constraints)
    {
        this.constraints = constraints;
        LOGGER.debug("Constraints set");
    }

    private void setScientificPanel(JPanel scientificPanel)
    {
        this.scientificPanel = scientificPanel;
        LOGGER.debug("Scientific Panel set");
    }

    /**
     * Sets the current {@link CalculatorBase} for the ScientificPanel.
     *
     * @param calculatorBase the base to set
     */
    public void setCalculatorBase(CalculatorBase calculatorBase)
    {
        this.calculatorBase = calculatorBase;
        LOGGER.debug("CalculatorBase set to {}", calculatorBase);
    }

    /**
     * Sets the previous {@link CalculatorBase} for the ScientificPanel.
     *
     * @param previousBase the previous base to set
     */
    public void setPreviousBase(CalculatorBase previousBase)
    {
        this.previousBase = previousBase;
        LOGGER.debug("PreviousBase set to {}", previousBase);
    }

}
