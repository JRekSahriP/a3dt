package org.jreksahrip.a3dt.input;

import org.jreksahrip.a3dt.math.Vec3;
import org.jreksahrip.a3dt.scene.Camera;

public final class OrbitController {
	private static final float MIN_PITCH = -89f;
	private static final float MAX_PITCH = 89f;
	private static final float MIN_DISTANCE = 0.5f;
	private static final float MAX_DISTANCE = 500f;

	private final Camera camera;
	private Vec3 target;
	private float distance;
	private float yawDegrees;
	private float pitchDegrees;

	public OrbitController(Camera camera) {
		if (camera == null) {
			throw new IllegalArgumentException("camera must not be null");
		}
		this.camera = camera;
		this.target = camera.target();
		Vec3 offset = camera.eye().sub(target);
		float length = offset.length();
		this.distance = length > 0f ? length : 5f;
		this.yawDegrees = (float) Math.toDegrees(Math.atan2(offset.x, offset.z));
		float sine = Math.max(-1f, Math.min(1f, offset.y / this.distance));
		this.pitchDegrees = clamp((float) Math.toDegrees(Math.asin(sine)), MIN_PITCH, MAX_PITCH);
		apply();
	}

	public Camera camera() {
		return camera;
	}

	public Vec3 target() {
		return target;
	}

	public float distance() {
		return distance;
	}

	public float yawDegrees() {
		return yawDegrees;
	}

	public float pitchDegrees() {
		return pitchDegrees;
	}

	public OrbitController target(Vec3 target) {
		if (target == null) {
			throw new IllegalArgumentException("target must not be null");
		}
		this.target = target;
		apply();
		return this;
	}

	public OrbitController rotate(float deltaYawDegrees, float deltaPitchDegrees) {
		yawDegrees = normalizeAngle(yawDegrees + deltaYawDegrees);
		pitchDegrees = clamp(pitchDegrees + deltaPitchDegrees, MIN_PITCH, MAX_PITCH);
		apply();
		return this;
	}

	public OrbitController zoom(float factor) {
		if (!(factor > 0f) || Float.isInfinite(factor)) {
			throw new IllegalArgumentException("factor must be positive and finite");
		}
		distance = clamp(distance * factor, MIN_DISTANCE, MAX_DISTANCE);
		apply();
		return this;
	}

	public OrbitController apply() {
		double yaw = Math.toRadians(yawDegrees);
		double pitch = Math.toRadians(pitchDegrees);
		float horizontal = (float) (distance * Math.cos(pitch));
		float x = (float) (horizontal * Math.sin(yaw));
		float y = (float) (distance * Math.sin(pitch));
		float z = (float) (horizontal * Math.cos(yaw));
		camera.eye(target.add(new Vec3(x, y, z)));
		camera.target(target);
		return this;
	}

	private static float clamp(float value, float min, float max) {
		if (value < min) {
			return min;
		}
		if (value > max) {
			return max;
		}
		return value;
	}

	private static float normalizeAngle(float degrees) {
		float normalized = degrees % 360f;
		if (normalized >= 180f) {
			normalized -= 360f;
		}
		if (normalized < -180f) {
			normalized += 360f;
		}
		return normalized;
	}
}
