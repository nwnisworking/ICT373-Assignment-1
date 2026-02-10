package ict373.assignment1.utils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Consumer;

/**
 * <strong>EventListener class</strong>
 * <p>Generic event listener utility to manage event subscriptions and dispatching.</p>
 * 
 * <p>Assumptions: </p>
 * <p> - Events are identified by a string name.</p>
 * <p> - Listeners are functions that accept data of type T.</p>
 * <p> - Multiple listeners can be registered for the same event.</p>
 * 
 * @author nwnisworking
 * @date 25/1/2026
 * @filename EventListener.java
 */
public class EventListener<T>{
  /** 
   * Map of event names to their respective listeners.
   */
  private HashMap<String, ArrayList<Consumer<T>>> listeners = new HashMap<>();

  /**
   * Add a listener for a specific event.
   * @param event The name of the event.
   * @param listener The listener function to be added.
   */
  public void addListener(String event, Consumer<T> listener){
    listeners
    .computeIfAbsent(event, e -> new ArrayList<>())
    .add(listener);
  }

  /**
   * Dispatch an event to all its listeners with the provided data.
   * @param event The name of the event.
   * @param data The data to be passed to the listeners.
   */
  public void dispatch(String event, T data){
    if(listeners.containsKey(event)){
      for(Consumer<T> listener : listeners.get(event)){
        listener.accept(data);
      }
    }
  }
}
