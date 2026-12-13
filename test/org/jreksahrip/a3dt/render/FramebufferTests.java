package org.jreksahrip.a3dt.render;

public final class FramebufferTests {
	private static final float EPSILON = 0.0001f;

	private FramebufferTests() {}

	public static void run() {
		testClear();
		testDepth();
		testLine();
	}

	private static void testClear() {
		Framebuffer framebuffer = new Framebuffer(3, 2);
		framebuffer.clear(0xFF112233);
		for (int y = 0; y < 2; y++) {
			for (int x = 0; x < 3; x++) {
				assertEquals("clear[" + x + "," + y + "]", 0xFF112233, framebuffer.image().getRGB(x, y));
			}
		}
	}

	private static void testDepth() {
		Framebuffer framebuffer = new Framebuffer(2, 2);
		framebuffer.clear(0xFF000000);
		framebuffer.setPixel(1, 1, 5f, 0xFFFF0000);
		framebuffer.setPixel(1, 1, 4f, 0xFF00FF00);
		assertEquals("depth.keep", 0xFFFF0000, framebuffer.image().getRGB(1, 1));
		framebuffer.setPixel(1, 1, 6f, 0xFF0000FF);
		assertEquals("depth.nearer", 0xFF0000FF, framebuffer.image().getRGB(1, 1));
		assertEquals("depth.value", 6f, framebuffer.depthAt(1, 1));
	}

	private static void testLine() {
		Framebuffer framebuffer = new Framebuffer(5, 5);
		framebuffer.clear(0xFF000000);
		framebuffer.drawLine(0, 0, 1f, 4, 4, 1f, 0xFFFFFFFF);
		assertEquals("line.start", 0xFFFFFFFF, framebuffer.image().getRGB(0, 0));
		assertEquals("line.middle", 0xFFFFFFFF, framebuffer.image().getRGB(2, 2));
		assertEquals("line.end", 0xFFFFFFFF, framebuffer.image().getRGB(4, 4));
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
