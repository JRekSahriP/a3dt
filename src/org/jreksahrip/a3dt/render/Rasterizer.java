package org.jreksahrip.a3dt.render;

public final class Rasterizer {
	private final Framebuffer framebuffer;

	public Rasterizer(Framebuffer framebuffer) {
		this.framebuffer = framebuffer;
	}

	public void triangle(float x0, float y0, float invW0, float x1, float y1, float invW1, float x2, float y2, float invW2, int argb) {
		float area = edge(x0, y0, x1, y1, x2, y2);
		if (area == 0f) {
			return;
		}
		float invArea = 1f / area;
		int minX = (int) Math.floor(Math.min(x0, Math.min(x1, x2)));
		int maxX = (int) Math.ceil(Math.max(x0, Math.max(x1, x2)));
		int minY = (int) Math.floor(Math.min(y0, Math.min(y1, y2)));
		int maxY = (int) Math.ceil(Math.max(y0, Math.max(y1, y2)));
		for (int y = minY; y <= maxY; y++) {
			for (int x = minX; x <= maxX; x++) {
				float sampleX = x + 0.5f;
				float sampleY = y + 0.5f;
				float w0 = edge(x1, y1, x2, y2, sampleX, sampleY);
				float w1 = edge(x2, y2, x0, y0, sampleX, sampleY);
				float w2 = edge(x0, y0, x1, y1, sampleX, sampleY);
				if (area > 0f) {
					if (w0 < 0f || w1 < 0f || w2 < 0f) {
						continue;
					}
				} else {
					if (w0 > 0f || w1 > 0f || w2 > 0f) {
						continue;
					}
				}
				float invW = (w0 * invW0 + w1 * invW1 + w2 * invW2) * invArea;
				framebuffer.setPixel(x, y, invW, argb);
			}
		}
	}

	private static float edge(float ax, float ay, float bx, float by, float cx, float cy) {
		return (bx - ax) * (cy - ay) - (by - ay) * (cx - ax);
	}
}
