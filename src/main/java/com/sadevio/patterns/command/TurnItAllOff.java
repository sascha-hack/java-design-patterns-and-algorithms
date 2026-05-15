package com.sadevio.patterns.command;

import java.util.List;

/**
 * Command that turns off a collection of devices.
 */
public class TurnItAllOff implements Command {
  List<ElectronicDevice> theDevices;
 
  /**
   * Creates the command.
   *
   * @param newDevices devices to control
   */
  public TurnItAllOff(List<ElectronicDevice> newDevices) {
	  theDevices = newDevices;
  }
 
  public void execute() {
 
    for (ElectronicDevice device : theDevices) {
      device.off();
    }
 
  }

  public void undo() {
	
	for (ElectronicDevice device : theDevices) {
	      device.on();
	    }
	
  }
}
