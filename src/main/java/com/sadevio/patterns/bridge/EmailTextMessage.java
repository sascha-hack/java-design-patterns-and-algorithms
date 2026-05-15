package com.sadevio.patterns.bridge;

/**
 * Example SMS provider that represents sending messages through an email gateway.
 */
public class EmailTextMessage implements SmsAPI {
	@Override
	public void sendSmsMessage(String phoneNumberTo, String message) {
		System.out.println("EmailTextMessage send message " + message + ", to: " + phoneNumberTo);
	}
}
