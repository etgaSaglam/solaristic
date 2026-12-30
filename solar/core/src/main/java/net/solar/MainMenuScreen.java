package net.solar;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;

public class MainMenuScreen extends ScreenAdapter {
    final Main main;
    private final Stage stage;
    private final TextButton button;

    public MainMenuScreen(Main main) {
        this.main = main;
        this.stage = new Stage();
        Gdx.input.setInputProcessor(this.stage);
        Table table = new Table();
        table.setFillParent(true);
        this.stage.addActor(table);
        Main.skin = new Skin(Gdx.files.internal("skin/clean-crispy-ui.json"));
        this.button = new TextButton("start", Main.skin);
        table.add(this.button).width(128.0F).height(64.0F);
        this.button.setPosition((float)Gdx.graphics.getWidth() / 2.0F - 128.0F, (float)Gdx.graphics.getHeight() / 2.0F - 64.0F);
    }

    public void render(float v) {
        Gdx.gl.glClearColor(0.1F, 0.1F, 0.1F, 1.0F);
        Gdx.gl.glClear(16384);
        if (this.button.isPressed()) {
            this.main.setScreen(new SimulationScreen(this.main));
        }

        this.stage.act();
        this.stage.draw();
    }

    public void dispose() {
        this.stage.dispose();
    }
}
