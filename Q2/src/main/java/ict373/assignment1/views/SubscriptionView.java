package ict373.assignment1.views;

import java.util.ArrayList;
import java.util.List;

import ict373.assignment1.controllers.SubscriptionController;
import ict373.assignment1.models.customers.*;
import ict373.assignment1.models.publications.*;
import ict373.assignment1.utils.ANSI;
import ict373.assignment1.utils.IO;

public class SubscriptionView extends View{
  private SubscriptionController controller;

  private Customer customer;

  public void setController(SubscriptionController controller){
    this.controller = controller;
  }
  
  public void render(){
    boolean is_running = true;
    customer = getCustomer();

    if(customer == null) return;

    while(is_running){
      menu();

      int option = IO.get(Integer.class, "Select option: ");

      switch(option){
        case 1 -> add();
        case 2 -> remove();
        case 3 -> get();
        case 4 -> is_running = false;
      }
    }
  }

  private void add(){
    header("Subscription", customer.getId() + "", ANSI.bold("Add"));

    List<Publication> customer_subscriptions = controller.getCustomerSubscriptions(customer);
    // The method returns an immutable list so a new ArrayList is created
    List<Publication> publications = new ArrayList<>(controller.getPublications(Publication.class));

    if(publications.size() == 0){
      print("No publication data available");
      pause();

      return;
    }

    publications.removeIf(e -> e instanceof Supplement supplement && (supplement.getMagazine() == null || customer_subscriptions.contains(e)));

    // This check is needed after removing unavailable publications since the list might be empty now.
    if(publications.size() == 0){
      print("No available publications to subscribe");
      pause();

      return;
    }

    displayTable(publications);
    print("");

    int publication_id = IO.get(Integer.class, "Select publication ID: ");

    Publication publication = publications
    .stream()
    .filter(e -> e.getId() == publication_id)
    .findFirst()
    .orElse(null);

    if(publication == null){
      print("", "Unable to find publication with ID " + publication_id);
      pause();
      
      return;
    }
    else if(publication instanceof Supplement){
      Supplement supplement = (Supplement) publication;

      if(customer_subscriptions.contains(supplement.getMagazine())){
        controller.subscribe(customer, publication);
        print("", "Subscription added successfully");
      }
      else{
        print("", "Subscription must contain " + supplement.getMagazine().getName());
      }
    }
    else{
      controller.subscribe(customer, publication);
      print("", "Subscription added successfully");
    }

    pause();
  }

  private void remove(){
    header("Subscription", customer.getId() + "", ANSI.bold("Remove"));

    List<Publication> customer_subscriptions = controller.getCustomerSubscriptions(customer);

    if(customer_subscriptions.size() == 0){
      print("No subscriptions available");
      pause();

      return;
    }

    displayTable(customer_subscriptions);
    print("");

    int publication_id = IO.get(Integer.class, "Select publication ID: ");
    Publication publication = customer_subscriptions
    .stream()
    .filter(e -> e.getId() == publication_id)
    .findFirst()
    .orElse(null);

    if(publication == null){
      print("", "Unable to find publication with ID " + publication_id);      
    }
    else{
      controller.unsubscribe(customer, publication);
      print("", "Subscription removed successfully");
    }

    pause();
  }

  private void get(){
    header("Subscription", customer.getId() + "", ANSI.bold("Get"));

    List<Publication> customer_subscriptions = controller.getCustomerSubscriptions(customer);

    if(customer_subscriptions.size() == 0){
      print("Customer does not have subscriptions available");
      pause();

      return;
    }

    displayTable(customer_subscriptions);
    pause();
  }

  private Customer getCustomer(){
    Customer customer = null;

    do{
      header(ANSI.bold("Subscription"));
      List<Customer> customers = controller.getCustomers(Customer.class);

      if(customers.size() == 0){
        print("No customer data available");
        pause();

        return null;
      }

      displayTable(customers);
      print("");

      int id = IO.get(Integer.class, "Enter Customer ID: ");

      customer = customers
      .stream()
      .filter(e -> e.getId() == id)
      .findFirst()
      .orElse(null);
    }
    while(customer == null);

    if(customer instanceof AssociateCustomer associate){
      if(associate.getPayer() == null){
        print("", "Associate customer must have a payer to manage subscriptions");
        pause();

        return null;
      }
    }

    return customer;
  }

  private void menu(){
    header("Subscription", ANSI.bold(customer.getId() + ""));

    print(
      "1. Add",
      "2. Remove",
      "3. Get",
      "4. Exit",
      ""
    );
  }
}
