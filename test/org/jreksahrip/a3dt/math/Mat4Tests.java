package org.jreksahrip.a3dt.math;

public final class Mat4Tests {
	private static final float EPSILON = 0.0001f;

	private Mat4Tests() {}

	public static void run() {
		testIdentity();
		testTranslation();
		testScale();
		testRotations();
		testMultiplyOrder();
		testPerspective();
		testLookAt();
		testInverse();
		testTranspose();
	}

	private static void testIdentity() {
		Vec3 p = Mat4.identity().transformPoint(new Vec3(1f, 2f, 3f));
		assertEquals("identity.point", new Vec3(1f, 2f, 3f), p);
	}

	private static void testTranslation() {
		Mat4 t = Mat4.translation(5f, -2f, 3f);

		Vec3 point = t.transformPoint(new Vec3(1f, 1f, 1f));
		assertEquals("translation.point", new Vec3(6f, -1f, 4f), point);

		Vec3 direction = t.transformDirection(new Vec3(1f, 1f, 1f));
		assertEquals("translation.direction", new Vec3(1f, 1f, 1f), direction);
	}

	private static void testScale() {
		Vec3 point = Mat4.scale(2f, 3f, 4f).transformPoint(new Vec3(1f, 1f, 1f));
		assertEquals("scale.point", new Vec3(2f, 3f, 4f), point);
	}

	private static void testRotations() {
		Vec3 aroundX = Mat4.rotationX(90f).transformPoint(new Vec3(0f, 1f, 0f));
		assertEquals("rotationX.point", new Vec3(0f, 0f, 1f), aroundX);

		Vec3 aroundY = Mat4.rotationY(90f).transformPoint(new Vec3(1f, 0f, 0f));
		assertEquals("rotationY.point", new Vec3(0f, 0f, -1f), aroundY);

		Vec3 aroundZ = Mat4.rotationZ(90f).transformPoint(new Vec3(1f, 0f, 0f));
		assertEquals("rotationZ.point", new Vec3(0f, 1f, 0f), aroundZ);
	}

	private static void testMultiplyOrder() {
		Mat4 composed = Mat4.translation(10f, 0f, 0f).multiply(Mat4.scale(2f, 2f, 2f));
		Vec3 point = composed.transformPoint(new Vec3(1f, 1f, 1f));
		assertEquals("multiply.order", new Vec3(12f, 2f, 2f), point);

		Vec3 unchanged = Mat4.identity().multiply(Mat4.identity()).transformPoint(new Vec3(1f, 2f, 3f));
		assertEquals("multiply.identity", new Vec3(1f, 2f, 3f), unchanged);
	}

	private static void testPerspective() {
		Mat4 projection = Mat4.perspective(90f, 1f, 1f, 10f);

		Vec3 near = projection.transform(new Vec4(0f, 0f, -1f, 1f)).perspectiveDivide();
		assertEquals("perspective.near", new Vec3(0f, 0f, -1f), near);

		Vec3 far = projection.transform(new Vec4(0f, 0f, -10f, 1f)).perspectiveDivide();
		assertEquals("perspective.far", new Vec3(0f, 0f, 1f), far);
	}

	private static void testLookAt() {
		Mat4 view = Mat4.lookAt(new Vec3(0f, 0f, 5f), new Vec3(0f, 0f, 0f), new Vec3(0f, 1f, 0f));
		Vec3 origin = view.transformPoint(new Vec3(0f, 0f, 0f));
		assertEquals("lookAt.origin", new Vec3(0f, 0f, -5f), origin);
	}

	private static void testInverse() {
		Mat4 model = Mat4.translation(3f, 4f, 5f)
			.multiply(Mat4.rotationZ(30f))
			.multiply(Mat4.scale(2f, 3f, 4f));

		Mat4 result = model.multiply(model.inverse());
		assertIdentity("inverse.identity", result);
	}

	private static void testTranspose() {
		Vec3 point = Mat4.rotationZ(90f).transpose().transformPoint(new Vec3(1f, 0f, 0f));
		assertEquals("transpose.z", new Vec3(0f, -1f, 0f), point);
	}

	private static void assertIdentity(String name, Mat4 matrix) {
		for (int row = 0; row < 4; row++) {
			for (int col = 0; col < 4; col++) {
				float expected = row == col ? 1f : 0f;
				assertEquals(name + "[" + row + "," + col + "]", expected, matrix.get(row, col));
			}
		}
	}

	private static void assertEquals(String name, Vec3 expected, Vec3 actual) {
		assertEquals(name + ".x", expected.x, actual.x);
		assertEquals(name + ".y", expected.y, actual.y);
		assertEquals(name + ".z", expected.z, actual.z);
	}

	private static void assertEquals(String name, float expected, float actual) {
		if (Math.abs(expected - actual) > EPSILON) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual + " | delta: " + Math.abs(expected - actual));
		}
	}
}
