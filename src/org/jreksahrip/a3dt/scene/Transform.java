package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Mat4;
import org.jreksahrip.a3dt.math.Vec3;

public final class Transform {
	private Vec3 position = new Vec3(0f, 0f, 0f);
	private Vec3 rotation = new Vec3(0f, 0f, 0f);
	private Vec3 scale = new Vec3(1f, 1f, 1f);

	public Vec3 position() {
		return position;
	}

	public Transform position(Vec3 position) {
		this.position = position;
		return this;
	}

	public Vec3 rotation() {
		return rotation;
	}

	public Transform rotation(Vec3 rotation) {
		this.rotation = rotation;
		return this;
	}

	public Vec3 scale() {
		return scale;
	}

	public Transform scale(Vec3 scale) {
		this.scale = scale;
		return this;
	}

	public Mat4 matrix() {
		return Mat4.translation(position)
			.multiply(Mat4.rotationZ(rotation.z))
			.multiply(Mat4.rotationY(rotation.y))
			.multiply(Mat4.rotationX(rotation.x))
			.multiply(Mat4.scale(scale));
	}
}
