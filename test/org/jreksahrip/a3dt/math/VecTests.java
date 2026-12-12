package org.jreksahrip.a3dt.math;

public final class VecTests {
	private static final float EPSILON = 0.0001f;

	private VecTests() {}

	public static void run() {
		testVec2();
		testVec3();
		testVec4();
	}

	private static void testVec2() {
		Vec2 a = new Vec2(1f, 2f);
		Vec2 b = new Vec2(4f, 6f);

		Vec2 sum = a.add(b);
		assertEquals("Vec2.add.x", 5f, sum.x);
		assertEquals("Vec2.add.y", 8f, sum.y);

		Vec2 diff = b.sub(a);
		assertEquals("Vec2.sub.x", 3f, diff.x);
		assertEquals("Vec2.sub.y", 4f, diff.y);

		Vec2 scaled = a.mul(2f);
		assertEquals("Vec2.mul.x", 2f, scaled.x);
		assertEquals("Vec2.mul.y", 4f, scaled.y);

		assertEquals("Vec2.dot", 16f, a.dot(b));
		assertEquals("Vec2.lengthSquared", 52f, b.lengthSquared());
		assertEquals("Vec2.length", 7.2111025f, b.length());

		Vec2 normalized = new Vec2(3f, 4f).normalize();
		assertEquals("Vec2.normalize.x", 0.6f, normalized.x);
		assertEquals("Vec2.normalize.y", 0.8f, normalized.y);
		assertEquals("Vec2.normalize.length", 1f, normalized.length());

		Vec2 zero = new Vec2(0f, 0f).normalize();
		assertEquals("Vec2.normalize.zero.x", 0f, zero.x);
		assertEquals("Vec2.normalize.zero.y", 0f, zero.y);
	}

	private static void testVec3() {
		Vec3 a = new Vec3(1f, 2f, 3f);
		Vec3 b = new Vec3(4f, 5f, 6f);

		Vec3 sum = a.add(b);
		assertEquals("Vec3.add.x", 5f, sum.x);
		assertEquals("Vec3.add.y", 7f, sum.y);
		assertEquals("Vec3.add.z", 9f, sum.z);

		Vec3 diff = b.sub(a);
		assertEquals("Vec3.sub.x", 3f, diff.x);
		assertEquals("Vec3.sub.y", 3f, diff.y);
		assertEquals("Vec3.sub.z", 3f, diff.z);

		Vec3 scaled = a.mul(2f);
		assertEquals("Vec3.mul.x", 2f, scaled.x);
		assertEquals("Vec3.mul.y", 4f, scaled.y);
		assertEquals("Vec3.mul.z", 6f, scaled.z);

		Vec3 inverted = a.inverse();
		assertEquals("Vec3.inverse.x", -1f, inverted.x);
		assertEquals("Vec3.inverse.y", -2f, inverted.y);
		assertEquals("Vec3.inverse.z", -3f, inverted.z);

		assertEquals("Vec3.dot", 32f, a.dot(b));

		Vec3 cross = new Vec3(1f, 0f, 0f).cross(new Vec3(0f, 1f, 0f));
		assertEquals("Vec3.cross.x", 0f, cross.x);
		assertEquals("Vec3.cross.y", 0f, cross.y);
		assertEquals("Vec3.cross.z", 1f, cross.z);

		Vec3 normalized = new Vec3(0f, 3f, 4f).normalize();
		assertEquals("Vec3.normalize.x", 0f, normalized.x);
		assertEquals("Vec3.normalize.y", 0.6f, normalized.y);
		assertEquals("Vec3.normalize.z", 0.8f, normalized.z);
		assertEquals("Vec3.normalize.length", 1f, normalized.length());

		Vec3 zero = new Vec3(0f, 0f, 0f).normalize();
		assertEquals("Vec3.normalize.zero.x", 0f, zero.x);
		assertEquals("Vec3.normalize.zero.y", 0f, zero.y);
		assertEquals("Vec3.normalize.zero.z", 0f, zero.z);

		Vec4 point = a.toVec4(1f);
		assertEquals("Vec3.toVec4.x", 1f, point.x);
		assertEquals("Vec3.toVec4.y", 2f, point.y);
		assertEquals("Vec3.toVec4.z", 3f, point.z);
		assertEquals("Vec3.toVec4.w", 1f, point.w);
	}

	private static void testVec4() {
		Vec4 a = new Vec4(1f, 2f, 3f, 4f);
		Vec4 b = new Vec4(5f, 6f, 7f, 8f);

		Vec4 sum = a.add(b);
		assertEquals("Vec4.add.x", 6f, sum.x);
		assertEquals("Vec4.add.y", 8f, sum.y);
		assertEquals("Vec4.add.z", 10f, sum.z);
		assertEquals("Vec4.add.w", 12f, sum.w);

		Vec4 diff = b.sub(a);
		assertEquals("Vec4.sub.x", 4f, diff.x);
		assertEquals("Vec4.sub.y", 4f, diff.y);
		assertEquals("Vec4.sub.z", 4f, diff.z);
		assertEquals("Vec4.sub.w", 4f, diff.w);

		Vec4 scaled = a.mul(2f);
		assertEquals("Vec4.mul.x", 2f, scaled.x);
		assertEquals("Vec4.mul.y", 4f, scaled.y);
		assertEquals("Vec4.mul.z", 6f, scaled.z);
		assertEquals("Vec4.mul.w", 8f, scaled.w);

		assertEquals("Vec4.dot", 70f, a.dot(b));

		Vec3 xyz = a.toVec3();
		assertEquals("Vec4.toVec3.x", 1f, xyz.x);
		assertEquals("Vec4.toVec3.y", 2f, xyz.y);
		assertEquals("Vec4.toVec3.z", 3f, xyz.z);

		Vec3 divided = new Vec4(2f, 4f, 6f, 2f).perspectiveDivide();
		assertEquals("Vec4.perspectiveDivide.x", 1f, divided.x);
		assertEquals("Vec4.perspectiveDivide.y", 2f, divided.y);
		assertEquals("Vec4.perspectiveDivide.z", 3f, divided.z);

		Vec3 undivided = new Vec4(2f, 4f, 6f, 0f).perspectiveDivide();
		assertEquals("Vec4.perspectiveDivide.zeroW.x", 2f, undivided.x);
		assertEquals("Vec4.perspectiveDivide.zeroW.y", 4f, undivided.y);
		assertEquals("Vec4.perspectiveDivide.zeroW.z", 6f, undivided.z);
	}

	private static void assertEquals(String name, float expected, float actual) {
		if (Math.abs(expected - actual) > EPSILON) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual + " | delta: " + Math.abs(expected - actual));
		}
	}
}
