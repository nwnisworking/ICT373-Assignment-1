package ict373.assignment1.views;

import java.util.List;

import ict373.assignment1.models.Tabular;
import ict373.assignment1.utils.ANSI;
import ict373.assignment1.utils.IO;

/**
 * Abstract View class for rendering views.
 * 
 * @author nwnisworking
 * @date 19/1/2026
 * @filename View.java
 */
public abstract class View{
  /**
   * Render the view.
   */
  public abstract void render();

  /**
   * Clear the console screen.
   */
  protected void clearScreen(){
    IO.print("", ANSI.clearScreen());
  }

  /**
   * Expect a specific response from the user.
   * @param <T> The type of the expected response.
   * @param type The class type of the expected response.
   * @param message The message to display to the user.
   * @param expected_response The expected responses.
   * @return The valid response from the user.
   */
  @SafeVarargs
  protected final <T> T expect(Class<T> type, String message, T ...expected_response){
    boolean invalid = false;

    while(true){
      if(invalid)
        IO.print("", ANSI.up(1), ANSI.ERASE_LINE);

      T value = IO.get(type, message);

      for(T v : expected_response){
        if(v.equals(value)) return value;
      }

      invalid = true;
    }
  }

  /**
   * Pause the view until the user presses Enter.
   */
  protected void pause(){
    IO.pause("Press Enter to continue...");
  }

  /**
   * Print strings to the console.
   * @param strings The strings to print.
   */
  protected void print(String ...strings){
    IO.println(strings);
  }

  /**
   * Display the title of the application.
   */
  protected void header(String ...breadcrumbs){
    clearScreen();
    IO.println(ANSI.bold("Magazine Daily"), "");
    
    IO.print("", "/");

    if(breadcrumbs.length > 0){
      IO.print("/", breadcrumbs);
    }

    IO.println("", "");
  }

  protected <T extends Tabular> void displayTable(List<T> tabulars){
    Tabular tabular = tabulars.get(0);
    String format = tabular.format();

    IO.println(String.format(format, tabular.headers()));

    for(Tabular t : tabulars){
      IO.println(String.format(format, t.row()));
    }
  }
}