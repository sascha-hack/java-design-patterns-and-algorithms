package com.sadevio.patterns.command;

/**
 * Invoker in the Command pattern example.
 */
public class DeviceButton{
	
	Command theCommand;
	
	/**
	 * Creates a button wired to a command.
	 *
	 * @param newCommand command executed by this button
	 */
	public DeviceButton(Command newCommand){
		
		theCommand = newCommand;
		
	}
	
	/**
	 * Executes the configured command.
	 */
	public void press(){
		
		theCommand.execute();
		
	}
	
	/**
	 * Runs the configured command's undo operation.
	 */
	public void pressUndo(){
		
		theCommand.undo();
		
	}
	
}
