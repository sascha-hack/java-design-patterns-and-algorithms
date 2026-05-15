package com.sadevio.patterns.command;

/**
 * Command that turns a device off.
 */
public class TurnTVOff implements Command {

	ElectronicDevice theDevice;
	
	/**
	 * Creates the command.
	 *
	 * @param newDevice receiver to control
	 */
	public TurnTVOff(ElectronicDevice newDevice){
		
		theDevice = newDevice;
		
	}
	
	public void execute() {
		
		theDevice.off();
		
	}

	// Used if you want to allow for undo
	// Do the opposite of execute()
	
	public void undo() {
		
		theDevice.on();
		
	}
	
}
