package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Vec3;

public final class MeshBuilderTests {
	private static final float EPSILON = 0.0001f;

	private MeshBuilderTests() {}

	public static void run() {
		testQuad();
		testQuadVertices();
		testTriangleVertices();
		testPlane();
		testLine();
		testCube();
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

	private static void testQuadVertices() {
		Mesh mesh = new MeshBuilder()
			.addQuad(
				new Vec3(0f, 0f, 0f),
				new Vec3(1f, 0f, 0f),
				new Vec3(1f, 1f, 0f),
				new Vec3(0f, 1f, 0f)
			)
			.build();
		assertEquals("quadVertices.vertexCount", 4, mesh.vertexCount());
		assertEquals("quadVertices.triangleCount", 2, mesh.triangleCount());
		assertEquals("quadVertices.vertex0", new Vec3(0f, 0f, 0f), mesh.vertex(0));
		assertEquals("quadVertices.vertex3", new Vec3(0f, 1f, 0f), mesh.vertex(3));
	}

	private static void testTriangleVertices() {
		Mesh mesh = new MeshBuilder()
			.addTriangle(new Vec3(0f, 0f, 0f), new Vec3(1f, 0f, 0f), new Vec3(0f, 1f, 0f))
			.build();
		assertEquals("triangleVertices.vertexCount", 3, mesh.vertexCount());
		assertEquals("triangleVertices.triangleCount", 1, mesh.triangleCount());
	}

	private static void testPlane() {
		Mesh mesh = new MeshBuilder().addPlane(2f, 4f).build();
		assertEquals("plane.vertexCount", 4, mesh.vertexCount());
		assertEquals("plane.triangleCount", 2, mesh.triangleCount());
		assertEquals("plane.normal", new Vec3(0f, 1f, 0f), triangleNormal(mesh, 0));
	}

	private static void testLine() {
		Lines lines = new MeshBuilder()
			.addLine(new Vec3(0f, 0f, 0f), new Vec3(1f, 2f, 3f))
			.buildLines();
		assertEquals("line.vertexCount", 2, lines.vertexCount());
		assertEquals("line.segmentCount", 1, lines.segmentCount());
		assertEquals("line.index0", 0, lines.indices()[0]);
		assertEquals("line.index1", 1, lines.indices()[1]);
		assertEquals("line.vertex1", new Vec3(1f, 2f, 3f), lines.vertex(1));
	}

	private static void testCube() {
		float h = 0.5f;
		Mesh mesh = new MeshBuilder()
			.addVertex(new Vec3(-h, -h, -h))
			.addVertex(new Vec3(h, -h, -h))
			.addVertex(new Vec3(h, h, -h))
			.addVertex(new Vec3(-h, h, -h))
			.addVertex(new Vec3(-h, -h, h))
			.addVertex(new Vec3(h, -h, h))
			.addVertex(new Vec3(h, h, h))
			.addVertex(new Vec3(-h, h, h))
			.addQuad(4, 5, 6, 7)
			.addQuad(1, 0, 3, 2)
			.addQuad(5, 1, 2, 6)
			.addQuad(0, 4, 7, 3)
			.addQuad(7, 6, 2, 3)
			.addQuad(0, 1, 5, 4)
			.build();
		assertEquals("cube.vertexCount", 8, mesh.vertexCount());
		assertEquals("cube.triangleCount", 12, mesh.triangleCount());
		assertEquals("cube.indices", 36, mesh.indices().length);
		assertEquals("cube.frontNormal", new Vec3(0f, 0f, 1f), triangleNormal(mesh, 0));
	}

	private static Vec3 triangleNormal(Mesh mesh, int triangle) {
		int base = triangle * 3;
		Vec3 a = mesh.vertex(mesh.indices()[base]);
		Vec3 b = mesh.vertex(mesh.indices()[base + 1]);
		Vec3 c = mesh.vertex(mesh.indices()[base + 2]);
		return b.sub(a).cross(c.sub(a)).normalize();
	}

	private static void assertEquals(String name, Vec3 expected, Vec3 actual) {
		assertEquals(name + ".x", expected.x, actual.x);
		assertEquals(name + ".y", expected.y, actual.y);
		assertEquals(name + ".z", expected.z, actual.z);
	}

	private static void assertEquals(String name, int expected, int actual) {
		if (expected != actual) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual);
		}
	}

	private static void assertEquals(String name, float expected, float actual) {
		if (Math.abs(expected - actual) > EPSILON) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual);
		}
	}
}
