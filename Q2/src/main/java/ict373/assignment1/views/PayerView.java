package ict373.assignment1.views;

import java.util.List;

import ict373.assignment1.controllers.PayerController;
import ict373.assignment1.models.customers.*;
import ict373.assignment1.utils.ANSI;
import ict373.assignment1.utils.IO;

/**
 * PayerView class for managing PayingCustomer and their AssociateCustomers.
 * 
 * @author nwnisworking
 * @date 26/1/2026
 * @filename PayerView.java
 */
public class PayerView extends View{
  private PayingCustomer payer = null;

  /**
   * The controller for this view.
   */
  private PayerController controller;

  /**
   * Set the controller for this view.
   * @param controller The PayerController instance.
   */
  public void setController(PayerController controller){
    this.controller = controller;
  }

  /**
   * Render the payer management interface.
   */
  public void render(){
    boolean is_running = true;
    payer = getPayer();

    if(payer == null) return;

    while(is_running){
      menu();
      
      int option = IO.get(Integer.class, "Select option: ");

      switch(option){
        case 1 -> add();
        case 2 -> remove();
        case 3 -> viewAssociates();
        case 4 -> is_running = false;
      }
    }
  }

  /**
   * Add an AssociateCustomer to the PayingCustomer.
   */
  private void add(){
    header("Customer", "Payer", payer.getId() + "", ANSI.bold("Add"));
    
    List<AssociateCustomer> associates = controller.getEmptyAssociates();

    if(associates.size() == 0){
      print("No available associates to add");
      pause();
      return;
    }

    displayTable(associates);
    print("");

    int id = IO.get(Integer.class, "Enter Associate Customer ID: ");
    Customer customer = controller.getCustomer(id);

    if(customer instanceof AssociateCustomer associate){
      payer.addAssociate(associate);

      print("", "Associate Customer added successfully!");
    }
    else{
      print("Customer with " + id + " is invalid");
    }

    pause();
  }

  /**
   * Remove an AssociateCustomer from the PayingCustomer.
   */
  private void remove(){
    header("Customer", "Payer", payer.getId() + "", ANSI.bold("Remove"));
    
    List<AssociateCustomer> associates = payer.getAssociates();

    if(associates.size() == 0){
      print("No associates assigned to this payer");
      pause();
      return;
    }
    
    displayTable(associates);
    print("");

    int id = IO.get(Integer.class, "Enter Associate Customer ID: ");
    Customer customer = controller.getCustomer(id);

    if(customer instanceof AssociateCustomer associate){
      payer.removeAssociate(associate);

      print("Associate Customer removed successfully!");
    }
    else{
      print("Customer with " + id + " is invalid");
    }

    pause();
  }

  /**
   * View all AssociateCustomers of the PayingCustomer.
   */
  private void viewAssociates(){
    header("Customer", "Payer", payer.getId() + "", ANSI.bold("View"));
    
    List<AssociateCustomer> associates = payer.getAssociates();

    if(associates.size() == 0){
      print("No associates assigned to this payer");
    }
    else{
      displayTable(associates);
    }

    pause();
  }

  /**
   * Prompt user to select a PayingCustomer as payer.
   * @return The selected PayingCustomer or null if none available.
   */
  private PayingCustomer getPayer(){
    PayingCustomer payer = null;
    do{
      header("Customer", ANSI.bold("Payer"));
      List<PayingCustomer> payers = controller.getCustomers(PayingCustomer.class);

      if(payers.size() == 0){
        print("No payer data available");
        pause();

        return null;
      }

      displayTable(payers);
      print("");

      int id = IO.get(Integer.class, "Enter Payer ID: ");

      payer = payers
      .stream()
      .filter(e -> e.getId() == id)
      .findFirst()
      .orElse(null);
    }
    while(payer == null);

    return payer;
  }
  
  /**
   * Display the payer menu.
   */
  private void menu(){
    header("Customer", "Payer", ANSI.bold(payer.getId() + ""));
    print(
      "1. Add",
      "2. Remove",
      "3. View",
      "4. Exit",
      ""
    );
  }
}
