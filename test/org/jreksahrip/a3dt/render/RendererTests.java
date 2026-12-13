package org.jreksahrip.a3dt.render;

import org.jreksahrip.a3dt.math.Vec3;
import org.jreksahrip.a3dt.scene.Camera;
import org.jreksahrip.a3dt.scene.Light;
import org.jreksahrip.a3dt.scene.Lines;
import org.jreksahrip.a3dt.scene.Material;
import org.jreksahrip.a3dt.scene.Mesh;
import org.jreksahrip.a3dt.scene.MeshBuilder;
import org.jreksahrip.a3dt.scene.Scene;
import org.jreksahrip.a3dt.scene.SceneNode;

public final class RendererTests {
	private RendererTests() {}

	public static void run() {
		testMesh();
		testLines();
	}

	private static void testMesh() {
		Mesh mesh = new MeshBuilder()
			.addTriangle(new Vec3(-1f, -1f, 0f), new Vec3(1f, -1f, 0f), new Vec3(0f, 1f, 0f))
			.build();
		Scene scene = new Scene();
		scene.add(new SceneNode(mesh, new Material().ambient(new Vec3(0f, 0f, 0f))));
		scene.addLight(Light.directional(new Vec3(0f, 0f, -1f), new Vec3(1f, 1f, 1f), 1f));
		Framebuffer framebuffer = new Framebuffer(64, 64);
		new Renderer().render(scene, new Camera(), framebuffer);
		assertEquals("mesh.center", 0xFFFFFFFF, framebuffer.image().getRGB(32, 32));
	}

	private static void testLines() {
		Lines lines = new MeshBuilder()
			.addLine(new Vec3(-1f, 0f, 0f), new Vec3(1f, 0f, 0f))
			.buildLines();
		Scene scene = new Scene();
		scene.add(new SceneNode().lines(lines).material(new Material().diffuse(new Vec3(1f, 0f, 0f))));
		Framebuffer framebuffer = new Framebuffer(64, 64);
		new Renderer().render(scene, new Camera(), framebuffer);
		assertEquals("lines.center", 0xFFFF0000, framebuffer.image().getRGB(32, 32));
	}

	private static void assertEquals(String name, int expected, int actual) {
		if (expected != actual) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual);
		}
	}
}
