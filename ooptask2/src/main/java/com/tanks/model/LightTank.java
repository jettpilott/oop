
package com.tanks.model;

public class LightTank extends Tank {

    public LightTank(String name, Position position) {
        super(name, position, 80, 15, 3);
    }

    @Override
    public int getDamage() {
        return 30;
    }

    @Override
    public String getType() {
        return "Light";
    }
}
