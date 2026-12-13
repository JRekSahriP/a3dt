package org.jreksahrip.a3dt.render;

import java.util.List;

import org.jreksahrip.a3dt.math.Mat4;
import org.jreksahrip.a3dt.math.Vec3;
import org.jreksahrip.a3dt.math.Vec4;
import org.jreksahrip.a3dt.scene.Camera;
import org.jreksahrip.a3dt.scene.Light;
import org.jreksahrip.a3dt.scene.Lines;
import org.jreksahrip.a3dt.scene.Material;
import org.jreksahrip.a3dt.scene.Mesh;
import org.jreksahrip.a3dt.scene.Scene;
import org.jreksahrip.a3dt.scene.SceneNode;

public final class Renderer {
	private static final Material DEFAULT_MATERIAL = new Material();

	public void render(Scene scene, Camera camera, Framebuffer framebuffer) {
		float aspect = framebuffer.width() / (float) framebuffer.height();
		Mat4 viewProjection = camera.projectionMatrix(aspect).multiply(camera.viewMatrix());
		framebuffer.clear(scene.background());
		Rasterizer rasterizer = new Rasterizer(framebuffer);
		renderNode(scene.root(), viewProjection, scene.lights(), camera.eye(), framebuffer, rasterizer);
	}

	private void renderNode(SceneNode node, Mat4 viewProjection, List<Light> lights, Vec3 eye, Framebuffer framebuffer, Rasterizer rasterizer) {
		if (!node.visible()) {
			return;
		}
		Mat4 model = node.worldMatrix();
		Mat4 mvp = viewProjection.multiply(model);
		if (node.mesh() != null) {
			renderMesh(node, mvp, model, lights, eye, framebuffer, rasterizer);
		}
		if (node.lines() != null) {
			renderLines(node, mvp, framebuffer);
		}
		for (SceneNode child : node.children()) {
			renderNode(child, viewProjection, lights, eye, framebuffer, rasterizer);
		}
	}

	private void renderMesh(SceneNode node, Mat4 mvp, Mat4 model, List<Light> lights, Vec3 eye, Framebuffer framebuffer, Rasterizer rasterizer) {
		Mesh mesh = node.mesh();
		Material material = node.material() != null ? node.material() : DEFAULT_MATERIAL;
		float[] positions = mesh.positions();
		int[] indices = mesh.indices();
		for (int i = 0; i < indices.length; i += 3) {
			Vec3 la = localVertex(positions, indices[i]);
			Vec3 lb = localVertex(positions, indices[i + 1]);
			Vec3 lc = localVertex(positions, indices[i + 2]);
			Vec3 wa = model.transformPoint(la);
			Vec3 wb = model.transformPoint(lb);
			Vec3 wc = model.transformPoint(lc);
			Vec3 normal = wb.sub(wa).cross(wc.sub(wa));
			if (normal.lengthSquared() == 0f) {
				continue;
			}
			normal = normal.normalize();
			Vec3 centroid = wa.add(wb).add(wc).mul(1f / 3f);
			if (normal.dot(eye.sub(centroid)) <= 0f) {
				continue;
			}
			int argb = FlatShader.shade(normal, material, lights);
			Vec4 ca = mvp.transform(la.toVec4(1f));
			Vec4 cb = mvp.transform(lb.toVec4(1f));
			Vec4 cc = mvp.transform(lc.toVec4(1f));
			if (material.wireframe()) {
				drawSegment(ca, cb, argb, framebuffer);
				drawSegment(cb, cc, argb, framebuffer);
				drawSegment(cc, ca, argb, framebuffer);
			} else {
				drawTriangle(ca, cb, cc, argb, framebuffer, rasterizer);
			}
		}
	}

	private void renderLines(SceneNode node, Mat4 mvp, Framebuffer framebuffer) {
		Material material = node.material() != null ? node.material() : DEFAULT_MATERIAL;
		int argb = FlatShader.color(material.diffuse());
		Lines lines = node.lines();
		float[] positions = lines.positions();
		int[] indices = lines.indices();
		for (int i = 0; i < indices.length; i += 2) {
			Vec4 a = mvp.transform(localVertex(positions, indices[i]).toVec4(1f));
			Vec4 b = mvp.transform(localVertex(positions, indices[i + 1]).toVec4(1f));
			drawSegment(a, b, argb, framebuffer);
		}
	}

	private void drawTriangle(Vec4 a, Vec4 b, Vec4 c, int argb, Framebuffer framebuffer, Rasterizer rasterizer) {
		List<Vec4> polygon = Clipper.clipPolygon(a, b, c);
		for (int i = 1; i + 1 < polygon.size(); i++) {
			projectTriangle(polygon.get(0), polygon.get(i), polygon.get(i + 1), argb, framebuffer, rasterizer);
		}
	}

	private void projectTriangle(Vec4 a, Vec4 b, Vec4 c, int argb, Framebuffer framebuffer, Rasterizer rasterizer) {
		if (a.w <= 0f || b.w <= 0f || c.w <= 0f) {
			return;
		}
		float invWa = 1f / a.w;
		float invWb = 1f / b.w;
		float invWc = 1f / c.w;
		float ax = (a.x * invWa * 0.5f + 0.5f) * framebuffer.width();
		float ay = (0.5f - a.y * invWa * 0.5f) * framebuffer.height();
		float bx = (b.x * invWb * 0.5f + 0.5f) * framebuffer.width();
		float by = (0.5f - b.y * invWb * 0.5f) * framebuffer.height();
		float cx = (c.x * invWc * 0.5f + 0.5f) * framebuffer.width();
		float cy = (0.5f - c.y * invWc * 0.5f) * framebuffer.height();
		rasterizer.triangle(ax, ay, invWa, bx, by, invWb, cx, cy, invWc, argb);
	}

	private void drawSegment(Vec4 a, Vec4 b, int argb, Framebuffer framebuffer) {
		Vec4[] segment = Clipper.clipSegment(a, b);
		if (segment == null) {
			return;
		}
		Vec4 start = segment[0];
		Vec4 end = segment[1];
		if (start.w <= 0f || end.w <= 0f) {
			return;
		}
		float invW0 = 1f / start.w;
		float invW1 = 1f / end.w;
		int x0 = Math.round((start.x * invW0 * 0.5f + 0.5f) * framebuffer.width());
		int y0 = Math.round((0.5f - start.y * invW0 * 0.5f) * framebuffer.height());
		int x1 = Math.round((end.x * invW1 * 0.5f + 0.5f) * framebuffer.width());
		int y1 = Math.round((0.5f - end.y * invW1 * 0.5f) * framebuffer.height());
		framebuffer.drawLine(x0, y0, invW0, x1, y1, invW1, argb);
	}

	private static Vec3 localVertex(float[] positions, int index) {
		int base = index * 3;
		return new Vec3(positions[base], positions[base + 1], positions[base + 2]);
	}
}
