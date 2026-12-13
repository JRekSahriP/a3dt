package org.jreksahrip.a3dt.scene;

import java.util.ArrayList;
import java.util.List;

import org.jreksahrip.a3dt.math.Vec3;

public final class MeshBuilder {
	private final List<Float> positions = new ArrayList<>();
	private final List<Integer> indices = new ArrayList<>();

	public MeshBuilder addVertex(Vec3 vertex) {
		positions.add(vertex.x);
		positions.add(vertex.y);
		positions.add(vertex.z);
		return this;
	}

	public MeshBuilder addTriangle(int a, int b, int c) {
		indices.add(a);
		indices.add(b);
		indices.add(c);
		return this;
	}

	public MeshBuilder addQuad(int a, int b, int c, int d) {
		addTriangle(a, b, c);
		addTriangle(a, c, d);
		return this;
	}

	public Mesh build() {
		float[] builtPositions = new float[positions.size()];
		for (int i = 0; i < builtPositions.length; i++) {
			builtPositions[i] = positions.get(i);
		}
		int[] builtIndices = new int[indices.size()];
		for (int i = 0; i < builtIndices.length; i++) {
			builtIndices[i] = indices.get(i);
		}
		return new Mesh(builtPositions, builtIndices);
	}
}
