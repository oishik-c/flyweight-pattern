package com.flyweight.trees.domain;

import java.text.DecimalFormat;

public class ConcreteTree {
    private final double x;
    private final double y;
    private final String name;
    private final String color;
    private final String texture;

    public ConcreteTree(double x, double y, String name, String color, String texture) {
        this.x = x;
        this.y = y;
        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    public void draw(String canvas){
        DecimalFormat df = new DecimalFormat("##,###.##");
        System.out.println("Drawing a " + name + " tree on " + canvas + " at position (" + df.format(x) + ", " + df.format(y) + ")");
    }
}
