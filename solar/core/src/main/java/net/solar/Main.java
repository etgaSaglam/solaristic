package net.solar;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

public class Main extends Game {
    public static Skin skin;
    public static TextureAtlas atlas;

    public void create() {
        atlas = new TextureAtlas(Gdx.files.internal("skin/clean-crispy-ui.atlas"));
        skin = new Skin(Gdx.files.internal("skin/clean-crispy-ui.json"), atlas);
        this.setScreen(new MainMenuScreen(this));
    }

    public void render() {
        super.render();
    }

    public void dispose() {
        super.dispose();
        skin.dispose();
    }
}
