package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Vec3;
import org.jreksahrip.a3dt.math.Vec4;

public final class CameraTests {
	private static final float EPSILON = 0.0001f;

	private CameraTests() {}

	public static void run() {
		testView();
		testProjection();
	}

	private static void testView() {
		Camera camera = new Camera();
		Vec3 origin = camera.viewMatrix().transformPoint(new Vec3(0f, 0f, 0f));
		assertEquals("view.origin", new Vec3(0f, 0f, -5f), origin);
	}

	private static void testProjection() {
		Camera camera = new Camera().fovYDegrees(90f).near(1f).far(10f);
		Vec3 near = camera.projectionMatrix(1f).transform(new Vec4(0f, 0f, -1f, 1f)).perspectiveDivide();
		assertEquals("projection.near", new Vec3(0f, 0f, -1f), near);
		Vec3 far = camera.projectionMatrix(1f).transform(new Vec4(0f, 0f, -10f, 1f)).perspectiveDivide();
		assertEquals("projection.far", new Vec3(0f, 0f, 1f), far);
	}

	private static void assertEquals(String name, Vec3 expected, Vec3 actual) {
		assertEquals(name + ".x", expected.x, actual.x);
		assertEquals(name + ".y", expected.y, actual.y);
		assertEquals(name + ".z", expected.z, actual.z);
	}

	private static void assertEquals(String name, float expected, float actual) {
		if (Math.abs(expected - actual) > EPSILON) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual);
		}
	}
}
