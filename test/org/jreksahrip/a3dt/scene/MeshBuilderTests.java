package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Vec3;

public final class MeshBuilderTests {
	private MeshBuilderTests() {}

	public static void run() {
		testQuad();
	}

	private static void testQuad() {
		Mesh mesh = new MeshBuilder()
			.addVertex(new Vec3(0f, 0f, 0f))
			.addVertex(new Vec3(1f, 0f, 0f))
			.addVertex(new Vec3(1f, 1f, 0f))
			.addVertex(new Vec3(0f, 1f, 0f))
			.addQuad(0, 1, 2, 3)
			.build();
		assertEquals("vertexCount", 4, mesh.vertexCount());
		assertEquals("triangleCount", 2, mesh.triangleCount());
		assertEquals("index0", 0, mesh.indices()[0]);
		assertEquals("index1", 1, mesh.indices()[1]);
		assertEquals("index2", 2, mesh.indices()[2]);
		assertEquals("index3", 0, mesh.indices()[3]);
		assertEquals("index4", 2, mesh.indices()[4]);
		assertEquals("index5", 3, mesh.indices()[5]);
	}

	private static void assertEquals(String name, int expected, int actual) {
		if (expected != actual) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual);
		}
	}
}
