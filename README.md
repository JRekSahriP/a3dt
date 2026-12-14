# a3dt

3D software rasterizer and scene graph for Java with a Swing component.

## Requirements
JDK 17+

## Build
```bash
./build.sh
```

## Usage
Add `out/lib/a3dt.jar` to the classpath:

```bash
javac -cp out/lib/a3dt.jar App.java
java -cp out/lib/a3dt.jar:. App
```

Example:
```java
Mesh mesh = new MeshBuilder()
	.addTriangle(new Vec3(-1f, -1f, 0f), new Vec3(1f, -1f, 0f), new Vec3(0f, 1f, 0f))
	.build();

Scene scene = new Scene().background(0xFF202030);
scene.add(new SceneNode(mesh, new Material().diffuse(new Vec3(0.3f, 0.6f, 1f))));
scene.addLight(Light.directional(new Vec3(-1f, -1f, -1f), new Vec3(1f, 1f, 1f), 1f));

Camera camera = new Camera().eye(new Vec3(0f, 0f, 4f)).target(new Vec3(0f, 0f, 0f));

Scene3DPanel panel = new Scene3DPanel(scene, camera);

// frame -> JFrame
frame.add(panel);
panel.start();
```

Controls: drag to orbit, scroll to zoom.
