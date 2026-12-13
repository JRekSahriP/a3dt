package org.jreksahrip.a3dt.scene;

import org.jreksahrip.a3dt.math.Vec3;

public final class Lines {
	private final float[] positions;
	private final int[] indices;

	public Lines(float[] positions, int[] indices) {
		if (positions.length % 3 != 0) {
			throw new IllegalArgumentException("positions length must be a multiple of 3");
		}
		if (indices.length % 2 != 0) {
			throw new IllegalArgumentException("indices length must be a multiple of 2");
		}
		int vertexCount = positions.length / 3;
		for (int index : indices) {
			if (index < 0 || index >= vertexCount) {
				throw new IllegalArgumentException("index out of range: " + index);
			}
		}
		this.positions = positions;
		this.indices = indices;
	}

	public int vertexCount() {
		return positions.length / 3;
	}

	public int segmentCount() {
		return indices.length / 2;
	}

	public Vec3 vertex(int index) {
		int base = index * 3;
		return new Vec3(positions[base], positions[base + 1], positions[base + 2]);
	}

	public float[] positions() {
		return positions;
	}

	public int[] indices() {
		return indices;
	}
}
