package net.solar;

import com.badlogic.gdx.graphics.PerspectiveCamera;

public class MyCamera extends PerspectiveCamera {
    float x;
    float z;

    public MyCamera(float fieldOfView, float viewportWidth, float viewportHeight) {
        this.position.set(125.0F, 84.0F, 7.0F);
        this.lookAt(0.0F, 0.0F, 0.0F);
        this.near = 0.1F;
        this.far = 1000.0F;
        this.fieldOfView = fieldOfView;
        this.viewportWidth = viewportWidth;
        this.viewportHeight = viewportHeight;
        this.update();
    }

    public void FOLLOW(PlanetCreator planet) {
        this.x = planet.x + 10.0F;
        this.z = planet.z + 10.0F;
        this.position.set(this.x, 0.0F, this.z);
        this.lookAt(planet.x, planet.y, planet.z);
    }

    public void FOLLOW(SolarCreator solar) {
        this.x = solar.x + 25.0F;
        this.z = solar.z + 25.0F;
        this.position.set(this.x, 0.0F, this.z);
        this.lookAt(solar.x, solar.y, solar.z);
    }
}

