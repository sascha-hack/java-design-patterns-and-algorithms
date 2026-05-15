package com.sadevio.patterns.bridge;

/**
 * Implemented by concrete SMS delivery providers in the Bridge pattern example.
 */
public interface SmsAPI {
	/**
	 * Sends a text message to the supplied recipient.
	 *
	 * @param phoneNumberTo recipient phone number
	 * @param message message body
	 */
	public void sendSmsMessage(String phoneNumberTo, String message);
}
