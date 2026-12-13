package org.jreksahrip.a3dt.scene;

import java.util.ArrayList;
import java.util.List;

import org.jreksahrip.a3dt.math.Vec3;

public final class MeshBuilder {
	private final List<Float> positions = new ArrayList<>();
	private final List<Integer> indices = new ArrayList<>();
	private final List<Integer> lineIndices = new ArrayList<>();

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

	public MeshBuilder addTriangle(Vec3 a, Vec3 b, Vec3 c) {
		int base = vertexCount();
		addVertex(a);
		addVertex(b);
		addVertex(c);
		return addTriangle(base, base + 1, base + 2);
	}

	public MeshBuilder addQuad(int a, int b, int c, int d) {
		addTriangle(a, b, c);
		addTriangle(a, c, d);
		return this;
	}

	public MeshBuilder addQuad(Vec3 a, Vec3 b, Vec3 c, Vec3 d) {
		int base = vertexCount();
		addVertex(a);
		addVertex(b);
		addVertex(c);
		addVertex(d);
		return addQuad(base, base + 1, base + 2, base + 3);
	}

	public MeshBuilder addPlane(float width, float depth) {
		float halfWidth = width * 0.5f;
		float halfDepth = depth * 0.5f;
		return addQuad(
			new Vec3(-halfWidth, 0f, halfDepth),
			new Vec3(halfWidth, 0f, halfDepth),
			new Vec3(halfWidth, 0f, -halfDepth),
			new Vec3(-halfWidth, 0f, -halfDepth)
		);
	}

	public MeshBuilder addLine(Vec3 a, Vec3 b) {
		int base = vertexCount();
		addVertex(a);
		addVertex(b);
		lineIndices.add(base);
		lineIndices.add(base + 1);
		return this;
	}

	public Mesh build() {
		return new Mesh(buildPositions(), buildIndices(indices));
	}

	public Lines buildLines() {
		return new Lines(buildPositions(), buildIndices(lineIndices));
	}

	private int vertexCount() {
		return positions.size() / 3;
	}

	private float[] buildPositions() {
		float[] built = new float[positions.size()];
		for (int i = 0; i < built.length; i++) {
			built[i] = positions.get(i);
		}
		return built;
	}

	private int[] buildIndices(List<Integer> source) {
		int[] built = new int[source.size()];
		for (int i = 0; i < built.length; i++) {
			built[i] = source.get(i);
		}
		return built;
	}
}
