package com.sadevio.patterns.command;

/**
 * Command interface for executable and undoable actions.
 */
public interface Command {
	
	/**
	 * Performs the command.
	 */
	public void execute();
	
	/**
	 * Reverses the command when possible.
	 */
	public void undo();
	
}
