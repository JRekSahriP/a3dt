package org.jreksahrip.a3dt.scene;

import java.util.ArrayList;
import java.util.List;

public final class Scene {
	private final SceneNode root = new SceneNode();
	private final List<Light> lights = new ArrayList<>();
	private int background = 0xFF000000;

	public Scene add(SceneNode node) {
		root.add(node);
		return this;
	}

	public Scene addLight(Light light) {
		lights.add(light);
		return this;
	}

	public SceneNode root() {
		return root;
	}

	public List<Light> lights() {
		return lights;
	}

	public int background() {
		return background;
	}

	public Scene background(int background) {
		this.background = background;
		return this;
	}
}
