package com.sadevio.patterns.bridge;

/**
 * Example SMS provider that represents sending messages through Twilio.
 */
public class TwilioSmsSending implements SmsAPI {
	@Override
	public void sendSmsMessage(String phoneNumberTo, String message) {
		System.out.println("Twilio send message " + message + ", to: " + phoneNumberTo);
	}
}
