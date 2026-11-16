
package com.tanks.model;

public class HeavyTank extends Tank {

    public HeavyTank(String name, Position position) {
        super(name, position, 150, 10, 1);
    }

    @Override
    public int getDamage() {
        return 60;
    }

    @Override
    public String getType() {
        return "Heavy";
    }
}
