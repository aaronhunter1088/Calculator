package calculator.utilities;

import calculator.entities.Calculator;
import calculator.entities.*;
import org.apache.logging.log4j.Logger;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import static calculator.entities.CalculatorView.VIEW_PROGRAMMER;
import static calculator.entities.DateOperation.DIFFERENCE_BETWEEN_DATES;
import static calculator.entities.Texts.*;

/**
 * LoggingUtility
 * <p>
 * This class contains static methods used
 * for logging throughout the Calculator application
 *
 * @author Michael Ball
 * @version 4.0
 */
public class LoggingUtility
{
    /**
     * This method is used after any result to verify
     * the result of the previous method and see the
     * values of the entire Calculator object
     *
     * @param message the message to pass into confirm
     */
    public static void confirm(Calculator calculator, Logger logger, String message)
    {
        CalculatorView currentView = calculator.getCalculatorView();
        logger.info("Confirm {} Results: {}", currentView, message);
        logger.info("----------------");
        switch (currentView) {
            case VIEW_BASIC, VIEW_PROGRAMMER -> {
                String textPaneValue = calculator.getTextPaneValue();
                if (currentView == VIEW_PROGRAMMER) {
                    CalculatorBase currentBase = calculator.getCalculatorBase();
                    logger.info("Base: {}", currentBase);
                    CalculatorByte currentByte = calculator.getCalculatorByte();
                    logger.info("Byte: {}", currentByte);
                    switch (currentBase) {
                        case BASE_BINARY -> logger.info("textPane: '{}'", calculator.getProgrammerPanel().separateBits(textPaneValue));
                        case BASE_OCTAL -> logger.info("textPane: '{}'", textPaneValue);
                        case BASE_DECIMAL -> logger.info("textPane: '{}'", textPaneValue);
                        case BASE_HEXADECIMAL -> logger.info("textPane: '{}'", textPaneValue);
                    }
                }
                // print out all operators' status versus only the active ones
                boolean isDebug = logger.isDebugEnabled();

                // Log memory values
                if (calculator.isMemoryValuesEmpty()) {
                    if (isDebug) logger.debug("no memories stored!");
                    else logger.info("no memories stored!");
                } else {
                    if (isDebug) {
                        logger.debug("memoryPosition: {}", calculator.getMemoryPosition());
                        logger.debug("memoryRecallPosition: {}", calculator.getMemoryRecallPosition());
                    } else {
                        logger.info("memoryPosition: {}", calculator.getMemoryPosition());
                        logger.info("memoryRecallPosition: {}", calculator.getMemoryRecallPosition());
                    }
                    for (int i = 0; i < calculator.getMemoryPosition(); i++) {
                        if (isDebug) logger.debug("memories[{}]: {}", i, calculator.getMemoryValues()[i]);
                        else logger.info("memories[{}]: {}", i, calculator.getMemoryValues()[i]);
                    }
                }

                // Log calculator values
                if (isDebug) {
                    logger.debug("values[0]: '{}'", calculator.getValues()[0]); // first number
                    logger.debug("values[1]: '{}'", calculator.getValues()[1]); // second number
                    logger.debug("values[2]: '{}'", calculator.getValues()[2]); // operator
                    logger.debug("values[3]: '{}'", calculator.getValues()[3]); // result
                } else {
                    for (int i = 0; i <= calculator.getValuesPosition(); i++) {
                        logger.info("values[{}]: '{}'", i, calculator.getValues()[i]);
                    }
                    if (!calculator.getValues()[2].isEmpty()) logger.info("values[2]: '{}'", calculator.getValueAt(2));
                    if (!calculator.getValues()[3].isEmpty()) logger.info("values[3]: '{}'", calculator.getValueAt(3));
                }

                // Log calculator state
                String currentValue = calculator.getValueAt();
                boolean isNegative = isDebug
                    ? (CalculatorUtility.isNegativeNumber(currentValue) || calculator.negativeNumber())
                    : CalculatorUtility.isNegativeNumber(currentValue);

                if (isDebug) {
                    logger.debug("valuesPosition: {}", calculator.getValuesPosition());
                    logger.debug("obtaining first number: {}", calculator.isObtainingFirstNumber() ? YES.toLowerCase() : NO.toLowerCase());
                    logger.debug("is dot clickable: {}", calculator.isDecimalEnabled() ? YES.toLowerCase() : NO.toLowerCase());
                    logger.debug("is value: '{}' negative?: {}", currentValue, isNegative ? YES.toLowerCase() : NO.toLowerCase());
                } else {
                    logger.info("valuesPosition: {}", calculator.getValuesPosition());
                    logger.info("obtaining first number: {}", calculator.isObtainingFirstNumber() ? YES.toLowerCase() : NO.toLowerCase());
                    logger.info("is dot clickable: {}", calculator.isDecimalEnabled() ? YES.toLowerCase() : NO.toLowerCase());
                    logger.info("is value: '{}' negative?: {}", currentValue, isNegative ? YES.toLowerCase() : NO.toLowerCase());
                }
            }
            case VIEW_SCIENTIFIC -> {
                // TODO: add to first case once ready
                logger.warn("Confirm message not setup for {}", currentView);
            }
            case VIEW_CONVERTER -> {
                logger.info("Converter: {}", calculator.getConverterPanel().getConverterType());
                JTextField field1 = calculator.getConverterPanel().getTextField1();
                JComboBox<CalculatorConverterUnits> box1 = calculator.getConverterPanel().getUnitOptions1();
                logger.info("text field 1: '{}' {}", field1 != null ? field1.getText() : EMPTY,
                        box1 != null ? box1.getSelectedItem() : EMPTY);
                JTextField field2 = calculator.getConverterPanel().getTextField2();
                JComboBox<CalculatorConverterUnits> box2 = calculator.getConverterPanel().getUnitOptions2();
                logger.info("text field 2: '{}' {}", field2 != null ? field2.getText() : EMPTY,
                        box2 != null ? box2.getSelectedItem() : EMPTY);
            }
            case VIEW_DATE -> {
                DateOperation currentDateOperation = calculator.getDateOperation();
                logger.info("dateOperation: {}", currentDateOperation);
                LocalDateTime date = LocalDateTime.of(calculator.getDatePanel().getTheDateFromTheFromDate(), LocalTime.now());
                var updatedDate = date.format(DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy"));
                var capitalizedDay = updatedDate.split(SPACE)[0].toUpperCase();
                var capitalizedMonth = updatedDate.split(SPACE)[1].toUpperCase();
                updatedDate = capitalizedDay + SPACE + capitalizedMonth + SPACE + updatedDate.split(SPACE)[2] + SPACE + updatedDate.split(SPACE)[3];
                logger.info("From Date: {}", updatedDate);
                if (currentDateOperation == DIFFERENCE_BETWEEN_DATES) {
                    date = LocalDateTime.of(calculator.getDatePanel().getTheDateFromTheToDate(), LocalTime.now());
                    updatedDate = date.format(DateTimeFormatter.ofPattern("EEEE, MMMM dd, yyyy"));
                    capitalizedDay = updatedDate.split(SPACE)[0].toUpperCase();
                    capitalizedMonth = updatedDate.split(SPACE)[1].toUpperCase();
                    updatedDate = capitalizedDay + SPACE + capitalizedMonth + SPACE + updatedDate.split(SPACE)[2] + SPACE + updatedDate.split(SPACE)[3];
                    logger.info("To Date: {}", updatedDate);
                    logger.info("Difference");
                    logger.info("Year: {}", calculator.getDatePanel().getYearsDifferenceLabel().getText());
                    logger.info("Month: {}", calculator.getDatePanel().getMonthsDifferenceLabel().getText());
                    logger.info("Weeks: {}", calculator.getDatePanel().getWeeksDifferenceLabel().getText());
                    logger.info("Days: {}", calculator.getDatePanel().getDaysDifferenceLabel().getText());
                } else // dateOperation == ADD_SUBTRACT_DAYS
                {
                    boolean isAddSelected = calculator.getDatePanel().getAddRadioButton().isSelected();
                    if (isAddSelected) logger.info("Add Selected");
                    else logger.info("Subtract Selected");
                    var addSubYears = calculator.getDatePanel().getYearsTextField().getText();
                    if (!addSubYears.isBlank()) logger.info("Years: {}", addSubYears);
                    var addSubMonths = calculator.getDatePanel().getMonthsTextField().getText();
                    if (!addSubMonths.isBlank()) logger.info("Months: {}", addSubMonths);
                    var addSubWeeks = calculator.getDatePanel().getWeeksTextField().getText();
                    if (!addSubWeeks.isBlank()) logger.info("Weeks: {}", addSubWeeks);
                    var addSubDays = calculator.getDatePanel().getDaysTextField().getText();
                    if (!addSubDays.isBlank()) logger.info("Days: {}", addSubDays);
                    logger.info("Result: " + calculator.getDatePanel().getResultsLabel().getText());
                }
            }
        }
        logger.info("--- End Confirm Results ---{}", NEWLINE);
    }

    /**
     * This method is used at the start of any action button.
     * It signifies the start of an action for logging purposes.
     *
     * @param buttonChoice the button that was pressed
     * @param logger       the Logger needed to log the action
     */
    public static void logActionButton(String buttonChoice, Logger logger)
    {
        logger.info("Action for {} started", buttonChoice);
    }

    /**
     * This method is used at the start of any action button.
     * It signifies the start of an action for logging purposes.
     *
     * @param actionEvent the button that created the action
     * @param logger      the Logger needed to log the action
     */
    public static void logActionButton(ActionEvent actionEvent, Logger logger)
    {
        logger.info("Action for {} started", actionEvent.getActionCommand());
    }

    public static void logException(Exception e, Logger logger)
    {
        logger.error("{}: {}", e.getClass().getSimpleName(), e.getMessage(), e);
    }

    public static void logWarning(String message, Logger logger)
    {
        logger.warn("{}", message);
    }

    /**
     * Logs the operation being performed.
     */
    public static void logOperation(Logger logger, Calculator calculator)
    {
        switch (calculator.getValueAt(2)) {
            case PERCENT ->
                    logger.debug("{} / {} = {}%", calculator.getAppropriateValue(), 100, calculator.getValueAt(3));
            case SQUARE_ROOT ->
                    logger.debug("{} squared = {}", calculator.getAppropriateValue(), calculator.getValueAt(3));
            case SQUARED -> logger.debug("{} squared = {}", calculator.getAppropriateValue(), calculator.getValueAt(3));
            case FRACTION ->
                    logger.info("{} / {} = {}", 1, calculator.getAppropriateValue(), calculator.textPaneContainsBadText() ? calculator.getBadText(EMPTY) : calculator.getValueAt(3));
            case NEGATE -> logger.info("{} negated is {}", calculator.getAppropriateValue(), calculator.getValueAt(3));
            case MEMORY_ADD ->
                    logger.info("{} + {} = {}", calculator.getMemoryValues()[calculator.getMemoryPosition() - 1], calculator.getAppropriateValue(), calculator.getValueAt(3));
            case MEMORY_SUBTRACT ->
                    logger.info("{} - {} = {}", calculator.getMemoryValues()[calculator.getMemoryPosition() - 1], calculator.getAppropriateValue(), calculator.getValueAt(3));
            default ->
                    logger.info("{} {} {} = {}", calculator.getValueAt(0), calculator.getValueAt(2), calculator.getValueAt(1), calculator.getValueAt(3));
        }
    }

    /**
     * Logs the values stored in the calculator up to but not including
     * the specified index.
     *
     * @param calculator the Calculator object containing the values
     * @param logger     the Logger needed to log the values
     * @param upToIndex  the number of indices to print from the values array
     */
    public static void logValues(Calculator calculator, Logger logger, int upToIndex)
    {
        for (int index = 0; index < upToIndex; index++) {
            String value = calculator.getValues()[index];
            logger.info("value[{}]: '{}'", index, value);
        }
    }

    /**
     * Logs the value at the current position in the calculator's values array.
     *
     * @param calculator the Calculator object containing the values
     * @param logger     the Logger needed to log the value
     */
    public static void logValuesAtPosition(Calculator calculator, Logger logger)
    {
        logger.debug("values[{}]: '{}'",
                calculator.getValuesPosition(),
                calculator.getValues()[calculator.getValuesPosition()]);
    }

    /**
     * Logs the current value in the text pane of the calculator.
     *
     * @param calculator the Calculator object containing the text pane
     * @param logger     the Logger needed to log the text pane value
     */
    public static void logValueInTextPane(Calculator calculator, Logger logger)
    {
        logger.debug("textPane: {}", calculator.getTextPaneValue());
    }

    /**
     * Logs a failed operation due to a blank value.
     *
     * @param operation  the operation attempted
     * @param calculator the calculator
     * @param logger     the Logger needed to log the warning
     */
    public static void logEmptyValue(String operation, Calculator calculator, Logger logger)
    {
        logger.warn("Attempted to perform {} but values[{}] is empty", operation, calculator.getValuesPosition());
    }

    /**
     * Logs a warning when the user attempts to use a button
     * but there is no number, so the textPane value is used instead.
     *
     * @param buttonChoice the button the user pushed
     * @param calculator   the calculator
     * @param logger       the Logger needed to log the warning
     */
    public static void logUseTextPaneValueWarning(Calculator calculator, Logger logger, String buttonChoice)
    {
        logger.warn("The user pushed {} but there is no number. Using textPane value: '{}'", buttonChoice, calculator.getTextPaneValue());
    }

}
