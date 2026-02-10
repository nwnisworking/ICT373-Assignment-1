package ict373.assignment1.controllers;

import java.util.List;

import ict373.assignment1.models.publications.Publication;
import ict373.assignment1.services.PublicationService;
import ict373.assignment1.views.PublicationView;

/**
 * <strong>PublicationController class</strong>
 * 
 * <p>The publication controller is responsible for managing publication-related operations. </p>
 * @author nwnisworking
 * @date 28/1/2026
 * @filename PublicationController.java
 */
public class PublicationController implements Controller{
  /**
   * The publication view associated with this controller.
   */
  private PublicationView view;

  /**
   * The publication service for managing publication data.
   */
  private PublicationService service;

  /**
   * Constructor for PublicationController.
   * @param publication_view The publication view associated with this controller.
   * @param publication_service The publication service for managing publication data.
   */
  public PublicationController(PublicationView publication_view, PublicationService publication_service){
    view = publication_view;
    service = publication_service;

    view.setController(this);
  }

  /**
   * Add a new publication.
   * @param publication The publication to be added.
   */
  public void addPublication(Publication publication){
    service.addPublication(publication);
  }

  /**
   * Remove a publication by ID.
   * @param publication_id The ID of the publication to be removed.
   */
  public void removePublication(int publication_id){
    service.removePublication(publication_id);
  }

  /**
   * Check if a publication exists by ID.
   * @param publication_id The ID of the publication.
   * @return true if the publication exists, false otherwise.
   */
  public boolean containsPublication(int publication_id){
    return service.containsPublication(publication_id);
  }

  /**
   * Get a publication by ID.
   * @param publication_id The ID of the publication.
   * @return The publication instance.
   */
  public Publication getPublication(int publication_id){
    return service.getPublication(publication_id);
  }

  /**
   * Get a list of publications of a specific type.
   * @param <T> The type of the publication.
   * @param type The class type of the publication.
   * @return A list of publications of the specified type.
   */
  public <T extends Publication> List<T> getPublications(Class<T> type){
    return service.list(type);
  }

  /**
   * Start the publication controller by rendering the view.
   */
  @Override
  public void start(){
    view.render();
  }
}
