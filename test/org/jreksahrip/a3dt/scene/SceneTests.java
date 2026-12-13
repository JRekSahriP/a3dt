package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Vec3;

public final class SceneTests {
	private SceneTests() {}

	public static void run() {
		TransformTests.run();
		MeshTests.run();
		MeshBuilderTests.run();
		LinesTests.run();
		CameraTests.run();
		SceneNodeTests.run();
		testScene();
	}

	private static void testScene() {
		Scene scene = new Scene();
		scene.add(new SceneNode());
		assertEquals("scene.children", 1, scene.root().children().size());
		scene.addLight(Light.directional(new Vec3(0f, -1f, 0f), new Vec3(1f, 1f, 1f), 1f));
		assertEquals("scene.lights", 1, scene.lights().size());
		assertEquals("scene.background", 0xFF000000, scene.background());
		scene.background(0xFF102030);
		assertEquals("scene.background.set", 0xFF102030, scene.background());
	}

	private static void assertEquals(String name, int expected, int actual) {
		if (expected != actual) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual);
		}
	}
}
