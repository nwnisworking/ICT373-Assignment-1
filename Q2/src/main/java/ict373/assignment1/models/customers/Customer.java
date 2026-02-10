package ict373.assignment1.models.customers;

import ict373.assignment1.models.Address;
import ict373.assignment1.models.Tabular;

/**
 * <strong>Customer class</strong>
 * <p>Abstract base class representing a customer.</p>
 * 
 * <p>Assumptions: </p>
 * <p> - A customer has a unique ID to identify them.</p>
 * <p> - A customer has a name, email, and address.</p>
 * <p> - There are two types of customers: PayingCustomer and AssociateCustomer.</p>
 * 
 * @author nwnisworking
 * @date 25/1/2026
 * @filename Customer.java
 */
public abstract class Customer implements Tabular{
  /**
   * Unique identifier for the customer.
   */
  protected int id;
  
  /**
   * Name of the customer.
   */
  protected String name;

  /**
   * Email of the customer.
   */
  protected String email;

  /**
   * Address of the customer.
   */
  protected Address address;

  /**
   * Set the unique identifier for the customer.
   * @param id The unique identifier to be set.
   */
  public void setId(int id){
    this.id = id;
  }

  /**
   * Get the unique identifier of the customer.
   * @return The unique identifier of the customer.
   */
  public int getId(){
    return id;
  }

  /**
   * Set the name of the customer.
   * @param name The name to be set.
   */
  public void setName(String name){
    this.name = name;
  }

  /**
   * Get the name of the customer.
   * @return The name of the customer.
   */
  public String getName(){
    return name;
  }

  /**
   * Set the email of the customer.
   * @param email The email to be set.
   */
  public void setEmail(String email){
    this.email = email;
  }

  /**
   * Get the email of the customer.
   * @return The email of the customer.
   */
  public String getEmail(){
    return email;
  }

  /**
   * Set the address of the customer.
   * @param address The address to be set.
   */
  public void setAddress(Address address){
    this.address = address;
  }

  /**
   * Get the address of the customer.
   * @return The address of the customer.
   */
  public Address getAddress(){
    return address;
  }

  /**
   * Get the headers for tabular representation of the Customer.
   * @return An array of strings representing the headers.
   */
  @Override
  public Object[] headers() {
    return new Object[]{"ID", "Name", "Email", "Type"};
  }

  /**
   * Get the row data for tabular representation of the Customer.
   * @return An array of strings representing the row data.
   */
  @Override
  public Object[] row() {
    return new Object[]{
      id + "",
      name,
      email,
      this instanceof PayingCustomer ? "Paying" : "Associate"
    };
  }

  /**
   * Get the format string for tabular representation of the Customer.
   * @return The format string.
   */
  @Override
  public String format() {
    return "%-3s | %-32s | %-64s | %-10s";
  }

  /**
   * String representation of the Customer.
   * @return The string representation of the Customer.
   */
  @Override
  public String toString(){
    return String.format(
      """
      -------- Customer Information --------
      Name: %s
      Email: %s
      Address: %s""",
      name,
      email,
      address
    );
  }
}
