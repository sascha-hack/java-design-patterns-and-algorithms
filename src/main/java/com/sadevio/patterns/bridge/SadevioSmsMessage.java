package com.sadevio.patterns.bridge;

/**
 * Abstraction side of the Bridge pattern for SMS-style messages.
 */
public abstract class SadevioSmsMessage {
	protected SmsAPI smsAPI;

	/**
	 * Creates a message abstraction backed by a delivery implementation.
	 *
	 * @param smsAPI delivery implementation
	 */
	protected SadevioSmsMessage(SmsAPI smsAPI) {
		this.smsAPI = smsAPI;
	}

	/**
	 * Sends the message.
	 */
	public abstract void send();
}
