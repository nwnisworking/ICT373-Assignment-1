package ict373.assignment1.views;

import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import ict373.assignment1.controllers.*;
import ict373.assignment1.models.customers.*;
import ict373.assignment1.models.publications.Publication;
import ict373.assignment1.utils.IO;

/**
 * AdminView class for rendering the admin interface.
 * 
 * @author nwnisworking
 * @date 19/1/2026
 * @filename AdminView.java
 */
public class AdminView extends View{
  /**
   * The admin controller associated with this view.
   */
  private AdminController controller;

  /**
   * Set the admin controller for this view.
   * @param controller The admin controller to be set.
   */
  public void setController(AdminController controller){
    this.controller = controller;
  }
  
  /**
   * Render the admin interface.
   */
  public void render(){
    boolean is_running = true;

    while(is_running){
      menu();

      int option = IO.get(Integer.class, "Select Page: ");

      switch(option){
        case 1 -> controller.getController(CustomerController.class).start();
        case 2 -> controller.getController(PublicationController.class).start();
        case 3 -> controller.getController(SubscriptionController.class).start();
        case 4 -> weeklyEmail();
        case 5 -> monthlyEmail();
        case 6 -> is_running = false;
      }
    }
  }


  /**
   * Get an email for weekly subscriptions and the supplements customers subcribed to.
   */
  private void weeklyEmail(){
    ArrayList<Customer> customers = controller.getCustomersWithSubscription();

    for(Customer customer : customers){
      ArrayList<Publication> publications = controller.getSubscriptions(customer);
      
      if(publications.isEmpty()) continue;

      clearScreen();
      print(
        "To: " + customer.getEmail(),
        "Subject: Your Weekly Subscription Update",
        "",
        "Dear " + customer.getName() + ",",
        ""
      );

      print("Here are your subscribed publications for this week:");

      for(Publication publication : publications){
        print("- " + publication.getName());
      }

      pause();
    }
  }

  /**
   * Get an email for monthly subscriptions and their costs.
   */
  private void monthlyEmail(){
    LocalDate current_date = LocalDate
    .now()
    .with(TemporalAdjusters.lastDayOfMonth());

    int weeks_in_month = (int) Math.ceil(current_date.getDayOfMonth() / 7.0);

    List<PayingCustomer> customers = controller.getPayingCustomers();

    for(PayingCustomer paying_customer : customers){
      ArrayList<Publication> publications = controller.getSubscriptions(paying_customer);
      double total_cost = 0;

      clearScreen();
      print(
        "To: " + paying_customer.getEmail(),
        "Subject: Your Monthly Subscription Update",
        "",
        "Dear " + paying_customer.getName() + ",",
        "",
        "This is your monthly subscription summary for " + current_date.getMonth() + ":"
      );

      if(publications.isEmpty()){
        print("", "You have no active subscriptions this month.");
      }
      else{
        total_cost += printAndGetPublicationCosts(publications) * weeks_in_month;
      }

      for(AssociateCustomer associate : paying_customer.getAssociates()){
        publications = controller.getSubscriptions(associate);

        if(publications.isEmpty()) continue;

        print(
          "",
          "Subscriptions for Associate Customer: " + associate.getName()
        );

        total_cost += printAndGetPublicationCosts(publications) * weeks_in_month;
      }

      print("", String.format( "Total Monthly Cost (%d weeks): $%.2f", weeks_in_month, total_cost));
      pause();
    }
  }

  /**
   * Print publication costs and return the total cost.
   * @param publications The list of publications.
   * @return The total cost of the publications.
   */
  private double printAndGetPublicationCosts(ArrayList<Publication> publications){
    HashMap<Publication, Double> publication_costs = new HashMap<>();
    HashMap<Publication, Integer> publication_counts = new HashMap<>();
    double total_cost = 0;

    for(Publication publication : publications){
      publication_costs.merge(publication, publication.getCost(), Double::sum);
      publication_counts.merge(publication, 1, Integer::sum);
    }

    for(Publication publication : publication_costs.keySet()){
      double cost = publication_costs.get(publication);
      total_cost += cost;

      print(
        String.format("%d %s: $%.2f", publication_counts.get(publication), publication.getName(), cost)
      );
    }

    return total_cost;
  }

  /**
   * Display the admin menu.
   */
  private void menu(){
    header("");
    IO.println(
      "1. Customer",
      "2. Publication",
      "3. Subscription",
      "4. Weekly Email",
      "5. Monthly Email",
      "6. Exit",
      ""
    );
  }
}
