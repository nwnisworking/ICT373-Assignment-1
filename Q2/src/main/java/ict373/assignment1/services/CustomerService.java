package ict373.assignment1.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ict373.assignment1.models.customers.*;
import ict373.assignment1.utils.EventListener;

/**
 * <strong>CustomerService class</strong>
 * 
 * <p>CustomerService class manages customer data and operations.</p>
 * 
 * @author nwnisworking
 * @date 25/1/2026
 * @filename CustomerService.java
 */
public class CustomerService extends EventListener<Customer>{
  /**
   * Unique identifier for customers which increments with each new customer added.
   */
  private int id = 0;

  /**
   * Map to store customers with their unique IDs, allowing for efficient retrieval of customer data.
   */
  private Map<Integer, Customer> customers = new HashMap<>();

  /**
   * Add a new customer to the service.
   * @param customer The customer to be added.
   */
  public void addCustomer(Customer customer){
    customers.put(id, customer);
    customer.setId(id);

    id++;

    dispatch("add_customer", customer);
  }

  /**
   * Remove a customer from the service by their unique ID.
   * @param customer_id The unique ID of the customer to be removed.
   */
  public void removeCustomer(int customer_id){
    Customer customer = customers.get(customer_id);

    if(customer == null) return;

    dispatch("remove_customer", customer);

    if(customer instanceof PayingCustomer){
      PayingCustomer pc = (PayingCustomer) customer;
      pc.removeAllAssociates();
    }
    else{
      AssociateCustomer ac = (AssociateCustomer) customer;
      ac.removePayer();
    }

    customers.remove(customer_id);
  }

  /**
   * Check if a customer exists by their unique ID.
   * @param customer_id The unique ID of the customer.
   * @return True if the customer exists, false otherwise.
   */
  public boolean containsCustomer(int customer_id){
    return customers.containsKey(customer_id);
  }

  /**
   * Get a customer by their unique ID.
   * @param customer_id The unique ID of the customer.
   * @return The Customer object if found, null otherwise.
   */
  public Customer getCustomer(int customer_id){
    return customers.get(customer_id);
  }

  /**
   * Get a list of customers of a specific type (e.g., PayingCustomer, AssociateCustomer).
   * @param <T> The type of customer to retrieve.
   * @param type The class type of the customer.
   * @return A list of customers of the specified type.
   */
  public <T extends Customer> List<T> list(Class<T> type){
    return customers
    .values()
    .stream()
    .filter(type::isInstance)
    .map(type::cast)
    .toList();
  }
}