package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Vec3;

public final class LinesTests {
	private static final float EPSILON = 0.0001f;

	private LinesTests() {}

	public static void run() {
		testValid();
		testPositionsLength();
		testIndicesLength();
		testIndexOutOfRange();
	}

	private static void testValid() {
		Lines lines = new Lines(
			new float[] { 0f, 0f, 0f, 1f, 2f, 3f },
			new int[] { 0, 1 }
		);
		assertEquals("vertexCount", 2, lines.vertexCount());
		assertEquals("segmentCount", 1, lines.segmentCount());
		assertEquals("vertex", new Vec3(1f, 2f, 3f), lines.vertex(1));
	}

	private static void testPositionsLength() {
		assertThrows("positions", () -> new Lines(new float[] { 0f, 0f }, new int[] {}));
	}

	private static void testIndicesLength() {
		assertThrows("indices", () -> new Lines(new float[] { 0f, 0f, 0f }, new int[] { 0 }));
	}

	private static void testIndexOutOfRange() {
		assertThrows("range", () -> new Lines(new float[] { 0f, 0f, 0f }, new int[] { 0, 1 }));
	}

	private static void assertThrows(String name, Runnable runnable) {
		try {
			runnable.run();
		} catch (IllegalArgumentException expected) {
			return;
		}
		throw new AssertionError(name + " | expected IllegalArgumentException");
	}

	private static void assertEquals(String name, int expected, int actual) {
		if (expected != actual) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual);
		}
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
