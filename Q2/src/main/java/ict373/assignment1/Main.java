package ict373.assignment1;

import ict373.assignment1.controllers.*;
import ict373.assignment1.models.Address;
import ict373.assignment1.models.customers.*;
import ict373.assignment1.models.payments.*;
import ict373.assignment1.models.publications.*;
import ict373.assignment1.services.*;
import ict373.assignment1.utils.ANSI;
import ict373.assignment1.utils.IO;
import ict373.assignment1.views.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Main class to start the application.
 * 
 * @author nwnisworking
 * @date 19/1/2026
 * @file Main.java
 */
public class Main{
  /**
   * Main method to launch the application.
   * @param args Command line arguments.
   * @throws InterruptedException If thread sleep is interrupted.
   */
  public static void main(String[] args) throws InterruptedException{
    // Service 
    CustomerService customer_service = new CustomerService();
    PublicationService publication_service = new PublicationService();
    SubscriptionService subscription_service = new SubscriptionService();

    // Views
    AdminView admin_view = new AdminView();
    CustomerView customer_view = new CustomerView();
    PublicationView publication_view = new PublicationView();
    PayerView payer_view = new PayerView();
    SubscriptionView subscription_view = new SubscriptionView();

    // Controllers
    AdminController admin_controller = new AdminController(admin_view, subscription_service, customer_service);
    CustomerController customer_controller = new CustomerController(customer_view, customer_service);
    PublicationController publication_controller = new PublicationController(publication_view, publication_service);
    PayerController payer_controller = new PayerController(payer_view, customer_service);
    SubscriptionController subscription_controller = new SubscriptionController(subscription_view, subscription_service, publication_service, customer_service);

    admin_controller.setController(customer_controller);
    admin_controller.setController(publication_controller);
    admin_controller.setController(subscription_controller);

    customer_controller.setController(payer_controller);

    if(IO.get(Boolean.class, "Load default details? (true/false): ")){
      IO.print("", ANSI.clearScreen());
      loadDetails(customer_service, subscription_service, publication_service);

      System.out.println("Default details loaded successfully!");
      
      Thread.sleep(2000);
    }

    customer_service.addListener("remove_customer", subscription_service::removeCustomer);
    publication_service.addListener("remove_publication", subscription_service::removePublication);

    admin_controller.start();
  }

  private static void loadDetails(CustomerService cs, SubscriptionService ss, PublicationService ps){
    PayingCustomer pc;
    AssociateCustomer ac;
    Magazine mag;
    Supplement sup;
    Address addr;
    DirectDebit dd;
    CreditCard cc;
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d/M/yyyy");

    /**
     * This magazine has two supplements associated with it. 
     */
    mag = new Magazine();
    mag.setName("Tech Today");
    mag.setCost(5);
    ps.addPublication(mag);

    sup = new Supplement();
    sup.setName("Gadget Weekly");
    sup.setCost(2);
    mag.addSupplement(sup);
    ps.addPublication(sup);

    sup = new Supplement();
    sup.setName("Cyber Security Monthly");
    sup.setCost(3);
    sup.setMagazine(mag);
    ps.addPublication(sup);

    /**
     * This magazine has no supplements associated with it.
     */
    mag = new Magazine();
    mag.setName("Health & Wellness");
    mag.setCost(4);
    ps.addPublication(mag);

    /**
     * This supplement has no magazine associated with it.
     */
    sup = new Supplement();
    sup.setName("Nutrition Guide");
    sup.setCost(2);
    ps.addPublication(sup);


    /**
     * Customer 1
     * 
     * This is a customer that SHOULD NOT have any subscriptions and associates.
     */
    pc = new PayingCustomer();
    
    dd = new DirectDebit();
    dd.setBankName("DBS");
    dd.setAccountNumber("123-456-789");

    addr = new Address();
    addr.setStreetName("Orchard");
    addr.setUnitNumber("#12-34");
    addr.setPostalCode(123121);
    addr.setBlockNumber(121);

    pc.setMethod(dd);
    pc.setName("Albert Koh");
    pc.setEmail("albert_koh@gmail.com");
    pc.setAddress(addr);

    cs.addCustomer(pc);

    /**
     * Customer 2
     * 
     * This is a customer that SHOULD NOT have subscriptions but associates.
     */
    pc = new PayingCustomer();
    
    cc = new CreditCard();
    cc.setCardNumber("1111-1234-1234");
    cc.setExpiryDate(LocalDate.parse("12/4/2029", formatter));

    addr = new Address();
    addr.setStreetName("Yio Chu Kang");
    addr.setUnitNumber("#04-12");
    addr.setPostalCode(567890);
    addr.setBlockNumber(890);

    pc.setMethod(dd); 
    pc.setName("Beth Tan");
    pc.setEmail("beth_tan@yahoo.com");
    pc.setAddress(addr);

    cs.addCustomer(pc);
    
    /**
     * Customer 3
     * 
     * This is a customer that is associated with Customer 2 and has subscriptions.
     */
    ac = new AssociateCustomer();
    ac.setName("Charlie Lim");
    ac.setEmail("charlie_lim@hotmail.com");
    
    addr = new Address();
    addr.setStreetName("Clementi");
    addr.setUnitNumber("#08-56");
    addr.setPostalCode(345678);
    addr.setBlockNumber(678);
    ac.setAddress(addr);

    cs.addCustomer(ac);
    pc.addAssociate(ac);
    
    ss.subscribe(ac, ps.getPublication(0));
    ss.subscribe(ac, ps.getPublication(1));
    
    /**
     * Customer 4
     * 
     * This is a customer that is associated with Customer 2 BUT does not have any subscriptions.
     */
    ac = new AssociateCustomer();
    ac.setName("Diana Ong");
    ac.setEmail("diana_ong@hotmail.com");

    addr = new Address();
    addr.setStreetName("Bukit Timah");
    addr.setUnitNumber("#10-90");
    addr.setPostalCode(876543);
    addr.setBlockNumber(543);
    ac.setAddress(addr);

    cs.addCustomer(ac);
    pc.addAssociate(ac);

    /**
     * Customer 5
     * 
     * This is a customer that is NOT associated with any payer.
     */

    ac = new AssociateCustomer();
    ac.setName("Ethan Goh");
    ac.setEmail("ethan_goh@gmail.com");

    addr = new Address();
    addr.setStreetName("Ang Mo Kio");
    addr.setUnitNumber("#03-21");
    addr.setPostalCode(112233);
    addr.setBlockNumber(334);
    ac.setAddress(addr);

    cs.addCustomer(ac);

    /**
     * Customer 6
     * 
     * This is a customer that SHOULD have subscriptions but no associates.
     */
    pc = new PayingCustomer();
    dd = new DirectDebit();
    dd.setBankName("OCBC");
    dd.setAccountNumber("987-654-321");

    addr = new Address();
    addr.setStreetName("Tampines");
    addr.setUnitNumber("#11-22");
    addr.setPostalCode(445566);
    addr.setBlockNumber(223);
    pc.setAddress(addr);

    pc.setMethod(dd);
    pc.setName("Fiona Lee");
    pc.setEmail("fiona_lee@gmail.com");

    cs.addCustomer(pc);
    ss.subscribe(pc, ps.getPublication(0));
    ss.subscribe(pc, ps.getPublication(2));
    ss.subscribe(pc, ps.getPublication(3));
    ss.subscribe(pc, ps.getPublication(0));
  }
}