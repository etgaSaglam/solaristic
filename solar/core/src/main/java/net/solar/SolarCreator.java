package net.solar;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g3d.Attribute;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.TextureAttribute;
import com.badlogic.gdx.graphics.g3d.utils.ModelBuilder;
import com.badlogic.gdx.math.Vector3;

public class SolarCreator extends ApplicationAdapter {
    public ModelInstance instance;
    private Model model;
    public float x;
    public float y;
    public float z = 0.0F;

    public SolarCreator(String name, float radius, String texturePath, float x, float y, float z){
        ModelBuilder builder = new ModelBuilder();
        long mask = 17L;
        Texture texture = new Texture(Gdx.files.internal(texturePath));
        Material material = new Material(new Attribute[]{new TextureAttribute(TextureAttribute.createDiffuse(texture))});
        this.model = builder.createSphere(radius, radius, radius, 40, 40, material, mask);
        this.instance = new ModelInstance(this.model);
        this.instance.transform.setTranslation(x, y, z);
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void SPIN(float spinSpeed) {
        this.instance.transform.rotate(Vector3.Y, spinSpeed * Gdx.graphics.getDeltaTime());
    }

    public void dispose() {
        this.model.dispose();
    }
}
