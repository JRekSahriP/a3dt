package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Vec3;

public final class TransformTests {
	private static final float EPSILON = 0.0001f;

	private TransformTests() {}

	public static void run() {
		testDefault();
		testTranslation();
		testScale();
		testRotationOrder();
	}

	private static void testDefault() {
		Vec3 point = new Transform().matrix().transformPoint(new Vec3(2f, 3f, 4f));
		assertEquals("default.point", new Vec3(2f, 3f, 4f), point);
	}

	private static void testTranslation() {
		Transform transform = new Transform().position(new Vec3(1f, 2f, 3f));
		Vec3 point = transform.matrix().transformPoint(new Vec3(0f, 0f, 0f));
		assertEquals("translation.point", new Vec3(1f, 2f, 3f), point);
	}

	private static void testScale() {
		Transform transform = new Transform().scale(new Vec3(2f, 2f, 2f));
		Vec3 point = transform.matrix().transformPoint(new Vec3(1f, 1f, 1f));
		assertEquals("scale.point", new Vec3(2f, 2f, 2f), point);
	}

	private static void testRotationOrder() {
		Transform transform = new Transform().rotation(new Vec3(90f, 90f, 0f));
		Vec3 point = transform.matrix().transformPoint(new Vec3(0f, 1f, 0f));
		assertEquals("rotation.order", new Vec3(1f, 0f, 0f), point);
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
