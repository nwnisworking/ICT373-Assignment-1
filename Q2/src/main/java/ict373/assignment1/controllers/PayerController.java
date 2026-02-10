package ict373.assignment1.controllers;

import java.util.List;

import ict373.assignment1.models.customers.*;
import ict373.assignment1.services.CustomerService;
import ict373.assignment1.views.PayerView;

/**
 * <strong>PayerController class</strong>
 * 
 * <p>The payer controller is responsible for managing payer-related operations.</p>
 * @author nwnisworking
 * @date 28/1/2026
 * @filename PayerController.java
 */
public class PayerController implements Controller{
  /**
   * The payer view associated with this controller.
   */
  private PayerView view;

  /**
   * The customer service for managing customer data.
   */
  private CustomerService service;

  /**
   * Constructor for PayerController.
   * @param payer_view The payer view associated with this controller.
   * @param customer_service The customer service for managing customer data.
   */
  public PayerController(PayerView payer_view, CustomerService customer_service){
    view = payer_view;
    service = customer_service;

    view.setController(this);
  }

  /**
   * Get a customer by ID.
   * @param customer_id The ID of the customer.
   * @return The customer instance.
   */
  public Customer getCustomer(int customer_id){
    return service.getCustomer(customer_id);
  }

  /**
   * Get a list of customers of a specific type.
   * @param <T> The type of the customer.
   * @param type The class type of the customer.
   * @return A list of customers of the specified type.
   */
  public <T extends Customer> List<T> getCustomers(Class<T> type){
    return service.list(type);
  }

  /**
   * Get a list of associate customers without an assigned payer.
   * @return A list of associate customers without a payer.
   */
  public List<AssociateCustomer> getEmptyAssociates(){
    return service
    .list(AssociateCustomer.class)
    .stream()
    .filter(e -> e.getPayer() == null)
    .toList();
  }

  /**
   * Start the payer controller by rendering the view.
   */
  @Override
  public void start(){
    view.render();
  }
}
