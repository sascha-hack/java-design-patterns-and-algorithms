package com.sadevio.patterns.command;

/**
 * Command that turns a device on.
 */
public class TurnTVOn implements Command {

	ElectronicDevice theDevice;
	
	/**
	 * Creates the command.
	 *
	 * @param newDevice receiver to control
	 */
	public TurnTVOn(ElectronicDevice newDevice){
		
		theDevice = newDevice;
		
	}
	
	public void execute() {
		
		theDevice.on();
		
	}

	public void undo() {
		
		theDevice.off();
		
	}
	
}
