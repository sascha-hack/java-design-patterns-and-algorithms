package com.sadevio.patterns.mediator;

/**
 * Base colleague class used by the Mediator pattern example.
 */
public abstract class User {
	protected TextingMediator mediator;
	protected String name;
	
	/**
	 * Creates a user connected to a mediator.
	 *
	 * @param med mediator used for communication
	 * @param name display name
	 */
	public User(TextingMediator med, String name){
		this.mediator=med;
		this.name=name;
	}
	
	/**
	 * Sends a message through the mediator.
	 *
	 * @param msg message body
	 */
	public abstract void send(String msg);
	
	/**
	 * Receives a message from the mediator.
	 *
	 * @param msg message body
	 */
	public abstract void receive(String msg);
}
