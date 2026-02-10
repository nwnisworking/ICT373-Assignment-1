package ict373.assignment1.models;

/**
 * <strong>Tabular interface</strong>
 * <p>Interface representing a tabular data structure.</p>
 * 
 * @author nwnisworking
 * @date 26/1/2026
 * @filename Tabular.java
 */
public interface Tabular{
  /**
   * Get the headers for the tabular data.
   * @return An array of header strings.
   */
  Object[] headers();

  /**
   * Get the row data for the tabular data.
   * @return An array of row strings.
   */
  Object[] row();

  /**
   * Get the format for the tabular data.
   * @return The format of the tabular data.
   */
  String format();
}
