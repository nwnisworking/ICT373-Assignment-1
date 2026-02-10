package ict373.assignment1.controllers;

import java.util.ArrayList;
import java.util.List;

import ict373.assignment1.models.customers.Customer;
import ict373.assignment1.models.publications.Publication;
import ict373.assignment1.services.*;
import ict373.assignment1.views.SubscriptionView;

/**
 * <strong>SubscriptionController class</strong>
 * 
 * <p>The subscription controller is responsible for managing subscription-related operations.</p>
 * 
 * @author nwnisworking
 * @date 28/1/2026
 * @filename SubscriptionController.java
 */
public class SubscriptionController implements Controller{
  /**
   * The subscription service for managing subscription data.
   */
  private SubscriptionService subscription_service;

  /**
   * The customer service for managing customer data.
   */
  private CustomerService customer_service;

  /**
   * The publication service for managing publication data.
   */
  private PublicationService publication_service;

  /**
   * The subscription view associated with this controller.
   */
  private SubscriptionView view;

  /**
   * Constructor for SubscriptionController.
   * @param subscription_view The subscription view associated with this controller.
   * @param subscription_service The subscription service for managing subscription data.
   * @param publication_service The publication service for managing publication data.
   * @param customer_service The customer service for managing customer data.
   */
  public SubscriptionController(SubscriptionView subscription_view, SubscriptionService subscription_service, PublicationService publication_service, CustomerService customer_service){
    view = subscription_view;
    this.subscription_service = subscription_service;
    this.publication_service = publication_service;
    this.customer_service = customer_service;

    view.setController(this);
  }

  /**
   * Get a customer by ID.
   * @param customer_id The ID of the customer.
   * @return The customer instance.
   */
  public <T extends Customer> List<T> getCustomers(Class<T> type){
    return customer_service.list(type);
  }

  /**
   * Get a publication by ID.
   * @param publication_id The ID of the publication.
   * @return The publication instance.
   */
  public <T extends Publication> List<T> getPublications(Class<T> type){
    return publication_service.list(type);
  }

  /**
   * Get subscriptions for a customer.
   * @param customer The customer whose subscriptions are to be retrieved.
   * @return List of publications the customer is subscribed to.
   */
  public ArrayList<Publication> getCustomerSubscriptions(Customer customer){
    return subscription_service.getSubscriptions(customer);
  }

  /**
   * Add a new subscription for a customer to a publication.
   * @param customer The customer subscribing.
   * @param publication The publication to subscribe to.
   */
  public void subscribe(Customer customer, Publication publication){
    subscription_service.subscribe(customer, publication);
  }

  /**
   * Remove a subscription for a customer from a publication.
   * @param customer The customer unsubscribing.
   * @param publication The publication to unsubscribe from.
   */
  public void unsubscribe(Customer customer, Publication publication){
    subscription_service.unsubscribe(customer, publication);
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
   * Start the subscription controller by rendering the view.
   */
  @Override
  public void start(){
    view.render();
  }
}
