package org.jreksahrip.a3dt.render;

import java.util.List;

import org.jreksahrip.a3dt.math.Vec4;

public final class ClipperTests {
	private ClipperTests() {}

	public static void run() {
		testInside();
		testNearCrossing();
		testOutside();
		testSegment();
	}

	private static void testInside() {
		List<Vec4> polygon = Clipper.clipPolygon(
			new Vec4(-0.5f, -0.5f, 0f, 1f),
			new Vec4(0.5f, -0.5f, 0f, 1f),
			new Vec4(0f, 0.5f, 0f, 1f)
		);
		assertEquals("inside.size", 3, polygon.size());
	}

	private static void testNearCrossing() {
		List<Vec4> polygon = Clipper.clipPolygon(
			new Vec4(0f, 0f, -2f, 1f),
			new Vec4(0f, 0f, 0f, 1f),
			new Vec4(1f, 0f, 0f, 1f)
		);
		assertEquals("near.size", 4, polygon.size());
		for (Vec4 vertex : polygon) {
			assertTrue("near.w", vertex.w > 0f);
		}
	}

	private static void testOutside() {
		List<Vec4> polygon = Clipper.clipPolygon(
			new Vec4(2f, 0f, 0f, 1f),
			new Vec4(3f, 0f, 0f, 1f),
			new Vec4(2f, 1f, 0f, 1f)
		);
		assertEquals("outside.size", 0, polygon.size());
	}

	private static void testSegment() {
		Vec4[] segment = Clipper.clipSegment(new Vec4(0f, 0f, -2f, 1f), new Vec4(0f, 0f, 0f, 1f));
		assertTrue("segment.notNull", segment != null);
		assertEquals("segment.length", 2, segment.length);
		assertTrue("segment.start", segment[0].w > 0f);
		assertTrue("segment.end", segment[1].w > 0f);

		Vec4[] outside = Clipper.clipSegment(new Vec4(2f, 0f, 0f, 1f), new Vec4(3f, 0f, 0f, 1f));
		assertTrue("segment.outside", outside == null);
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
}
