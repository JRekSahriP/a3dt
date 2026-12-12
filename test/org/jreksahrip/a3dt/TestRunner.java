package org.jreksahrip.a3dt;

import org.jreksahrip.a3dt.math.MathTests;

public class TestRunner {
	public static void main(String[] args) {
		try {
			MathTests.run();
			System.out.println("Ok");
		} catch (AssertionError error) {
			System.err.println("FAILED: " + error.getMessage());
			for (StackTraceElement element : error.getStackTrace()) {
				System.err.println("  at " + element);
			}
			System.exit(1);
		}
	}
}
