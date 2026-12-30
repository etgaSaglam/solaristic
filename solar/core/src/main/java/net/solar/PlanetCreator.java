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
import com.badlogic.gdx.utils.Array;

public class PlanetCreator extends ApplicationAdapter {
    public static Array<ModelInstance> instances = new Array();
    public ModelInstance instance;
    private Model model;
    private float angle = 0.0F;
    public float distanceFromSun;
    public float speed;
    public float x;
    public float y;
    public float z = 0.0F;

    public PlanetCreator(String name, float radius, String texturePath){
        ModelBuilder builder = new ModelBuilder();
        long mask = 17L;
        Texture texture = new Texture(Gdx.files.internal(texturePath));
        Material material = new Material(new Attribute[]{new TextureAttribute(TextureAttribute.createDiffuse(texture))});
        this.model = builder.createSphere(radius, radius, radius, 40, 40, material, mask);
        this.instance = new ModelInstance(this.model);
        instances.add(this.instance);
    }

    public void create(String name, float radius, String texturePath) {

    }

    public void TURN_AROUND(float distanceFromSun, float speed) {
        this.distanceFromSun = distanceFromSun;
        this.speed = speed;
        this.angle += speed * Gdx.graphics.getDeltaTime();
        float x = distanceFromSun * (float)Math.cos((double)this.angle);
        float z = distanceFromSun * (float)Math.sin((double)this.angle);
        this.x = x;
        this.z = z;
        this.instance.transform.setToTranslation(x, 0.0F, z);
    }

    public void SPIN(float speed) {
        this.instance.transform.rotate(Vector3.Z, speed * Gdx.graphics.getDeltaTime());
    }

    public void dispose() {
        this.model.dispose();
    }
}

