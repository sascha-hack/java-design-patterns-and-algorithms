package com.sadevio.patterns.bridge;

/**
 * Message abstraction that delegates delivery to an injected {@link SmsAPI}.
 */
public class SmsMessage extends SadevioSmsMessage {
	private String message, phoneNumberTo;

	/**
	 * Creates an SMS message.
	 *
	 * @param message message body
	 * @param phoneNumberTo recipient phone number
	 * @param smsAPI delivery implementation
	 */
	public SmsMessage(String message, String phoneNumberTo, SmsAPI smsAPI) {
		super(smsAPI);
		this.message = message;
		this.phoneNumberTo = phoneNumberTo;
	}

	/**
	 * Sends this message using the configured delivery implementation.
	 */
	public void send() {
		smsAPI.sendSmsMessage(phoneNumberTo, message);
	}
}
