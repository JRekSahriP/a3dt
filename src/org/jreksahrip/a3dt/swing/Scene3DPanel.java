package org.jreksahrip.a3dt.swing;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JPanel;
import javax.swing.Timer;

import org.jreksahrip.a3dt.input.OrbitController;
import org.jreksahrip.a3dt.render.Framebuffer;
import org.jreksahrip.a3dt.render.Renderer;
import org.jreksahrip.a3dt.scene.Camera;
import org.jreksahrip.a3dt.scene.Scene;

public final class Scene3DPanel extends JPanel {
	private static final int DEFAULT_FPS = 60;
	private static final long NANOS_PER_SECOND = 1_000_000_000L;

	private Scene scene;
	private Camera camera;
	private OrbitController orbit;
	private final Renderer renderer = new Renderer();
	private final Timer timer;
	private Framebuffer framebuffer;
	private int targetFps = DEFAULT_FPS;
	private long renderedFrames;
	private long measuredFrames;
	private long measuredStart;
	private int measuredFps;
	private int lastMouseX;
	private int lastMouseY;
	private boolean dragging;

	public Scene3DPanel() {
		this(new Scene());
	}

	public Scene3DPanel(Scene scene) {
		this(scene, new Camera());
	}

	public Scene3DPanel(Scene scene, Camera camera) {
		if (scene == null || camera == null) {
			throw new IllegalArgumentException("scene and camera must not be null");
		}
		this.scene = scene;
		this.camera = camera;
		this.orbit = new OrbitController(camera);
		this.timer = new Timer(intervalFor(DEFAULT_FPS), event -> repaint());
		setBackground(Color.BLACK);
		installMouseControls();
	}

	public Scene scene() {
		return scene;
	}

	public Scene3DPanel scene(Scene scene) {
		if (scene == null) {
			throw new IllegalArgumentException("scene must not be null");
		}
		this.scene = scene;
		return this;
	}

	public Camera camera() {
		return camera;
	}

	public Scene3DPanel camera(Camera camera) {
		if (camera == null) {
			throw new IllegalArgumentException("camera must not be null");
		}
		this.camera = camera;
		this.orbit = new OrbitController(camera);
		return this;
	}

	public OrbitController orbit() {
		return orbit;
	}

	public Framebuffer framebuffer() {
		return framebuffer;
	}

	public int targetFps() {
		return targetFps;
	}

	public Scene3DPanel targetFps(int targetFps) {
		if (targetFps <= 0) {
			throw new IllegalArgumentException("targetFps must be positive");
		}
		this.targetFps = targetFps;
		timer.setDelay(intervalFor(targetFps));
		return this;
	}

	public int measuredFps() {
		return measuredFps;
	}

	public long renderedFrames() {
		return renderedFrames;
	}

	public boolean running() {
		return timer.isRunning();
	}

	public void start() {
		if (!timer.isRunning()) {
			timer.start();
		}
	}

	public void stop() {
		timer.stop();
	}

	public void renderFrame() {
		int width = getWidth();
		int height = getHeight();
		if (width <= 0 || height <= 0) {
			return;
		}
		if (framebuffer == null || framebuffer.width() != width || framebuffer.height() != height) {
			framebuffer = new Framebuffer(width, height);
		}
		renderer.render(scene, camera, framebuffer);
		renderedFrames++;
		updateMeasurement();
	}

	@Override
	protected void paintComponent(Graphics graphics) {
		super.paintComponent(graphics);
		renderFrame();
		if (framebuffer != null) {
			graphics.drawImage(framebuffer.image(), 0, 0, null);
		}
	}

	private void installMouseControls() {
		MouseAdapter adapter = new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent event) {
				dragging = true;
				lastMouseX = event.getX();
				lastMouseY = event.getY();
			}

			@Override
			public void mouseReleased(MouseEvent event) {
				dragging = false;
			}

			@Override
			public void mouseDragged(MouseEvent event) {
				if (!dragging) {
					return;
				}
				int x = event.getX();
				int y = event.getY();
				orbit.rotate((lastMouseX - x) * 0.5f, (y - lastMouseY) * 0.5f);
				lastMouseX = x;
				lastMouseY = y;
				repaint();
			}
		};
		addMouseListener(adapter);
		addMouseMotionListener(adapter);
		addMouseWheelListener(event -> {
			orbit.zoom((float) Math.pow(1.1, -event.getPreciseWheelRotation()));
			repaint();
		});
	}

	private void updateMeasurement() {
		measuredFrames++;
		long now = System.nanoTime();
		if (measuredStart == 0L) {
			measuredStart = now;
			return;
		}
		long elapsed = now - measuredStart;
		if (elapsed >= NANOS_PER_SECOND) {
			measuredFps = (int) (measuredFrames * NANOS_PER_SECOND / elapsed);
			measuredFrames = 0L;
			measuredStart = now;
		}
	}

	private static int intervalFor(int fps) {
		return Math.max(1, Math.round(1000f / fps));
	}
}
