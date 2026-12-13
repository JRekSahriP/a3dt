package org.jreksahrip.a3dt.render;

import java.util.List;

import org.jreksahrip.a3dt.math.Vec3;
import org.jreksahrip.a3dt.scene.Light;
import org.jreksahrip.a3dt.scene.Material;

public final class FlatShader {
	private FlatShader() {}

	public static int shade(Vec3 faceNormal, Material material, List<Light> lights) {
		Vec3 normal = faceNormal.normalize();
		float r = material.ambient().x;
		float g = material.ambient().y;
		float b = material.ambient().z;
		for (Light light : lights) {
			float factor = normal.dot(light.direction().inverse()) * light.intensity();
			if (factor <= 0f) {
				continue;
			}
			r += material.diffuse().x * light.color().x * factor;
			g += material.diffuse().y * light.color().y * factor;
			b += material.diffuse().z * light.color().z * factor;
		}
		return toArgb(r, g, b);
	}

	public static int color(Vec3 rgb) {
		return toArgb(rgb.x, rgb.y, rgb.z);
	}

	private static int toArgb(float r, float g, float b) {
		int red = toByte(r);
		int green = toByte(g);
		int blue = toByte(b);
		return 0xFF000000 | (red << 16) | (green << 8) | blue;
	}

	private static int toByte(float value) {
		int result = Math.round(value * 255f);
		if (result < 0) {
			return 0;
		}
		if (result > 255) {
			return 255;
		}
		return result;
	}
}
