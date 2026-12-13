package org.jreksahrip.a3dt.render;

import java.util.List;

import org.jreksahrip.a3dt.math.Vec3;
import org.jreksahrip.a3dt.scene.Light;
import org.jreksahrip.a3dt.scene.Material;

public final class FlatShaderTests {
	private FlatShaderTests() {}

	public static void run() {
		testDiffuse();
		testColor();
	}

	private static void testDiffuse() {
		Material material = new Material()
			.ambient(new Vec3(0f, 0f, 0f))
			.diffuse(new Vec3(1f, 1f, 1f));
		Light light = Light.directional(new Vec3(0f, 0f, -1f), new Vec3(1f, 1f, 1f), 1f);
		int facing = FlatShader.shade(new Vec3(0f, 0f, 1f), material, List.of(light));
		int away = FlatShader.shade(new Vec3(0f, 0f, -1f), material, List.of(light));
		assertEquals("diffuse.facing", 0xFFFFFFFF, facing);
		assertEquals("diffuse.away", 0xFF000000, away);
	}

	private static void testColor() {
		assertEquals("color", 0xFFFF0000, FlatShader.color(new Vec3(1f, 0f, 0f)));
	}

	private static void assertEquals(String name, int expected, int actual) {
		if (expected != actual) {
			throw new AssertionError(name + " | expected: " + expected + " | actual: " + actual);
		}
	}
}
