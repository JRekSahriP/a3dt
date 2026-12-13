package org.jreksahrip.a3dt.render;

public final class RasterizerTests {
	private RasterizerTests() {}

	public static void run() {
		testFill();
		testDepth();
	}

	private static void testFill() {
		Framebuffer framebuffer = new Framebuffer(8, 8);
		framebuffer.clear(0xFF000000);
		Rasterizer rasterizer = new Rasterizer(framebuffer);
		rasterizer.triangle(0f, 0f, 1f, 8f, 0f, 1f, 0f, 8f, 1f, 0xFFFFFFFF);
		assertEquals("fill.inside", 0xFFFFFFFF, framebuffer.image().getRGB(1, 1));
		assertEquals("fill.outside", 0xFF000000, framebuffer.image().getRGB(7, 7));
	}

	private static void testDepth() {
		Framebuffer framebuffer = new Framebuffer(8, 8);
		framebuffer.clear(0xFF000000);
		Rasterizer rasterizer = new Rasterizer(framebuffer);
		rasterizer.triangle(0f, 0f, 1f, 8f, 0f, 1f, 0f, 8f, 1f, 0xFFFF0000);
		rasterizer.triangle(0f, 0f, 0.5f, 8f, 0f, 0.5f, 0f, 8f, 0.5f, 0xFF00FF00);
		assertEquals("depth.farther", 0xFFFF0000, framebuffer.image().getRGB(1, 1));
		rasterizer.triangle(0f, 0f, 2f, 8f, 0f, 2f, 0f, 8f, 2f, 0xFF0000FF);
		assertEquals("depth.nearer", 0xFF0000FF, framebuffer.image().getRGB(1, 1));
	}

	private static void assertEquals(String name, int expected, int actual) {
		if (expected != actual) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual);
		}
	}
}
