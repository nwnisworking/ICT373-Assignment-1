package ict373.assignment1.utils;

import java.util.Scanner;

/**
 * <strong>IO class</strong>
 * <p>IO class provides utility methods for input and output operations. </p>
 * 
 * @author nwnisworking
 * @date 25/1/2026
 * @filename IO.java
 */
public class IO{
  /**
   * Scanner instance for reading input.
   */
  private static final Scanner scanner = new Scanner(System.in);
  
  /**
   * Get input of specified type from the user with a prompt message.
   * @param <V> The type of input to be read.
   * @param type The Class object of the type to be read.
   * @param message The prompt message to display to the user.
   * @return The input value of the specified type.
   */
  public static <V> V get(Class<V> type, String message){
    while(true){
      try{
        print("", message);
        V value = getValue(type, false);

        if(type == String.class){
          String s = (String) value;

          // Prevent empty string input
          if(s.isBlank()) continue;
        }

        return value;
      }
      catch(Exception e){
        // Clear number input error
        if(!(type.equals(String.class) || type.equals(Character.class)))
          scanner.nextLine();

        IO.print("", ANSI.up(1), ANSI.ERASE_LINE);
      }
    }
  }

  /**
   * Get input of specified type from the user.
   * @param <V> The type of input to be read.
   * @param type The Class object of the type to be read.
   * @param allow_break Whether to allow breaking input (for Character type).
   * @return The input value of the specified type.
   */
  private static <V> V getValue(Class<V> type, boolean allow_break){
    V value;

    if(type == String.class){
      value = type.cast(scanner.nextLine());

      if(((String) value).isBlank()){
        throw new IllegalArgumentException();
      }

    }
    else if(type == Integer.class){
      value = type.cast(scanner.nextInt());
      scanner.nextLine();
    }
    else if(type == Short.class){
      value = type.cast(scanner.nextShort());
      scanner.nextLine();
    }
    else if(type == Long.class){
      value = type.cast(scanner.nextLong());
      scanner.nextLine();
    }
    else if(type == Float.class){
      value = type.cast(scanner.nextFloat());
      scanner.nextLine();
    }
    else if(type == Double.class){
      value = type.cast(scanner.nextDouble());
      scanner.nextLine();
    }
    else if(type == Boolean.class){
      value = type.cast(scanner.nextBoolean());
      scanner.nextLine();
    }
    else if(type == Character.class){
      String temp = scanner.nextLine();

      if(temp.isEmpty() && allow_break == false){
        throw new IllegalArgumentException();
      }

      if(allow_break == true){
        value = type.cast(' ');
      }
      else{
        value = type.cast(temp.charAt(0));
      }
    }
    else{
      throw new IllegalArgumentException();
    }

    return value;
  }

  /**
   * Pause the program execution until the user presses a key.
   * @param message The message to display to the user.
   */
  public static void pause(String message){
    IO.println("");
    IO.print("", message);
    getValue(Character.class, true);
  }

  /**
   * Print data to the console without a newline.
   * @param <V> The type of data to be printed.
   * @param sep The separator to use between data items.
   * @param data The data items to be printed.
   */
  @SafeVarargs
  public static <V> void print(String sep, V ...data){
    for(int i = 0, length = data.length; i < length; i++){
      System.out.print(data[i]);

      if(i != length - 1){
        System.out.print(sep);
      }
    }
  }

  /**
   * Print data to the console with a newline.
   * @param <V> The type of data to be printed.
   * @param data The data items to be printed.
   */
  @SafeVarargs
  public static <V> void println(V ...data){
    for(V value : data){
      System.out.println(value);
    }
  }
}
