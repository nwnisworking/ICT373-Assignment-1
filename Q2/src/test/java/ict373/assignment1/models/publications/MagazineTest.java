package ict373.assignment1.models.publications;

public class MagazineTest{
  /**
   * Test adding a supplement to a magazine.
   */
  public void testAddSupplement(){
    Magazine magazine = new Magazine();
    Supplement supplement = new Supplement();
    
    magazine.setCost(5);
    magazine.setId(0);
    magazine.setName("Science Monthly");
    
    supplement.setCost(2);
    supplement.setId(1);
    supplement.setName("Science Monthly - Special Edition");
    
    magazine.addSupplement(supplement);
    
    assert magazine.getSupplements().contains(supplement) : "Magazine should contain the added supplement";

    assert magazine.equals(supplement.getMagazine()) : "Supplement should reference the parent magazine";
  }

  /**
   * Test that adding the same supplement multiple times does not create duplicates.
   */
  public void testNoDuplicateSupplements(){
    Magazine magazine = new Magazine();
    Supplement supplement = new Supplement();
    
    magazine.setCost(5);
    magazine.setId(0);
    magazine.setName("Magazine Monthly");
    
    supplement.setCost(2);
    supplement.setId(1);
    supplement.setName("Magazine Monthly - Supplement");
    
    magazine.addSupplement(supplement);
    magazine.addSupplement(supplement); 
    
    assert magazine.getSupplements().size() == 1 : "Magazine should not contain duplicate supplements";
  }

  /**
   * Test that adding a null supplement does not throw an error and is ignored.
   */
  public void testIgnoreNullSupplement(){
    Magazine magazine = new Magazine();
    
    magazine.setCost(5);
    magazine.setId(0);
    magazine.setName("Tech Monthly");
    
    magazine.addSupplement(null);
    
    assert magazine.getSupplements().isEmpty() : "Magazine should not add null supplements";
  }

  /**
   * Test removing a supplement from a magazine.
   */
  public void testRemoveSupplement(){
    Magazine magazine = new Magazine();
    Supplement supplement = new Supplement();
    
    magazine.setCost(5);
    magazine.setId(0);
    magazine.setName("Health Monthly");
    
    supplement.setCost(2);
    supplement.setId(1);
    supplement.setName("Health Monthly - Wellness Edition");
    
    magazine.addSupplement(supplement);
    magazine.removeSupplement(supplement);
    
    assert !magazine.getSupplements().contains(supplement) : "Magazine should not contain the removed supplement";

    assert supplement.getMagazine() == null : "Supplement should no longer reference the parent magazine";
  }

  /**
   * Test removing all supplements from a magazine.
   */
  public void testRemoveAllSupplements(){
    Magazine magazine = new Magazine();
    Supplement supplement1 = new Supplement();
    Supplement supplement2 = new Supplement();
    
    magazine.setCost(5);
    magazine.setId(0);
    magazine.setName("Travel Monthly");
    
    supplement1.setCost(2);
    supplement1.setId(1);
    supplement1.setName("Travel Monthly - Europe Edition");
    
    supplement2.setCost(3);
    supplement2.setId(2);
    supplement2.setName("Travel Monthly - Asia Edition");
    
    magazine.addSupplement(supplement1);
    magazine.addSupplement(supplement2);
    
    magazine.removeAllSupplements();
    
    assert magazine.getSupplements().isEmpty() : "Magazine should have no supplements after removal";

    assert supplement1.getMagazine() == null : "Supplement1 should no longer reference the parent magazine";
    assert supplement2.getMagazine() == null : "Supplement2 should no longer reference the parent magazine";
  }
}