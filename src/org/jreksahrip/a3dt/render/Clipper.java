package org.jreksahrip.a3dt.render;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.jreksahrip.a3dt.math.Vec4;

public final class Clipper {
	private Clipper() {}

	public static List<Vec4> clipPolygon(Vec4... vertices) {
		List<Vec4> polygon = new ArrayList<>(Arrays.asList(vertices));
		for (int plane = 0; plane < 6 && !polygon.isEmpty(); plane++) {
			polygon = clip(polygon, plane);
		}
		return polygon;
	}

	public static Vec4[] clipSegment(Vec4 a, Vec4 b) {
		float t0 = 0f;
		float t1 = 1f;
		for (int plane = 0; plane < 6; plane++) {
			float da = distance(plane, a);
			float db = distance(plane, b);
			if (da < 0f && db < 0f) {
				return null;
			}
			if (da >= 0f && db >= 0f) {
				continue;
			}
			float t = da / (da - db);
			if (da < 0f) {
				t0 = Math.max(t0, t);
			} else {
				t1 = Math.min(t1, t);
			}
		}
		if (t0 > t1) {
			return null;
		}
		return new Vec4[] { lerp(a, b, t0), lerp(a, b, t1) };
	}

	private static List<Vec4> clip(List<Vec4> polygon, int plane) {
		List<Vec4> output = new ArrayList<>();
		int count = polygon.size();
		for (int i = 0; i < count; i++) {
			Vec4 current = polygon.get(i);
			Vec4 next = polygon.get((i + 1) % count);
			float currentDistance = distance(plane, current);
			float nextDistance = distance(plane, next);
			boolean currentInside = currentDistance >= 0f;
			boolean nextInside = nextDistance >= 0f;
			if (currentInside) {
				output.add(current);
			}
			if (currentInside != nextInside) {
				float t = currentDistance / (currentDistance - nextDistance);
				output.add(lerp(current, next, t));
			}
		}
		return output;
	}

	private static float distance(int plane, Vec4 v) {
		switch (plane) {
			case 0:
				return v.x + v.w;
			case 1:
				return -v.x + v.w;
			case 2:
				return v.y + v.w;
			case 3:
				return -v.y + v.w;
			case 4:
				return v.z + v.w;
			default:
				return -v.z + v.w;
		}
	}

	private static Vec4 lerp(Vec4 a, Vec4 b, float t) {
		return new Vec4(
			a.x + (b.x - a.x) * t,
			a.y + (b.y - a.y) * t,
			a.z + (b.z - a.z) * t,
			a.w + (b.w - a.w) * t
		);
	}
}
