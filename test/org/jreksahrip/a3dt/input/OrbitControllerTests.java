package org.jreksahrip.a3dt.input;

import org.jreksahrip.a3dt.math.Vec3;
import org.jreksahrip.a3dt.scene.Camera;

public final class OrbitControllerTests {
	private static final float EPSILON = 0.001f;

	private OrbitControllerTests() {}

	public static void run() {
		testRoundTrip();
		testRotateKeepsDistance();
		testPitchClamp();
		testZoom();
		testTarget();
	}

	private static void testRoundTrip() {
		Camera camera = new Camera().eye(new Vec3(3f, 2.5f, 4f)).target(new Vec3(0f, 0f, 0f));
		OrbitController orbit = new OrbitController(camera);
		assertEquals("distance", new Vec3(3f, 2.5f, 4f).length(), orbit.distance());
		assertEquals("eye.x", 3f, camera.eye().x);
		assertEquals("eye.y", 2.5f, camera.eye().y);
		assertEquals("eye.z", 4f, camera.eye().z);
	}

	private static void testRotateKeepsDistance() {
		Camera camera = new Camera().eye(new Vec3(0f, 0f, 5f));
		OrbitController orbit = new OrbitController(camera);
		orbit.rotate(45f, 30f);
		float actual = camera.eye().sub(camera.target()).length();
		assertEquals("rotate.distance", 5f, actual);
	}

	private static void testPitchClamp() {
		Camera camera = new Camera().eye(new Vec3(0f, 0f, 5f));
		OrbitController orbit = new OrbitController(camera);
		orbit.rotate(0f, 1000f);
		assertEquals("pitch.max", 89f, orbit.pitchDegrees());
		orbit.rotate(0f, -1000f);
		assertEquals("pitch.min", -89f, orbit.pitchDegrees());
	}

	private static void testZoom() {
		Camera camera = new Camera().eye(new Vec3(0f, 0f, 5f));
		OrbitController orbit = new OrbitController(camera);
		orbit.zoom(2f);
		assertEquals("zoom.double", 10f, orbit.distance());
		assertEquals("zoom.eye", 10f, camera.eye().length());
		orbit.zoom(0.0001f);
		assertEquals("zoom.min", 0.5f, orbit.distance());
	}

	private static void testTarget() {
		Camera camera = new Camera().eye(new Vec3(0f, 0f, 5f));
		OrbitController orbit = new OrbitController(camera);
		orbit.target(new Vec3(1f, 2f, 3f));
		assertEquals("target.x", 1f, camera.target().x);
		assertEquals("target.y", 2f, camera.target().y);
		assertEquals("target.z", 3f, camera.target().z);
		assertEquals("target.distance", 5f, camera.eye().sub(camera.target()).length());
	}

	private static void assertEquals(String name, float expected, float actual) {
		if (Math.abs(expected - actual) > EPSILON) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual);
		}
	}
}
