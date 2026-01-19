package ci553.happyshop.utility;

/**
 * UIStyle is a centralized Java final class that holds all JavaFX UI-related style and size constants
 * used across all client views in the system.
 *
 * These values are grouped here rather than being hardcoded throughout the codebase:
 * - improves maintainability, ensures style consistency,
 * - avoids hardcoded values scattered across the codebase.
 *
 * Example usages:
 * - UIStyle.HistoryWinHeight for setting the height of the order history window
 * - UIStyle.labelStyle for applying consistent styling to labels
 *
 * Design rationale:
 * - Declared as a final class: prevents inheritance and misuse
 * - Private constructor: prevents instantiation (this is a static-only utility class)
 * - Holds only static constants: ensures minimal memory usage and clean syntax
 *
 *  Why a Record is NOT appropriate:
 * - Records are intended for immutable instance data (e.g., DTOs), not static constants
 * - This class has no record components — everything is static
 * - We're using this as a utility container, not a data model
 *
 *  Reminder:
 *  Just because a class has no behavior and only data does NOT mean it should be a record.
 *  If all members are static constants, use a final utility class like this one.
 */

public final class UIStyle {

    //private constructor prevents instantiation
    private UIStyle() {
        throw new UnsupportedOperationException("UIStyle is a utility class");
    }
    
    public static boolean isDarkMode = false;
    
    public static void setTheme(boolean dark) {
        isDarkMode = dark;
        if (dark) {
            labelStyle = "-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: white; -fx-background-color: #333333;";
            labelTitleStyle = "-fx-font-weight: bold; -fx-font-size: 16px; -fx-text-fill: #E0B0FF;"; // Light purple
            rootStyle = "-fx-padding: 8px; -fx-background-color: #121212;";
            rootStyleBlue = "-fx-padding: 8px; -fx-background-color: #1E1E1E;";
            rootStyleGray = "-fx-padding: 8px; -fx-background-color: #2C2C2C;";
            rootStyleWarehouse = "-fx-padding: 8px; -fx-background-color: #3E2723;"; // Dark brown/red
            rootStyleYellow = "-fx-padding: 8px; -fx-background-color: #263238;"; // Dark blue-grey
            rootVipCustomerStyle = "-fx-padding: 8px; -fx-background-color: #4E342E;";
            labelMulLineStyle = "-fx-font-size: 16px; -fx-background-color: #333333; -fx-text-fill: white;";
            labelPriceStyle = "-fx-font-size: 16px; -fx-background-color: #263238; -fx-text-fill: white;"; // Dark blue-grey
            listViewStyle = "-fx-border-color: #555; -fx-border-width: 1px; -fx-background-color: #333; -fx-font-size: 14px; -fx-control-inner-background: #333; -fx-text-fill: white;";
        } else {
            // Restore Light Mode Defaults
            labelStyle = "-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: black; -fx-background-color: lightblue;";
            labelTitleStyle = "-fx-font-weight: bold; -fx-font-size: 16px; -fx-text-fill: purple;";
            rootStyle = "-fx-padding: 8px; -fx-background-color: lightgreen";
            rootStyleBlue = "-fx-padding: 8px; -fx-background-color: lightblue";
            rootStyleGray = "-fx-padding: 8px; -fx-background-color: lightgray";
            rootStyleWarehouse = "-fx-padding: 8px; -fx-background-color: lightpink";
            rootStyleYellow = "-fx-padding: 8px; -fx-background-color: lightyellow";
            rootVipCustomerStyle = "-fx-padding: 8px; -fx-background-color: burlywood";
            labelMulLineStyle = "-fx-font-size: 16px; -fx-background-color: lightpink";
            labelPriceStyle = "-fx-font-size: 16px; -fx-background-color: lightyellow";
            listViewStyle = "-fx-border-color: #ccc; -fx-border-width: 1px; -fx-background-color: white; -fx-font-size: 14px;";
        }
    }

    public static final int customerWinWidth = 610;
    public static final int customerWinHeight = 310; // Slightly increased for extra button
    public static final int removeProNotifierWinWidth = customerWinWidth / 2 + 160;
    public static final int removeProNotifierWinHeight = 230;

    public static final int pickerWinWidth = 310;
    public static final int pickerWinHeight = 300;

    public static final int trackerWinWidth = 210;
    public static final int trackerWinHeight = 300;

    public static final int warehouseWinWidth = 630;
    public static final int warehouseWinHeight = 300;
    public static final int AlertSimWinWidth = 300;
    public static final int AlertSimWinHeight = 170;
    public static final int HistoryWinWidth = 300;
    public static final int HistoryWinHeight = 140;

    public static final int EmergencyExitWinWidth = 200;
    public static final int EmergencyExitWinHeight = 300;

    public static String labelTitleStyle = "-fx-font-weight: bold; " +
            "-fx-font-size: 16px; -fx-text-fill: purple;";

    public static String labelStyle = "-fx-font-weight: bold; " +
            "-fx-font-size: 14px; " +
            "-fx-text-fill: black; " +
            "-fx-background-color: lightblue;";

    public static final String labelLowStockStyle =
            "-fx-font-size: 12px; -fx-text-fill: red;";

    public static final String comboBoxStyle = "-fx-font-weight: bold; " +
            "-fx-font-size: 14px;";

    public static final String buttonStyle = "-fx-font-size: 15";

    public static String rootStyle = "-fx-padding: 8px; " +
            "-fx-background-color: lightgreen";

    public static String rootStyleBlue = "-fx-padding: 8px; " +
            "-fx-background-color: lightblue";

    public static String rootStyleGray = "-fx-padding: 8px; " +
            "-fx-background-color: lightgray";

    public static String rootStyleWarehouse = "-fx-padding: 8px; " +
            "-fx-background-color: lightpink";

    public static String rootStyleYellow = "-fx-padding: 8px; " +
            "-fx-background-color: lightyellow";

    public static String rootVipCustomerStyle = "-fx-padding: 8px; " +
            "-fx-background-color: burlywood";

    public static final String spinnerArrowStyle = "-fx-font-size: 12px; -fx-padding: 0;";

    public static final String textFiledStyle = "-fx-font-size: 16";
    public static final String smallTextFiledStyle = "-fx-font-size: 14";
    public static final String tinyTextFiledStyle = "-fx-font-size: 12";

    public static String labelMulLineStyle = "-fx-font-size: 16px; " +
            "-fx-background-color: lightpink";

    public static String labelPriceStyle = "-fx-font-size: 16px; " +
            "-fx-background-color: lightyellow";

    public static String listViewStyle = "-fx-border-color: #ccc; " +
            "-fx-border-width: 1px; -fx-background-color: white; -fx-font-size: 14px;";

    public static final String manageStockChildStyle = "-fx-background-color: lightgrey; " +
            "-fx-border-color: lightgrey; " +
            "-fx-border-width: 1px; " +
            "-fx-padding: 5px;";

    public static final String manageStockChildStyle1 = "-fx-background-color: lightyellow; " +
            "-fx-border-color: lightyellow; " +
            "-fx-border-width: 1px; " +
            "-fx-padding: 5px;";

    public static final String greenFillBtnStyle = "-fx-background-color: green; " +
            "-fx-text-fill: white; -fx-font-size: 14px;";
    public static final String redFillBtnStyle = "-fx-background-color: red; " +
            "-fx-text-fill: white; -fx-font-size: 14px; ";

    public static final String searchBtnStyle = "-fx-background-color: purple; " +
            "-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;";

    public static final String grayFillBtnStyle = "-fx-background-color: gray; " +
            "-fx-text-fill: white; -fx-font-size: 14px; ";

    public static final String blueFillBtnStyle = "-fx-background-color: blue; " +
            "-fx-text-fill: white; -fx-font-size: 14px;";
    public static final String alertBtnStyle = "-fx-background-color: green; " +
            "-fx-text-fill: white; -fx-font-size: 12px; -fx-font-weight: bold;";

    public static final String alertTitleLabelStyle = "-fx-font-size: 16px; " +
            "-fx-font-weight: bold; " +
            "-fx-text-fill: red; " + "-fx-background-color: lightblue;";

    public static final String alertContentTextAreaStyle = "-fx-font-size: 14px;" +
            "-fx-font-weight: normal;-fx-control-inner-background: lightyellow; -fx-text-fill: darkblue;";

    public static final String alertContentUserActionStyle = "-fx-font-size: 14px;" +
            "-fx-font-weight: normal; -fx-text-fill: green;";

    public static final String tooltipStyle = "-fx-background-color: lightyellow; -fx-text-fill: red;";

}
