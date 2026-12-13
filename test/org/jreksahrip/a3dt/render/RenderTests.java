package org.jreksahrip.a3dt.render;

public final class RenderTests {
	private RenderTests() {}

	public static void run() {
		FramebufferTests.run();
		ClipperTests.run();
		RasterizerTests.run();
		FlatShaderTests.run();
		RendererTests.run();
	}
}
