package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Vec3;

public final class Light {
	private Vec3 direction;
	private Vec3 color;
	private float intensity;

	public Light(Vec3 direction, Vec3 color, float intensity) {
		this.direction = direction.normalize();
		this.color = color;
		this.intensity = intensity;
	}

	public static Light directional(Vec3 direction, Vec3 color, float intensity) {
		return new Light(direction, color, intensity);
	}

	public Vec3 direction() {
		return direction;
	}

	public Light direction(Vec3 direction) {
		this.direction = direction.normalize();
		return this;
	}

	public Vec3 color() {
		return color;
	}

	public Light color(Vec3 color) {
		this.color = color;
		return this;
	}

	public float intensity() {
		return intensity;
	}

	public Light intensity(float intensity) {
		this.intensity = intensity;
		return this;
	}
}
