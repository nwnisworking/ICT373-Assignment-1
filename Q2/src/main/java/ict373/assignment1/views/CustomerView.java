package ict373.assignment1.views;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

import ict373.assignment1.controllers.CustomerController;
import ict373.assignment1.controllers.PayerController;
import ict373.assignment1.models.Address;
import ict373.assignment1.models.customers.*;
import ict373.assignment1.models.payments.*;
import ict373.assignment1.utils.ANSI;
import ict373.assignment1.utils.IO;

/**
 * Customer View class for rendering customer-related views.
 * 
 * @author nwnisworking
 * @date 19/1/2026
 * @filename CustomerView.java
 */
public class CustomerView extends View{
  /**
   * The controller for this view.
   */
  private CustomerController controller;

  /**
   * Set the controller for this view.
   * @param controller The CustomerController instance.
   */
  public void setController(CustomerController controller){
    this.controller = controller;
  }

  /**
   * Render the customer view.
   */
  public void render(){
    boolean is_running = true;
    
    while(is_running){
      menu();
      
      int option = IO.get(Integer.class, "Select option: ");

      switch(option){
        case 1 -> add();
        case 2 -> remove();
        case 3 -> get();
        case 4 -> controller.getController(PayerController.class).start();
        case 5 -> is_running = false;
      }
    }
  }

  /**
   * Display the add customer view.
   */
  private void add(){
    header("Customer", ANSI.bold("Add"));
    
    Customer customer = getCustomerInfo();
    customer.setAddress(getAddressInfo());

    if(customer instanceof PayingCustomer pc){
      pc.setMethod(getPaymentInfo());
    }

    controller.addCustomer(customer);

    print("", "Customer " + customer.getName() + " added successfully");
    pause();
  }

  /**
   * Display the remove customer view.
   */
  private void remove(){
    header("Customer", ANSI.bold("Remove"));

    List<Customer> customers = controller.getCustomers(Customer.class);

    if(customers.size() == 0){
      print("No customer data available");
      pause();

      return;
    }

    displayTable(customers);
    print("");

    int id = IO.get(Integer.class, "Select customer ID to remove: ");
    
    if(controller.containsCustomer(id)){
      controller.removeCustomer(id);
      print("", "Customer successfully removed");
    }
    else{
      print("", "Unable to find customer with ID " + id);
    }

    pause();
  }

  /**
   * Display the get customer view.
   */
  private void get(){
    header("Customer", ANSI.bold("Get"));
    
    List<Customer> customers = controller.getCustomers(Customer.class);
    Customer customer = null;

    if(customers.size() == 0){
      print("No customer data available");
      pause();

      return;
    }

    displayTable(customers);
    print("");

    int id = IO.get(Integer.class, "Select customer ID to view: ");
    customer = controller.getCustomer(id);

    header("Customer", ANSI.bold("Get"));

    if(customer == null){
      print("Unable to find customer with ID " + id);
    }
    else{
      print(customer + "");
    }

    pause();
  }

  /**
   * Get customer information from user input.
   * @return The Customer object with the provided information.
   */
  private Customer getCustomerInfo(){
    Customer customer;
    char customer_type = expect(
      Character.class, 
      "Is this a paying customer (1/Y = Yes, 0/N = No): ", 
      'N', 'n', '0', 'y', 'Y', '1'
    );

    if(customer_type == 'Y' || customer_type == 'y' || customer_type == '1'){
      customer = new PayingCustomer();
    }
    else{
      customer = new AssociateCustomer();
    }

    print("", "-------- Personal Information --------");
    
    customer.setName(IO.get(String.class, "Name: "));
    customer.setEmail(IO.get(String.class, "Email: "));

    return customer;
  }

  /**
   * Get address information from user input.
   * @return The Address object with the provided information.
   */
  private Address getAddressInfo(){
    Address address = new Address();

    print("", "-------- Delivery Address --------");
    address.setStreetName(IO.get(String.class, "Street Name: "));
    address.setBlockNumber(IO.get(Integer.class, "Block Number: "));
    address.setPostalCode(IO.get(Integer.class, "Postal Code: "));
    address.setUnitNumber(IO.get(String.class, "Unit Number: "));

    return address;
  }

  /**
   * Get payment method information from user input.
   * @return The Method object with the provided information.
   */
  private Method getPaymentInfo(){
    Method method;

    print("", "-------- Payment Info --------");
    int method_type = expect(
      Integer.class, 
      "Payment method (1 = Credit Card, 2 = Direct Debit): ", 
      1, 2
    );

    if(method_type == 1){
      String card_number = IO.get(String.class, "Card Number: ");
      DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/M/yyyy");

      while(true){
        try{
          String date = IO.get(String.class, "Expiry Date (DD/MM/YYYY): ");
          LocalDate expiry_date = LocalDate.parse(date, formatter);
          
          method = new CreditCard(card_number, expiry_date);
  
          break;
        }
        catch(DateTimeParseException ex){
          print("The date provided is invalid.");
        }
      }
    }
    else{
      String account_number = IO.get(String.class, "Account Number: ");
      String bank_name = IO.get(String.class, "Bank Name: ");

      method = new DirectDebit(account_number, bank_name);
    }

    return method;
  }

  /**
   * Display the customer menu.
   */
  private void menu(){
    header(ANSI.bold("Customer"));
    print(
      "1. Add",
      "2. Remove",
      "3. Get",
      "4. Payer",
      "5. Exit",
      ""
    );
  }
}