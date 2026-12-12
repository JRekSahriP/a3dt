package org.jreksahrip.a3dt.math;

public final class Vec3 {
	public final float x;
	public final float y;
	public final float z;

	public Vec3(float x, float y, float z) {
		this.x = x;
		this.y = y;
		this.z = z;
	}

	public Vec3 add(Vec3 other) {
		return new Vec3(x + other.x, y + other.y, z + other.z);
	}

	public Vec3 sub(Vec3 other) {
		return new Vec3(x - other.x, y - other.y, z - other.z);
	}

	public Vec3 mul(float scalar) {
		return new Vec3(x * scalar, y * scalar, z * scalar);
	}

	public Vec3 inverse() {
		return new Vec3(-x, -y, -z);
	}

	public float dot(Vec3 other) {
		return x * other.x + y * other.y + z * other.z;
	}

	public Vec3 cross(Vec3 other) {
		return new Vec3(
			y * other.z - z * other.y,
			z * other.x - x * other.z,
			x * other.y - y * other.x
		);
	}

	public float lengthSquared() {
		return x * x + y * y + z * z;
	}

	public float length() {
		return (float) Math.sqrt(lengthSquared());
	}

	public Vec3 normalize() {
		float len = length();
		if (len == 0f) {
			return new Vec3(0f, 0f, 0f);
		}
		return mul(1f / len);
	}

	public Vec4 toVec4(float w) {
		return new Vec4(x, y, z, w);
	}
}
