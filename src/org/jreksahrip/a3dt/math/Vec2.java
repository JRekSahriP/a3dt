package org.jreksahrip.a3dt.math;

public final class Vec2 {
	public final float x;
	public final float y;

	public Vec2(float x, float y) {
		this.x = x;
		this.y = y;
	}

	public Vec2 add(Vec2 other) {
		return new Vec2(x + other.x, y + other.y);
	}

	public Vec2 sub(Vec2 other) {
		return new Vec2(x - other.x, y - other.y);
	}

	public Vec2 mul(float scalar) {
		return new Vec2(x * scalar, y * scalar);
	}

	public float dot(Vec2 other) {
		return x * other.x + y * other.y;
	}

	public float lengthSquared() {
		return x * x + y * y;
	}

	public float length() {
		return (float) Math.sqrt(lengthSquared());
	}

	public Vec2 normalize() {
		float len = length();
		if (len == 0f) {
			return new Vec2(0f, 0f);
		}
		return mul(1f / len);
	}
}
