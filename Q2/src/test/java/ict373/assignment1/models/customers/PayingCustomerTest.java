package ict373.assignment1.models.customers;

public class PayingCustomerTest{
  /**
   * Test adding an AssociateCustomer to a PayingCustomer.
   */
  public void testAddAssociate(){
    PayingCustomer payer = new PayingCustomer();
    AssociateCustomer associate = new AssociateCustomer();

    payer.addAssociate(associate);

    assert payer.getAssociates().size() == 1 : "Associate should be added to the PayingCustomer";

    assert payer.getAssociates().contains(associate) : "PayingCustomer should contain the added AssociateCustomer";

    assert payer.equals(associate.getPayer()) : "AssociateCustomer's payer should be set to the PayingCustomer";
  }

  /**
   * Test preventing an AssociateCustomer from being added to multiple PayingCustomers.
   */
  public void testPreventAssociateWithExistingPayer(){
    PayingCustomer payer1 = new PayingCustomer();
    PayingCustomer payer2 = new PayingCustomer();
    AssociateCustomer associate = new AssociateCustomer();

    payer1.addAssociate(associate);
    payer2.addAssociate(associate); // This should not add the associate again.

    assert payer1.getAssociates().contains(associate) : "Associate should be added to the first PayingCustomer";

    assert !payer2.getAssociates().contains(associate) : "Second PayingCustomer should not have the AssociateCustomer added";

    assert payer1.equals(associate.getPayer()) : "AssociateCustomer's payer should remain as the first PayingCustomer";
  }

  /**
   * Test removing an AssociateCustomer from a PayingCustomer.
   */
  public void testRemoveAssociate(){
    PayingCustomer payer = new PayingCustomer();
    AssociateCustomer associate = new AssociateCustomer();

    payer.addAssociate(associate);
    payer.removeAssociate(associate);

    assert payer.getAssociates().isEmpty() : "Associate should be removed from payer";

    assert associate.getPayer() == null : "Associate payer should be cleared";
  }

  /**
   * Test removing all AssociateCustomers from a PayingCustomer.
   */
  public void testRemoveAllAssociates(){
    PayingCustomer payer = new PayingCustomer();
    AssociateCustomer associate1 = new AssociateCustomer();
    AssociateCustomer associate2 = new AssociateCustomer();

    payer.addAssociate(associate1);
    payer.addAssociate(associate2);

    payer.removeAllAssociates();

    assert payer.getAssociates().isEmpty() : "All associates should be removed from payer";

    assert associate1.getPayer() == null : "First associate's payer should be cleared";

    assert associate2.getPayer() == null : "Second associate's payer should be cleared";
  }
}