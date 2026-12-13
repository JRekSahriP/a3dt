package org.jreksahrip.a3dt.scene;

import java.util.ArrayList;
import java.util.List;

import org.jreksahrip.a3dt.math.Mat4;

public final class SceneNode {
	private final List<SceneNode> children = new ArrayList<>();
	private SceneNode parent;
	private Transform transform = new Transform();
	private Mesh mesh;
	private Lines lines;
	private Material material;
	private boolean visible = true;

	public SceneNode() {}

	public SceneNode(Mesh mesh) {
		this.mesh = mesh;
	}

	public SceneNode(Mesh mesh, Material material) {
		this.mesh = mesh;
		this.material = material;
	}

	public SceneNode add(SceneNode child) {
		child.parent = this;
		children.add(child);
		return this;
	}

	public boolean remove(SceneNode child) {
		if (children.remove(child)) {
			child.parent = null;
			return true;
		}
		return false;
	}

	public Mat4 worldMatrix() {
		if (parent == null) {
			return transform.matrix();
		}
		return parent.worldMatrix().multiply(transform.matrix());
	}

	public SceneNode parent() {
		return parent;
	}

	public List<SceneNode> children() {
		return children;
	}

	public Transform transform() {
		return transform;
	}

	public SceneNode transform(Transform transform) {
		this.transform = transform;
		return this;
	}

	public Mesh mesh() {
		return mesh;
	}

	public SceneNode mesh(Mesh mesh) {
		this.mesh = mesh;
		return this;
	}

	public Lines lines() {
		return lines;
	}

	public SceneNode lines(Lines lines) {
		this.lines = lines;
		return this;
	}

	public Material material() {
		return material;
	}

	public SceneNode material(Material material) {
		this.material = material;
		return this;
	}

	public boolean visible() {
		return visible;
	}

	public SceneNode visible(boolean visible) {
		this.visible = visible;
		return this;
	}
}
