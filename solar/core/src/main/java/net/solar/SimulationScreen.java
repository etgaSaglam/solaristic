package net.solar;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g3d.Environment;
import com.badlogic.gdx.graphics.g3d.ModelBatch;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight;
import com.badlogic.gdx.scenes.scene2d.Stage;

public class SimulationScreen extends ScreenAdapter {
    final Main main;
    SpriteBatch spriteBatch;
    BitmapFont font;
    private final SolarCreator sun;
    private final PlanetCreator mercury, venus, earth, mars, jupiter, saturn, uranus, neptune;
    private final Environment environment;
    private final ModelBatch batch;
    private final MyController cameraController;
    private final MyCamera camera;
    private final InputMultiplexer inputMultiplexer;
    private final Stage stage;

    public SimulationScreen(Main main) {
        this.main = main;
        spriteBatch = new SpriteBatch();
        font = new BitmapFont();
        batch = new ModelBatch();

        sun = new SolarCreator("sun", 20.0F, "sun/sun.png",0F, 0F, 0F);
        mercury = new PlanetCreator("mercury", 2.75F, "mercury/mercury.png");
        venus = new PlanetCreator("venus", 3.5F, "venus/venus.png");
        earth = new PlanetCreator("earth", 3.6F, "earth/earth.png");
        mars = new PlanetCreator("mars", 3.3F, "mars/mars.png");
        jupiter = new PlanetCreator("jupiter", 10.0F, "jupiter/jupiter.png");
        saturn = new PlanetCreator("saturn", 9.0F, "saturn/saturn.png");
        uranus = new PlanetCreator("uranus", 5.0F, "uranus/uranus.png");
        neptune = new PlanetCreator("neptune", 5.0F, "neptune/neptune.png");

        environment = new Environment();
        environment.set(new ColorAttribute(ColorAttribute.AmbientLight, 0.4F, 0.4F, 0.4F, 1.0F));
        environment.add((new DirectionalLight()).set(0.8F, 0.8F, 0.8F, -1.0F, -0.8F, -0.2F));

        camera = new MyCamera(67.0F, (float)Gdx.graphics.getWidth(), (float)Gdx.graphics.getHeight());
        camera.update();
        inputMultiplexer = new InputMultiplexer();
        Gdx.input.setInputProcessor(this.inputMultiplexer);
        cameraController = new MyController(this.camera);
        inputMultiplexer.addProcessor(this.cameraController);
        cameraController.update();

        stage = new Stage();
        inputMultiplexer.addProcessor(this.stage);
    }

    private void UPDATE_CAMERA(){
        camera.update();
        cameraController.update();
    }

    private void TURN_ALL_PLANETS (){
        mercury.TURN_AROUND(15.0F, 1.8F);
        venus.TURN_AROUND(20.0F, -1.6F);
        earth.TURN_AROUND(25.0F, 1.4F);
        mars.TURN_AROUND(30.0F, 1.2F);
        jupiter.TURN_AROUND(45.0F, 1.0F);
        saturn.TURN_AROUND(60.0F, 0.8F);
        uranus.TURN_AROUND(70.0F, -0.6F);
        neptune.TURN_AROUND(80.0F, 0.4F);
    }

    public void render(float v) {
        Gdx.gl.glClear(16640);
        Gdx.gl.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
        UPDATE_CAMERA();
        sun.SPIN(24.0F);
        TURN_ALL_PLANETS();
        UPDATE_CAMERA();
        batch.begin(camera);
        batch.render(sun.instance);
        batch.render(PlanetCreator.instances, environment);
        batch.end();
        spriteBatch.begin();
        font.draw(spriteBatch, "XYZ: " + (int)camera.position.x + " " + (int)camera.position.y + " " + (int)camera.position.z, 25.0F, 25.0F);
        spriteBatch.end();
        stage.act();
        stage.draw();
        UPDATE_CAMERA();
    }

    public void dispose() {
        super.dispose();
        batch.dispose();
        stage.dispose();
        spriteBatch.dispose();
    }
}
