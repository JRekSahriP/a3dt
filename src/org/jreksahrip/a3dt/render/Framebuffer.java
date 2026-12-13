package org.jreksahrip.a3dt.render;

import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.util.Arrays;

public final class Framebuffer {
	private final int width;
	private final int height;
	private final BufferedImage image;
	private final int[] pixels;
	private final float[] depth;

	public Framebuffer(int width, int height) {
		if (width <= 0 || height <= 0) {
			throw new IllegalArgumentException("width and height must be positive");
		}
		this.width = width;
		this.height = height;
		this.image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
		this.pixels = ((DataBufferInt) image.getRaster().getDataBuffer()).getData();
		this.depth = new float[width * height];
	}

	public int width() {
		return width;
	}

	public int height() {
		return height;
	}

	public BufferedImage image() {
		return image;
	}

	public void clear(int argb) {
		Arrays.fill(pixels, argb);
		Arrays.fill(depth, 0f);
	}

	public void setPixel(int x, int y, float invW, int argb) {
		if (x < 0 || x >= width || y < 0 || y >= height) {
			return;
		}
		int index = y * width + x;
		if (invW < depth[index]) {
			return;
		}
		depth[index] = invW;
		pixels[index] = argb;
	}

	public void drawLine(int x0, int y0, float invW0, int x1, int y1, float invW1, int argb) {
		int steps = Math.max(Math.abs(x1 - x0), Math.abs(y1 - y0));
		if (steps == 0) {
			setPixel(x0, y0, invW0, argb);
			return;
		}
		float xStep = (x1 - x0) / (float) steps;
		float yStep = (y1 - y0) / (float) steps;
		float wStep = (invW1 - invW0) / steps;
		float x = x0;
		float y = y0;
		float w = invW0;
		for (int i = 0; i <= steps; i++) {
			setPixel(Math.round(x), Math.round(y), w, argb);
			x += xStep;
			y += yStep;
			w += wStep;
		}
	}

	public float depthAt(int x, int y) {
		if (x < 0 || x >= width || y < 0 || y >= height) {
			throw new IllegalArgumentException("pixel out of bounds");
		}
		return depth[y * width + x];
	}
}
