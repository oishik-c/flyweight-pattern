package com.flyweight.trees.domain;

import java.text.DecimalFormat;

public class TreeType {
    private final String name;
    private final String color;
    private final String texture;

    public TreeType(String name, String color, String texture) {
        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    public void draw(String canvas, Double x, Double y){
        DecimalFormat df = new DecimalFormat("##,###.##");
        System.out.println("Drawing a " + name + " tree on " + canvas + " at position (" + df.format(x) + ", " + df.format(y) + ")");
    }
}
