package com.sadevio.patterns.command;

/**
 * Simple factory for the Command pattern receiver.
 */
public class TVRemote {
	
	/**
	 * Creates the default electronic device controlled by the remote.
	 *
	 * @return television receiver
	 */
	public static ElectronicDevice getDevice(){
		
		return new Television();
		
	}
	
}
