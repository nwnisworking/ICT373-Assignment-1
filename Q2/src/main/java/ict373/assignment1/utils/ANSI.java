package ict373.assignment1.utils;

/**
 * <strong>ANSI class</strong>
 * <p>ANSI class containing ANSI escape codes for text formatting and screen manipulation. </p>
 * 
 * @author nwnisworking
 * @date 19/1/2026
 * @file ANSI.java
 */
public class ANSI{
  /**
   * ANSI escape code for home position
   */
  public static final String HOME_POSITION = "\033[H";

  /**
   * ANSI escape code for erasing the screen
   */
  public static final String ERASE = "\033[2J";

  /**
   * ANSI escape code for erasing the current line
   */
  public static final String ERASE_LINE = "\033[2K";

  /**
   * ANSI escape code for erasing from cursor to the end of the line
   */
  public static final String ERASE_CURSOR_TO_LINE = "\033[0K";

  /**
   * ANSI escape code for bold text
   */
  public static final String BOLD = "\033[1m";

  /**
   * ANSI escape code to turn off bold text
   */
  public static final String BOLD_OFF = "\033[22m";

  /**
   * ANSI escape code for underlined text
   */
  public static final String UNDERLINE = "\033[4m";

  /**
   * ANSI escape code to turn off underlined text
   */
  public static final String UNDERLINE_OFF = "\033[24m";

  /**
   * ANSI escape code for italic text
   */
  public static final String ITALIC = "\033[3m";

  /**
   * ANSI escape code to turn off italic text
   */
  public static final String ITALIC_OFF = "\033[23m";

  /**
   * ANSI escape code for strikethrough text
   */
  public static final String STRIKETHROUGH = "\033[9m";

  /**
   * ANSI escape code to turn off strikethrough text
   */
  public static final String STRIKETHROUGH_OFF = "\033[29m";

  /**
   * ANSI escape code to reset text formatting
   */
  public static final String RESET = "\033[0m";

  /**
   * Clear the console screen.
   * @return The ANSI escape code string to clear the screen.
   */
  public static String clearScreen(){
    return HOME_POSITION + ERASE;
  }

  /**
   * Format text as bold.
   * @param text The text to be formatted.
   * @return The bold formatted text.
   */
  public static String bold(String text){
    return BOLD + text + BOLD_OFF;
  }

  /**
   * Format text as underlined.
   * @param text The text to be formatted.
   * @return The underlined formatted text.
   */
  public static String right(int num){
    return "\033[" + num + "C";
  }

  /**
   * Format text as right-aligned.
   * @param text The text to be formatted.
   * @return The right-aligned formatted text.
   */
  public static String right(String text){
    return "\033[999G" + "\033[" + text.length() + "D" + text;
  }

  /**
   * Format text as left-aligned.
   * @param text The text to be formatted.
   * @return The left-aligned formatted text.
   */
  public static String left(int num){
    return "\033[" + num + "D";
  }

  /**
   * Format text as left-aligned.
   * @param text The text to be formatted.
   * @return The left-aligned formatted text.
   */
  public static String left(String text){
    return "\033[0G" + text;
  }

  /**
   * Move the cursor up by a specified number of lines.
   * @param num The number of lines to move up.
   * @return The ANSI escape code string to move the cursor up.
   */
  public static String up(int num){
    return "\033[" + num + "A";
  }

  /**
   * Move the cursor down by a specified number of lines.
   * @param num The number of lines to move down.
   * @return The ANSI escape code string to move the cursor down.
   */
  public static String down(int num){
    return "\033[" + num + "B";
  }

  /**
   * Save the current screen state.
   * @return The ANSI escape code string to save the screen state.
   */
  public static String save(){
    return "\033[?47h";
  }

  /**
   * Restore the previously saved screen state.
   * @return The ANSI escape code string to restore the screen state.
   */
  public static String restore(){
    return "\033[?47l";
  }
}