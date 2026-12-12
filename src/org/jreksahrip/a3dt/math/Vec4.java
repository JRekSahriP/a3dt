package org.jreksahrip.a3dt.math;

public final class Vec4 {
	public final float x;
	public final float y;
	public final float z;
	public final float w;

	public Vec4(float x, float y, float z, float w) {
		this.x = x;
		this.y = y;
		this.z = z;
		this.w = w;
	}

	public Vec4 add(Vec4 other) {
		return new Vec4(x + other.x, y + other.y, z + other.z, w + other.w);
	}

	public Vec4 sub(Vec4 other) {
		return new Vec4(x - other.x, y - other.y, z - other.z, w - other.w);
	}

	public Vec4 mul(float scalar) {
		return new Vec4(x * scalar, y * scalar, z * scalar, w * scalar);
	}

	public float dot(Vec4 other) {
		return x * other.x + y * other.y + z * other.z + w * other.w;
	}

	public Vec3 toVec3() {
		return new Vec3(x, y, z);
	}

	public Vec3 perspectiveDivide() {
		if (w == 0f) {
			return new Vec3(x, y, z);
		}
		return new Vec3(x / w, y / w, z / w);
	}
}
