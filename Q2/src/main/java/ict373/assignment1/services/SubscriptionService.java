package ict373.assignment1.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import ict373.assignment1.models.customers.Customer;
import ict373.assignment1.models.publications.*;

/**
 * SubscriptionService class for managing customer subscriptions to publications.
 * 
 * @author nwnisworking
 * @date 25/1/2026
 * @filename SubscriptionService.java
 */
public class SubscriptionService{
  /**
   * Map to store subscriptions with customers as keys and their subscribed publications as values.
   */
  private Map<Customer, ArrayList<Publication>> subscriptions = new HashMap<>();

  /**
   * Subscribe a customer to a publication.
   * @param customer The customer to be subscribed.
   * @param publication The publication to subscribe to.
   */
  public void subscribe(Customer customer, Publication publication){
    if(publication instanceof Supplement supplement && supplement.getMagazine() == null){
      return;
    }

    subscriptions
    .computeIfAbsent(customer, e -> new ArrayList<>())
    .add(publication);
  }

  /**
   * Unsubscribe a customer from a publication.
   * @param customer The customer to be unsubscribed.
   * @param publication The publication to unsubscribe from.
   */
  public void unsubscribe(Customer customer, Publication publication){
    if(!subscriptions.containsKey(customer)) return;

    ArrayList<Publication> publications = subscriptions.get(customer);
    
    publications.remove(publication);

    if(!publications.contains(publication)){
      publications.removeIf(e -> (e instanceof Supplement supplement && publication.equals(supplement.getMagazine())));
    }
  }

  /**
   * Get the list of publications a customer is subscribed to.
   * @param customer The customer whose subscriptions are to be retrieved.
   * @return List of publications the customer is subscribed to.
   */
  public ArrayList<Publication> getSubscriptions(Customer customer){
    if(!subscriptions.containsKey(customer)){
      subscriptions.put(customer, new ArrayList<>());
    }

    return new ArrayList<>(subscriptions.get(customer));
  }

  /**
   * Get the list of customers who have subscriptions.
   * @return List of customers with subscriptions.
   */
  public ArrayList<Customer> getCustomersWithSubscription(){
    return new ArrayList<>(subscriptions.keySet());
  }

  /**
   * Remove a customer and all their subscriptions.
   * @param customer The customer to be removed.
   */
  public void removeCustomer(Customer customer){
    subscriptions.remove(customer);
  }

  /**
   * Remove a publication from all customers' subscriptions.
   * @param publication The publication to be removed.
   */
  public void removePublication(Publication publication){
    for(Customer customer : subscriptions.keySet()){
      unsubscribe(customer, publication);
    }
  }
}
