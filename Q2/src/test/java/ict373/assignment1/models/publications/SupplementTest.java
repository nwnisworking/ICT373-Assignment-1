package ict373.assignment1.models.publications;

public class SupplementTest{
  /**
   * Test adding a magazine to a supplement.
   */
  public void testSupplementAdd(){
    Magazine magazine = new Magazine();
    Supplement supplement = new Supplement();
    
    magazine.setCost(4);
    magazine.setId(0);
    magazine.setName("Time Magazine");
    
    supplement.setCost(2);
    supplement.setId(1);
    supplement.setName("Time Supplement");
    supplement.setMagazine(magazine);
    
    assert magazine.equals(supplement.getMagazine()) : "Supplement should reference the assigned magazine";
  }
  
  /**
   * Test changing the magazine of a supplement.
   */
  public void testChangeMagazine(){
    Magazine magazine1 = new Magazine();
    Magazine magazine2 = new Magazine();
    Supplement supplement = new Supplement();
    
    magazine1.setCost(4);
    magazine1.setId(0);
    magazine1.setName("Time Magazine");
    
    magazine2.setCost(2);
    magazine2.setId(1);
    magazine2.setName("Timeless Magazine");
    
    supplement.setCost(2);
    supplement.setId(2);
    supplement.setName("Time Supplement");
    
    supplement.setMagazine(magazine1);
    supplement.setMagazine(magazine2);
    
    assert magazine2.equals(supplement.getMagazine()) : "Supplement should update to the new magazine";
    
    assert magazine2.getSupplements().contains(supplement) : "Magazine2 should contain supplement";
    
    assert !magazine1.getSupplements().contains(supplement) : "Magazine1 should not contain supplement";
  }
  
  /**
   * Test setting the magazine of a supplement to null.
   */
  public void testNullMagazine(){
    Magazine magazine = new Magazine();
    Supplement supplement = new Supplement();
    
    magazine.setCost(4);
    magazine.setId(0);
    magazine.setName("Time Magazine");
    
    supplement.setCost(2);
    supplement.setId(2);
    supplement.setName("Time Supplement");
    
    supplement.setMagazine(magazine);
    supplement.setMagazine(null);
    
    assert supplement.getMagazine() == null : "Supplement should not have magazine as it is null";
  }
  
  /**
   * Test setting details of a supplement.
   */
  public void testSetSupplement(){
    Supplement supplement = new Supplement();
    
    supplement.setCost(2);
    supplement.setId(2);
    supplement.setName("Time");
    
    assert supplement.getCost() == 2 && supplement.getId() == 2 && "Time".equals(supplement.getName()) : "Unable to set details for supplement";
  }
}
