package org.jreksahrip.a3dt.swing;

import org.jreksahrip.a3dt.math.Vec3;
import org.jreksahrip.a3dt.render.Framebuffer;
import org.jreksahrip.a3dt.scene.Material;
import org.jreksahrip.a3dt.scene.Mesh;
import org.jreksahrip.a3dt.scene.MeshBuilder;
import org.jreksahrip.a3dt.scene.Scene;
import org.jreksahrip.a3dt.scene.SceneNode;

public final class Scene3DPanelTests {
	private Scene3DPanelTests() {}

	public static void run() {
		testRenderFrame();
	}

	private static void testRenderFrame() {
		Mesh mesh = new MeshBuilder()
			.addTriangle(new Vec3(-1f, -1f, 0f), new Vec3(1f, -1f, 0f), new Vec3(0f, 1f, 0f))
			.build();
		Scene scene = new Scene();
		scene.add(new SceneNode(mesh, new Material().ambient(new Vec3(1f, 1f, 1f))));
		Scene3DPanel panel = new Scene3DPanel(scene);
		panel.setSize(64, 64);
		panel.renderFrame();
		Framebuffer framebuffer = panel.framebuffer();
		assertNotNull("framebuffer", framebuffer);
		assertEquals("width", 64, framebuffer.width());
		assertEquals("height", 64, framebuffer.height());
		int varied = 0;
		for (int y = 0; y < framebuffer.height(); y++) {
			for (int x = 0; x < framebuffer.width(); x++) {
				if (framebuffer.image().getRGB(x, y) != scene.background()) {
					varied++;
				}
			}
		}
		if (varied == 0) {
			throw new AssertionError("expected rendered geometry");
		}
	}

	private static void assertNotNull(String name, Object value) {
		if (value == null) {
			throw new AssertionError(name + " | expected: not null");
		}
	}

	private static void assertEquals(String name, int expected, int actual) {
		if (expected != actual) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual);
		}
	}
}
