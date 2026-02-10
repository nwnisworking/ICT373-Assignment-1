package ict373.assignment1.models.customers;

public class AssociateCustomerTest{
  public void testRemovePayer(){
    PayingCustomer payer = new PayingCustomer();
    AssociateCustomer associate = new AssociateCustomer();

    payer.addAssociate(associate);
    associate.removePayer();

    assert !payer.getAssociates().contains(associate) : "Associate should be removed from the PayingCustomer";

    assert associate.getPayer() == null : "Associate's payer should be null after removal";
  }
}
