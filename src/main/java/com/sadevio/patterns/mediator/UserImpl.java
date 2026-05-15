package com.sadevio.patterns.mediator;

/**
 * Concrete mediator user that prints sent and received messages to the console.
 */
public class UserImpl extends User {

	public UserImpl(TextingMediator med, String name) {
		super(med, name);
	}

	@Override
	public void send(String msg){
		System.out.println(this.name+": Sending Message="+msg);
		mediator.sendMessage(msg, this);
	}
	@Override
	public void receive(String msg) {
		System.out.println(this.name+": Received Message:"+msg);
	}

}
