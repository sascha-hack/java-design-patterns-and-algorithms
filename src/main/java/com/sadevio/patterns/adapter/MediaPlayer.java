package com.sadevio.patterns.adapter;

/**
 * Target interface used by the Adapter pattern client.
 */
public interface MediaPlayer {
	   /**
	    * Plays a media file.
	    *
	    * @param audioType media type, such as {@code mp3}, {@code mp4}, or {@code vlc}
	    * @param fileName file name to play
	    */
	   public void play(String audioType, String fileName);
	}
