package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Vec3;

public final class Material {
	private Vec3 ambient = new Vec3(0.1f, 0.1f, 0.1f);
	private Vec3 diffuse = new Vec3(1f, 1f, 1f);
	private Vec3 specular = new Vec3(1f, 1f, 1f);
	private float shininess = 32f;
	private boolean wireframe;

	public Vec3 ambient() {
		return ambient;
	}

	public Material ambient(Vec3 ambient) {
		this.ambient = ambient;
		return this;
	}

	public Vec3 diffuse() {
		return diffuse;
	}

	public Material diffuse(Vec3 diffuse) {
		this.diffuse = diffuse;
		return this;
	}

	public Vec3 specular() {
		return specular;
	}

	public Material specular(Vec3 specular) {
		this.specular = specular;
		return this;
	}

	public float shininess() {
		return shininess;
	}

	public Material shininess(float shininess) {
		this.shininess = shininess;
		return this;
	}

	public boolean wireframe() {
		return wireframe;
	}

	public Material wireframe(boolean wireframe) {
		this.wireframe = wireframe;
		return this;
	}
}
