package com.sadevio.patterns.singleton;

/**
 * Minimal lazy-loaded Singleton pattern example.
 */
public class ClassicSingleton {

	private static ClassicSingleton instance = null;

	protected ClassicSingleton() {
		// Exists only to defeat instantiation.
	}

	/**
	 * Returns the shared singleton instance, creating it on first use.
	 *
	 * @return shared {@link ClassicSingleton} instance
	 */
	public static ClassicSingleton getInstance() {
		if (instance == null) {
			instance = new ClassicSingleton();
		}
		return instance;
	}
}
