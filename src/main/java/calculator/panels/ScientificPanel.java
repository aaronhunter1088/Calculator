package calculator.panels;

import calculator.entities.Calculator;
import calculator.entities.CalculatorBase;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.swing.*;
import java.awt.*;
import java.io.Serial;

import static calculator.entities.CalculatorView.VIEW_SCIENTIFIC;
import static calculator.entities.CalculatorBase.BASE_DECIMAL;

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

    private Calculator calculator;
    private GridBagConstraints constraints;
    private JPanel scientificPanel;
    private boolean isInitialized;
    private CalculatorBase calculatorBase = BASE_DECIMAL;
    private CalculatorBase previousBase = null;

    /* CONSTRUCTORS */
    /**
     * A zero argument constructor for creating a OLDProgrammerPanel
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
        this.calculator = calculator;
        setName(VIEW_SCIENTIFIC.getView());
        setupScientificPanel();
        LOGGER.info("Scientific panel created with calculator");
    }

    /* START OF METHODS */
    /**
     * Sets up the Scientific Panel
     */
    public void setupScientificPanel()
    {
        LOGGER.warn("IMPLEMENT SCIENTIFIC PANEL");
        LOGGER.debug("Set isInitialized to true once implemented");
    }

    /* BUTTON ACTIONS */
    /* TODO: Add actions here */

    /* GETTERS */
    public Calculator getCalculator()
    {
        return calculator;
    }

    /* SETTERS */
    public void setCalculator(Calculator calculator)
    {
        this.calculator = calculator;
        LOGGER.debug("Calculator set");
    }

    public GridBagConstraints getConstraints()
    {
        return constraints;
    }

    public void setConstraints(GridBagConstraints constraints)
    {
        this.constraints = constraints;
        LOGGER.debug("Constraints set");
    }

    public JPanel getScientificPanel()
    {
        return scientificPanel;
    }

    public boolean isInitialized()
    {
        return isInitialized;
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
     * Returns the previous {@link CalculatorBase} for the ScientificPanel.
     *
     * @return the previous calculator base
     */
    public CalculatorBase getPreviousBase()
    {
        return previousBase;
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
