package com.sadevio.patterns.command;

/**
 * Receiver interface for electronic devices controlled by command objects.
 */
public interface ElectronicDevice {
	
	/**
	 * Turns the device on.
	 */
	public void on();
	
	/**
	 * Turns the device off.
	 */
	public void off();
	
	/**
	 * Increases the device volume.
	 */
	public void volumeUp();
	
	/**
	 * Decreases the device volume.
	 */
	public void volumeDown();

	/**
	 * Legacy misspelled alias kept for compatibility with older examples.
	 *
	 * @deprecated use {@link #volumeDown()}
	 */
	@Deprecated
	public void volumenDown();
	
}
