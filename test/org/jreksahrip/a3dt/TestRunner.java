package org.jreksahrip.a3dt;

import org.jreksahrip.a3dt.input.OrbitControllerTests;
import org.jreksahrip.a3dt.math.MathTests;
import org.jreksahrip.a3dt.render.RenderTests;
import org.jreksahrip.a3dt.scene.SceneTests;
import org.jreksahrip.a3dt.swing.Scene3DPanelTests;

public class TestRunner {
	public static void main(String[] args) {
		try {
			MathTests.run();
			SceneTests.run();
			RenderTests.run();
			OrbitControllerTests.run();
			Scene3DPanelTests.run();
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
