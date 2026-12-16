package animations;

import javafx.animation.AnimationTimer;
import javafx.fxml.FXML;
import javafx.scene.AmbientLight;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.PointLight;
import javafx.scene.SceneAntialiasing;
import javafx.scene.SubScene;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.shape.Cylinder;
import javafx.scene.shape.Sphere;
import javafx.scene.transform.Rotate;

public class Animation3DController {
    private static final double GROUND = 130;
    private static final double TILE_LENGTH = 600;
    private static final double SPEED = 120;
    private static final double CAMERA_STEP = 5;

    @FXML
    private Pane pane;

    private final Group[] tiles = new Group[7];
    private final Rotate leftLeg = new Rotate(0, Rotate.X_AXIS);
    private final Rotate rightLeg = new Rotate(0, Rotate.X_AXIS);
    private final Rotate leftArm = new Rotate(0, Rotate.X_AXIS);
    private final Rotate rightArm = new Rotate(0, Rotate.X_AXIS);
    private final Group walker = new Group();
    private AnimationTimer animation;

    @FXML
    private void initialize() {
        Group world = new Group();

        for (int i = 0; i < tiles.length; i++) {
            tiles[i] = createTile(i);
            world.getChildren().add(tiles[i]);
        }
        createWalker();
        world.getChildren().add(walker);

        AmbientLight ambient = new AmbientLight(Color.color(0.65, 0.65, 0.65));
        PointLight sun = new PointLight(Color.web("#fff4d6"));
        sun.setTranslateX(-450);
        sun.setTranslateY(-700);
        sun.setTranslateZ(-300);
        world.getChildren().addAll(ambient, sun);

        SubScene view = new SubScene(world, 900, 600, true, SceneAntialiasing.BALANCED);
        view.setFill(Color.LIGHTSKYBLUE);
        view.widthProperty().bind(pane.widthProperty());
        view.heightProperty().bind(pane.heightProperty());

        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setNearClip(0.1);
        camera.setFarClip(6000);
        camera.setFieldOfView(42);
        camera.setTranslateZ(-820);
        Rotate cameraYaw = new Rotate(0, Rotate.Y_AXIS);
        Rotate cameraPitch = new Rotate(-13, Rotate.X_AXIS);
        Group cameraRig = new Group(camera);
        cameraRig.setTranslateY(-20);
        cameraRig.setTranslateZ(walker.getTranslateZ());
        cameraRig.getTransforms().addAll(cameraYaw, cameraPitch);
        world.getChildren().add(cameraRig);
        view.setCamera(camera);
        pane.getChildren().add(view);
        pane.setFocusTraversable(true);
        pane.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            switch (event.getCode()) {
                case LEFT:
                    cameraYaw.setAngle(cameraYaw.getAngle() + CAMERA_STEP);
                    break;
                case RIGHT:
                    cameraYaw.setAngle(cameraYaw.getAngle() - CAMERA_STEP);
                    break;
                case UP:
                    cameraPitch.setAngle(Math.max(-75, cameraPitch.getAngle() - CAMERA_STEP));
                    break;
                case DOWN:
                    cameraPitch.setAngle(Math.min(-3, cameraPitch.getAngle() + CAMERA_STEP));
                    break;
                default:
                    return;
            }
            event.consume();
        });

        animation = new AnimationTimer() {
            private long start;

            @Override
            public void handle(long now) {
                if (start == 0) {
                    start = now;
                }
                double seconds = (now - start) / 1_000_000_000.0;
                double loopLength = tiles.length * TILE_LENGTH;
                double distance = (seconds * SPEED) % loopLength;
                for (int i = 0; i < tiles.length; i++) {
                    double position = (i * TILE_LENGTH - distance + 2 * TILE_LENGTH) % loopLength;
                    if (position < 0) {
                        position += loopLength;
                    }
                    tiles[i].setTranslateZ(position - 2 * TILE_LENGTH);
                }

                double stride = Math.sin(seconds * 2 * Math.PI * 1.1);
                leftLeg.setAngle(32 * stride);
                rightLeg.setAngle(-32 * stride);
                leftArm.setAngle(-28 * stride);
                rightArm.setAngle(28 * stride);
                walker.setTranslateY(GROUND - 98 - 4 * Math.abs(stride));
            }
        };
        animation.start();
    }

    void stop() {
        if (animation != null) {
            animation.stop();
        }
    }

    private Group createTile(int index) {
        Group tile = new Group();
        PhongMaterial meadow = material(index % 2 == 0 ? "#65a84d" : "#6eaf53");
        PhongMaterial path = material(index % 2 == 0 ? "#8cc86a" : "#94ce70");
        PhongMaterial trunk = material("#805538");
        PhongMaterial foliage = material(index % 2 == 0 ? "#397c39" : "#4b8e3f");

        Box ground = box(2200, 10, TILE_LENGTH, meadow, 0, GROUND + 5, 0);
        Box grassPath = box(300, 2, TILE_LENGTH, path, 0, GROUND - 1, 0);
        tile.getChildren().addAll(ground, grassPath);

        for (int side : new int[] { -1, 1 }) {
            for (int i = 0; i < 3; i++) {
                double x = side * (320 + ((index * 73 + i * 91) % 310));
                double z = -200 + i * 200;
                Cylinder treeTrunk = new Cylinder(15, 110);
                treeTrunk.setMaterial(trunk);
                treeTrunk.setTranslateX(x);
                treeTrunk.setTranslateY(GROUND - 55);
                treeTrunk.setTranslateZ(z);
                Sphere crown = sphere(62 + (i % 2) * 10, foliage, x, GROUND - 160, z);
                tile.getChildren().addAll(treeTrunk, crown);

                PhongMaterial flower = material(i % 2 == 0 ? "#ffe17b" : "#f6a4b7");
                tile.getChildren().add(sphere(7, flower, side * (190 + i * 25),
                        GROUND - 7, z + 60));
            }
        }
        return tile;
    }

    private void createWalker() {
        PhongMaterial ink = material("#243447");
        PhongMaterial scarf = material("#ee654e");

        walker.setTranslateZ(100);
        walker.getChildren().add(sphere(26, ink, 0, -103, 0));
        walker.getChildren().add(box(13, 75, 13, ink, 0, -42, 0));
        walker.getChildren().add(box(53, 12, 12, ink, 0, -73, 0));
        walker.getChildren().add(box(33, 12, 13, ink, 0, -5, 0));
        walker.getChildren().add(box(35, 10, 20, scarf, 0, -76, 0));
        walker.getChildren().add(box(12, 9, 65, scarf, 0, -74, -36));

        walker.getChildren().addAll(
                limb(-13, 0, 98, ink, leftLeg),
                limb(13, 0, 98, ink, rightLeg),
                limb(-25, -70, 72, ink, leftArm),
                limb(25, -70, 72, ink, rightArm));
    }

    private Group limb(double x, double y, double length, PhongMaterial color, Rotate rotation) {
        Group limb = new Group(box(11, length, 11, color, 0, length / 2, 0));
        limb.setTranslateX(x);
        limb.setTranslateY(y);
        limb.getTransforms().add(rotation);
        return limb;
    }

    private static Box box(double width, double height, double depth, PhongMaterial color,
            double x, double y, double z) {
        Box box = new Box(width, height, depth);
        box.setMaterial(color);
        box.setTranslateX(x);
        box.setTranslateY(y);
        box.setTranslateZ(z);
        return box;
    }

    private static Sphere sphere(double radius, PhongMaterial color, double x, double y, double z) {
        Sphere sphere = new Sphere(radius);
        sphere.setMaterial(color);
        sphere.setTranslateX(x);
        sphere.setTranslateY(y);
        sphere.setTranslateZ(z);
        return sphere;
    }

    private static PhongMaterial material(String color) {
        return new PhongMaterial(Color.web(color));
    }
}
