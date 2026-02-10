package ict373.assignment1.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ict373.assignment1.models.publications.*;
import ict373.assignment1.utils.EventListener;

/**
 * <strong>PublicationService class</strong>
 * 
 * <p>Service class for managing publications.</p>
 * 
 * @author nwnisworking
 * @date 25/1/2026
 * @filename PublicationService.java
 */
public class PublicationService extends EventListener<Publication>{
  /**
   * Unique identifier for publications which increments with each new publication added.
   */
  private int id = 0;

  /**
   * Map to store publications with their unique IDs, allowing for efficient retrieval of publication data.
   */
  private Map<Integer, Publication> publications = new HashMap<>();

  /**
   * Add a new publication to the service.
   * @param publication The publication to be added.
   */
  public void addPublication(Publication publication){
    publications.put(id, publication);
    publication.setId(id);

    id++;

    dispatch("add_publication", publication);
  }

  /**
   * Remove a publication from the service by their unique ID.
   * @param publication_id The unique ID of the publication to be removed.
   */
  public void removePublication(int publication_id){
    Publication publication = publications.get(publication_id);

    if(publication == null) return;

    dispatch("remove_publication", publication);

    if(publication instanceof Magazine){
      Magazine magazine = (Magazine) publication;
      magazine.removeAllSupplements();
    }
    else{
      Supplement supplement = (Supplement) publication;
      supplement.setMagazine(null);
    }

    publications.remove(publication_id);    
  }

  /**
   * Check if a publication exists by their unique ID.
   * @param publication_id The unique ID of the publication to check.
   * @return true if the publication exists, false otherwise.
   */
  public boolean containsPublication(int publication_id){
    return publications.containsKey(publication_id);
  }

  /**
   * Retrieve a publication by their unique ID.
   * @param publication_id The unique ID of the publication.
   * @return The Publication object if found, null otherwise.
   */
  public Publication getPublication(int publication_id){
    return publications.get(publication_id);
  }

  /**
   * Retrieve a list of publications of a specific type.
   * @param <T> The type of publication to retrieve.
   * @param type The class type of the publication.
   * @return A list of publications of the specified type.
   */
  public <T extends Publication> List<T> list(Class<T> type){
    return publications
    .values()
    .stream()
    .filter(type::isInstance)
    .map(type::cast)
    .toList();
  }
}
