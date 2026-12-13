package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Vec3;

public final class SceneNodeTests {
	private static final float EPSILON = 0.0001f;

	private SceneNodeTests() {}

	public static void run() {
		testWorldMatrix();
		testChildren();
	}

	private static void testWorldMatrix() {
		SceneNode parent = new SceneNode();
		parent.transform().position(new Vec3(10f, 0f, 0f));
		SceneNode child = new SceneNode();
		child.transform().position(new Vec3(0f, 5f, 0f));
		parent.add(child);
		Vec3 point = child.worldMatrix().transformPoint(new Vec3(0f, 0f, 0f));
		assertEquals("worldMatrix.point", new Vec3(10f, 5f, 0f), point);
	}

	private static void testChildren() {
		SceneNode parent = new SceneNode();
		SceneNode child = new SceneNode();
		parent.add(child);
		assertEquals("children.count", 1, parent.children().size());
		assertTrue("children.parent", child.parent() == parent);
		assertTrue("children.remove", parent.remove(child));
		assertEquals("children.removed", 0, parent.children().size());
	}

	private static void assertTrue(String name, boolean value) {
		if (!value) {
			throw new AssertionError(name + " | expected true");
		}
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
