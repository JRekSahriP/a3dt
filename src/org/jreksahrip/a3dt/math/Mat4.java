package org.jreksahrip.a3dt.math;

public final class Mat4 {
	private final float[] m;

	private Mat4(float[] values) {
		this.m = values;
	}

	public Mat4() {
		this.m = new float[16];
		m[0] = 1f;
		m[5] = 1f;
		m[10] = 1f;
		m[15] = 1f;
	}

	public static Mat4 identity() {
		return new Mat4();
	}

	public static Mat4 translation(float tx, float ty, float tz) {
		float[] r = new float[16];
		r[0] = 1f;
		r[5] = 1f;
		r[10] = 1f;
		r[12] = tx;
		r[13] = ty;
		r[14] = tz;
		r[15] = 1f;
		return new Mat4(r);
	}

	public static Mat4 translation(Vec3 t) {
		return translation(t.x, t.y, t.z);
	}

	public static Mat4 scale(float sx, float sy, float sz) {
		float[] r = new float[16];
		r[0] = sx;
		r[5] = sy;
		r[10] = sz;
		r[15] = 1f;
		return new Mat4(r);
	}

	public static Mat4 scale(Vec3 s) {
		return scale(s.x, s.y, s.z);
	}

	public static Mat4 rotationX(float degrees) {
		double rad = Math.toRadians(degrees);
		float c = (float) Math.cos(rad);
		float s = (float) Math.sin(rad);
		float[] r = new float[16];
		r[0] = 1f;
		r[5] = c;
		r[6] = s;
		r[9] = -s;
		r[10] = c;
		r[15] = 1f;
		return new Mat4(r);
	}

	public static Mat4 rotationY(float degrees) {
		double rad = Math.toRadians(degrees);
		float c = (float) Math.cos(rad);
		float s = (float) Math.sin(rad);
		float[] r = new float[16];
		r[0] = c;
		r[2] = -s;
		r[5] = 1f;
		r[8] = s;
		r[10] = c;
		r[15] = 1f;
		return new Mat4(r);
	}

	public static Mat4 rotationZ(float degrees) {
		double rad = Math.toRadians(degrees);
		float c = (float) Math.cos(rad);
		float s = (float) Math.sin(rad);
		float[] r = new float[16];
		r[0] = c;
		r[1] = s;
		r[4] = -s;
		r[5] = c;
		r[10] = 1f;
		r[15] = 1f;
		return new Mat4(r);
	}

	public static Mat4 lookAt(Vec3 eye, Vec3 center, Vec3 up) {
		Vec3 f = center.sub(eye).normalize();
		Vec3 s = f.cross(up).normalize();
		Vec3 u = s.cross(f);

		float[] r = new float[16];
		r[0] = s.x;
		r[1] = u.x;
		r[2] = -f.x;
		r[4] = s.y;
		r[5] = u.y;
		r[6] = -f.y;
		r[8] = s.z;
		r[9] = u.z;
		r[10] = -f.z;
		r[12] = -s.dot(eye);
		r[13] = -u.dot(eye);
		r[14] = f.dot(eye);
		r[15] = 1f;
		return new Mat4(r);
	}

	public static Mat4 perspective(float fovYDegrees, float aspect, float near, float far) {
		double rad = Math.toRadians(fovYDegrees) * 0.5;
		float f = (float) (1.0 / Math.tan(rad));
		float range = near - far;

		float[] r = new float[16];
		r[0] = f / aspect;
		r[5] = f;
		r[10] = (far + near) / range;
		r[11] = -1f;
		r[14] = (2f * far * near) / range;
		return new Mat4(r);
	}

	public Mat4 multiply(Mat4 other) {
		float[] r = new float[16];
		for (int col = 0; col < 4; col++) {
			for (int row = 0; row < 4; row++) {
				float sum = 0f;
				for (int k = 0; k < 4; k++) {
					sum += m[k * 4 + row] * other.m[col * 4 + k];
				}
				r[col * 4 + row] = sum;
			}
		}
		return new Mat4(r);
	}

	public Vec4 transform(Vec4 v) {
		float x = m[0] * v.x + m[4] * v.y + m[8] * v.z + m[12] * v.w;
		float y = m[1] * v.x + m[5] * v.y + m[9] * v.z + m[13] * v.w;
		float z = m[2] * v.x + m[6] * v.y + m[10] * v.z + m[14] * v.w;
		float w = m[3] * v.x + m[7] * v.y + m[11] * v.z + m[15] * v.w;
		return new Vec4(x, y, z, w);
	}

	public Vec3 transformPoint(Vec3 p) {
		return transform(p.toVec4(1f)).perspectiveDivide();
	}

	public Vec3 transformDirection(Vec3 d) {
		return transform(d.toVec4(0f)).toVec3();
	}

	public Mat4 transpose() {
		float[] r = new float[16];
		for (int row = 0; row < 4; row++) {
			for (int col = 0; col < 4; col++) {
				r[col * 4 + row] = m[row * 4 + col];
			}
		}
		return new Mat4(r);
	}

	public Mat4 inverse() {
		float a00 = m[0], a01 = m[1], a02 = m[2], a03 = m[3];
		float a10 = m[4], a11 = m[5], a12 = m[6], a13 = m[7];
		float a20 = m[8], a21 = m[9], a22 = m[10], a23 = m[11];
		float a30 = m[12], a31 = m[13], a32 = m[14], a33 = m[15];

		float b00 = a00 * a11 - a01 * a10;
		float b01 = a00 * a12 - a02 * a10;
		float b02 = a00 * a13 - a03 * a10;
		float b03 = a01 * a12 - a02 * a11;
		float b04 = a01 * a13 - a03 * a11;
		float b05 = a02 * a13 - a03 * a12;
		float b06 = a20 * a31 - a21 * a30;
		float b07 = a20 * a32 - a22 * a30;
		float b08 = a20 * a33 - a23 * a30;
		float b09 = a21 * a32 - a22 * a31;
		float b10 = a21 * a33 - a23 * a31;
		float b11 = a22 * a33 - a23 * a32;

		float det = b00 * b11 - b01 * b10 + b02 * b09 + b03 * b08 - b04 * b07 + b05 * b06;
		if (det == 0f) {
			throw new IllegalArgumentException("Matrix is not invertible");
		}
		det = 1f / det;

		float[] r = new float[16];
		r[0] = (a11 * b11 - a12 * b10 + a13 * b09) * det;
		r[1] = (a02 * b10 - a01 * b11 - a03 * b09) * det;
		r[2] = (a31 * b05 - a32 * b04 + a33 * b03) * det;
		r[3] = (a22 * b04 - a21 * b05 - a23 * b03) * det;
		r[4] = (a12 * b08 - a10 * b11 - a13 * b07) * det;
		r[5] = (a00 * b11 - a02 * b08 + a03 * b07) * det;
		r[6] = (a32 * b02 - a30 * b05 - a33 * b01) * det;
		r[7] = (a20 * b05 - a22 * b02 + a23 * b01) * det;
		r[8] = (a10 * b10 - a11 * b08 + a13 * b06) * det;
		r[9] = (a01 * b08 - a00 * b10 - a03 * b06) * det;
		r[10] = (a30 * b04 - a31 * b02 + a33 * b00) * det;
		r[11] = (a21 * b02 - a20 * b04 - a23 * b00) * det;
		r[12] = (a11 * b07 - a10 * b09 - a12 * b06) * det;
		r[13] = (a00 * b09 - a01 * b07 + a02 * b06) * det;
		r[14] = (a31 * b01 - a30 * b03 - a32 * b00) * det;
		r[15] = (a20 * b03 - a21 * b01 + a22 * b00) * det;
		return new Mat4(r);
	}

	public float get(int row, int col) {
		return m[col * 4 + row];
	}

	public float[] toArray() {
		float[] copy = new float[16];
		System.arraycopy(m, 0, copy, 0, 16);
		return copy;
	}
}
