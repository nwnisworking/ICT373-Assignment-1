package ict373.assignment1.views;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import ict373.assignment1.controllers.PublicationController;
import ict373.assignment1.models.publications.*;
import ict373.assignment1.utils.ANSI;
import ict373.assignment1.utils.IO;

public class PublicationView extends View{
  private PublicationController controller;

  public void setController(PublicationController controller){
    this.controller = controller;
  }
  
  public void render(){
    boolean is_running = true;

    while(is_running){
      menu();

      int option = IO.get(Integer.class, "Select option: ");

      switch(option){
        case 1 -> add();
        case 2 -> remove();
        case 3 -> get();
        case 4 -> attach();
        case 5 -> is_running = false;
        default -> IO.print("", ANSI.up(1), ANSI.ERASE_CURSOR_TO_LINE);
      }
    }
  }

  private void add(){
    header("Publication", ANSI.bold("Add"));

    Publication publication = getPublicationInfo();

    controller.addPublication(publication);

    print("", publication.getClass().getSimpleName() + " publication " + publication.getName() + " added");
    pause();
  }

  private void remove(){
    header("Publication", ANSI.bold("Remove"));

    List<Publication> publications =  controller.getPublications(Publication.class);

    if(publications.size() == 0){
      print("No publication data available");
      pause();

      return;
    }

    displayTable(publications);

    int id = IO.get(Integer.class, "Select ID to remove: ");

    if(controller.containsPublication(id)){
      controller.removePublication(id);
      print("", "Publication successfully deleted");
    }
    else{
      print("", "Unable to find publication with ID " + id);
    }

    pause();
  }

  private void get(){
    header("Publication", ANSI.bold("Get"));

    List<Publication> publications = controller.getPublications(Publication.class);

    if(publications.size() == 0){
      print("No publication data available");
      pause();

      return;
    }

    displayTable(publications);

    int id = IO.get(Integer.class, "Select ID to view: ");
    Publication publication = controller.getPublication(id);

    header("Publication", ANSI.bold("Get"));

    if(publication == null){
      print("Unable to find publication with ID " + id);
    }
    else{
      print(publication + "");

      if(publication instanceof Magazine magazine){
        pause();
        header("Publication", ANSI.bold("Get"));

        List<Supplement> supplements = magazine.getSupplements();

        if(supplements.size() > 0){
          print( "---- Supplements ----");
          displayTable(supplements);
        }
        else{
          print("No supplements attached to this magazine");
        }
      }
    }

    pause();
  }

  private void attach(){
    header("Publication", ANSI.bold("Attach"));
    List<Publication> publications = controller.getPublications(Publication.class);
    List<Magazine> magazines = new ArrayList<>();
    List<Supplement> supplements = new ArrayList<>();

    for(Publication publication : publications){
      if(publication instanceof Magazine magazine){
        magazines.add(magazine);
      }
      else if(publication instanceof Supplement supplement){
        supplements.add(supplement);
      }
    }

    if(magazines.size() == 0){
      print("No magazine data available");
      pause();

      return;
    }

    if(supplements.size() == 0){
      print("No supplement data available");
      pause();

      return;
    }

    displayTable(magazines);
    print("");

    int magazine_id = IO.get(Integer.class, "Select Magazine ID: ");

    Optional<Magazine> magazine = magazines
    .stream()
    .filter(e -> e.getId() == magazine_id)
    .findFirst();

    header("Publication", ANSI.bold("Attach"));

    if(magazine.isEmpty()){
      print("ID " + magazine_id + " is not a valid Magazine");
      pause();

      return;
    }

    supplements.removeIf(e -> magazine.get().equals(e.getMagazine()) || e.getMagazine() != null);

    if(supplements.size() == 0){
      print("No available supplements to attach to Magazine " + magazine.get().getName());
      pause();

      return;
    }

    displayTable(supplements);
    print("");

    int supplement_id = IO.get(Integer.class, "Select Supplement ID: ");

    Optional<Supplement> supplement = supplements
    .stream()
    .filter(e -> e.getId() == supplement_id)
    .findFirst();

    header("Publication", ANSI.bold("Attach"));

    if(supplement.isEmpty()){
      print("ID " + supplement_id + " is not a valid Supplement");
      pause();

      return;
    }

    magazine.get().addSupplement(supplement.get());

    print("Supplement " + supplement.get().getName() + " attached to Magazine " + magazine.get().getName());
    pause();
  }

  private Publication getPublicationInfo(){
    Publication publication;
    char publication_type = expect(
      Character.class, 
      "Is this a magazine (1/Y = Yes, 0/N = No): ", 
      'N', 'n', '0', 'y', 'Y', '1'
    );

    if(publication_type == 'Y' || publication_type == 'y' || publication_type == '1'){
      publication = new Magazine();
    }
    else{
      publication = new Supplement();
    }

    IO.println("", "-------- Publication Information --------");

    publication.setName(IO.get(String.class, "Name: "));
    publication.setCost(IO.get(Double.class, "Cost: "));

    return publication;
  }

  private void menu(){
    header(ANSI.bold("Publication"));
    print(
      "1. Add",
      "2. Remove",
      "3. Get",
      "4. Attach Supplement", 
      "5. Exit",
      ""
    );
  }
}
