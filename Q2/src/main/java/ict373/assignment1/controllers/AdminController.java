package ict373.assignment1.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import ict373.assignment1.models.customers.Customer;
import ict373.assignment1.models.customers.PayingCustomer;
import ict373.assignment1.models.publications.Publication;
import ict373.assignment1.services.CustomerService;
import ict373.assignment1.services.SubscriptionService;
import ict373.assignment1.views.AdminView;

/**
 * <strong>AdminController class</strong>
 * 
 * <p>The admin controller is responsible for managing the main view for admin users.
 * It provides functionality to set and retrieve other controllers, as well as starting the admin view.</p>
 * 
 * @author nwnisworking
 * @date 19/1/2026
 * @filename AdminController.java
 */
public class AdminController implements Controller{
  /**
   * The admin view associated with this controller.
   */
  private AdminView view;
  
  /**
   * The subscription service used for managing subscriptions.
   */
  private SubscriptionService subscription_service;

  /**
   * The customer service used for managing customers.
   */
  private CustomerService customer_service;

  /**
   * Map to store other controllers by their class type.
   */
  private Map<Class<? extends Controller>, Controller> controllers = new HashMap<>();

  /**
   * Constructor for AdminController.
   * @param view The admin view associated with this controller.
   */
  public AdminController(AdminView view, SubscriptionService subscription_service, CustomerService customer_service){
    this.view = view;
    this.subscription_service = subscription_service;
    this.customer_service = customer_service;

    view.setController(this);
  }

  /**
   * Set another controller for this admin controller.
   * @param controller The controller to be set.
   */
  public void setController(Controller controller){
    controllers.put(controller.getClass(), controller);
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
   * Get a list of customers who have subscriptions.
   * @return List of customers with subscriptions.
   */
  public ArrayList<Customer> getCustomersWithSubscription(){
    return subscription_service.getCustomersWithSubscription();
  }

  /**
   * Get the list of publications a customer is subscribed to.
   * @param customer The customer whose subscriptions are to be retrieved.
   * @return List of publications the customer is subscribed to.
   */
  public ArrayList<Publication> getSubscriptions(Customer customer){
    return subscription_service.getSubscriptions(customer);
  }

  /**
   * Get a list of all paying customers.
   * @return List of paying customers.
   */
  public ArrayList<PayingCustomer> getPayingCustomers(){
    return new ArrayList<>(customer_service.list(PayingCustomer.class));
  }

  /**
   * Start the admin controller by rendering the view.
   */
  @Override
  public void start(){
    view.render();
  }
}
