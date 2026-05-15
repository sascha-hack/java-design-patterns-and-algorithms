package com.sadevio.patterns.mediator;

/**
 * Mediator interface for user-to-user text communication.
 */
public interface TextingMediator {
	
	  /**
	   * Sends a message from one user to all other registered users.
	   *
	   * @param message message body
	   * @param colleague sending user
	   */
	  public void sendMessage(String message, User colleague);
	  
	  /**
	   * Registers a user with the mediator.
	   *
	   * @param user user to add
	   */
	  void addUser(User user);
}
