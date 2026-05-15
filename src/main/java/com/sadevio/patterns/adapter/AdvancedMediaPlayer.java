package com.sadevio.patterns.adapter;

/**
 * Adaptee interface for media players that support specific advanced formats.
 */
public interface AdvancedMediaPlayer {	
	   /**
	    * Plays a VLC file.
	    *
	    * @param fileName file name to play
	    */
	   public void playVlc(String fileName);

	   /**
	    * Plays an MP4 file.
	    *
	    * @param fileName file name to play
	    */
	   public void playMp4(String fileName);
}
