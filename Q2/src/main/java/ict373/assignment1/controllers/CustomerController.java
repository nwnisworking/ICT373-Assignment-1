package ict373.assignment1.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ict373.assignment1.models.customers.Customer;
import ict373.assignment1.services.CustomerService;
import ict373.assignment1.views.CustomerView;

/**
 * <strong>CustomerController class</strong>
 * 
 * <p>The customer controller is responsible for managing customer-related operations.</p>
 * 
 * @author nwnisworking
 * @date 28/1/2026
 * @filename CustomerController.java
 */
public class CustomerController implements Controller{
  /**
   * The customer view associated with this controller.
   */
  private CustomerView view;

  /**
   * The customer service for managing customer data.
   */
  private CustomerService service;

  /**
   * Map to store other controllers by their class type.
   */
  private Map<Class<? extends Controller>, Controller> controllers = new HashMap<>();

  /**
   * Constructor for CustomerController.
   * @param customer_view The customer view associated with this controller.
   * @param customer_service The customer service for managing customer data.
   */
  public CustomerController(CustomerView customer_view, CustomerService customer_service){
    view = customer_view;
    service = customer_service;

    view.setController(this);
  }

  /**
   * Get a controller by its class type.
   * @param <T> The type of the controller.
   * @param type The class type of the controller.
   * @return The controller instance.
   * @throws IllegalArgumentException if the controller is not found.
   */
  public <T extends Controller> T getController(Class<T> type){
    Controller controller = controllers.get(type);

    if(controller == null)
      throw new IllegalArgumentException("Controller not found: " + type.getSimpleName());
    
    return type.cast(controller);
  }

  /**
   * Set another controller for this customer controller.
   * @param controller The controller to be set.
   */
  public void setController(Controller controller){
    controllers.put(controller.getClass(), controller);
  }

  /**
   * Add a new customer.
   * @param customer The customer to be added.
   */
  public void addCustomer(Customer customer){
    service.addCustomer(customer);
  }

  /**
   * Check if a customer exists by ID.
   * @param customer_id The ID of the customer.
   * @return true if the customer exists, false otherwise.
   */
  public boolean containsCustomer(int customer_id){
    return service.containsCustomer(customer_id);
  }

  /**
   * Remove a customer by ID.
   * @param customer_id The ID of the customer to be removed.
   */
  public void removeCustomer(int customer_id){
    service.removeCustomer(customer_id);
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
   * Start the customer controller by rendering the view.
   */
  @Override
  public void start(){
    view.render();
  }
}
