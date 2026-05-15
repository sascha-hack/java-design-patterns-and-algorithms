package com.sadevio.patterns.command;

/**
 * Command that raises a device's volume.
 */
public class TurnTVUp implements Command {

	ElectronicDevice theDevice;
	
	/**
	 * Creates the command.
	 *
	 * @param newDevice receiver to control
	 */
	public TurnTVUp(ElectronicDevice newDevice){
		
		theDevice = newDevice;
		
	}
	
	public void execute() {
		
		theDevice.volumeUp();
		
	}

	public void undo() {
		
		theDevice.volumeDown();
		
	}
	
}
