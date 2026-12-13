package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Mat4;
import org.jreksahrip.a3dt.math.Vec3;

public final class Camera {
	private Vec3 eye = new Vec3(0f, 0f, 5f);
	private Vec3 target = new Vec3(0f, 0f, 0f);
	private Vec3 up = new Vec3(0f, 1f, 0f);
	private float fovYDegrees = 60f;
	private float near = 0.1f;
	private float far = 1000f;

	public Vec3 eye() {
		return eye;
	}

	public Camera eye(Vec3 eye) {
		this.eye = eye;
		return this;
	}

	public Vec3 target() {
		return target;
	}

	public Camera target(Vec3 target) {
		this.target = target;
		return this;
	}

	public Vec3 up() {
		return up;
	}

	public Camera up(Vec3 up) {
		this.up = up;
		return this;
	}

	public float fovYDegrees() {
		return fovYDegrees;
	}

	public Camera fovYDegrees(float fovYDegrees) {
		this.fovYDegrees = fovYDegrees;
		return this;
	}

	public float near() {
		return near;
	}

	public Camera near(float near) {
		this.near = near;
		return this;
	}

	public float far() {
		return far;
	}

	public Camera far(float far) {
		this.far = far;
		return this;
	}

	public Mat4 viewMatrix() {
		return Mat4.lookAt(eye, target, up);
	}

	public Mat4 projectionMatrix(float aspect) {
		return Mat4.perspective(fovYDegrees, aspect, near, far);
	}
}
