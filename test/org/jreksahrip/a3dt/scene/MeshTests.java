package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Vec3;

public final class MeshTests {
	private static final float EPSILON = 0.0001f;

	private MeshTests() {}

	public static void run() {
		testValidMesh();
		testPositionsLength();
		testIndicesLength();
		testIndexOutOfRange();
	}

	private static void testValidMesh() {
		Mesh mesh = new Mesh(
			new float[] { 0f, 0f, 0f, 1f, 0f, 0f, 0f, 1f, 0f },
			new int[] { 0, 1, 2 }
		);
		assertEquals("vertexCount", 3, mesh.vertexCount());
		assertEquals("triangleCount", 1, mesh.triangleCount());
		assertEquals("vertex", new Vec3(1f, 0f, 0f), mesh.vertex(1));
	}

	private static void testPositionsLength() {
		assertThrows("positions", () -> new Mesh(new float[] { 0f, 0f }, new int[] {}));
	}

	private static void testIndicesLength() {
		assertThrows("indices", () -> new Mesh(new float[] { 0f, 0f, 0f }, new int[] { 0, 1 }));
	}

	private static void testIndexOutOfRange() {
		assertThrows("range", () -> new Mesh(new float[] { 0f, 0f, 0f }, new int[] { 0, 1, 2 }));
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
