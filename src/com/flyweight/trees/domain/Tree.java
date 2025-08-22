package com.flyweight.trees.domain;

public class Tree {
    public double x;
    public double y;
    public TreeType type;

    public Tree(double x, double y, TreeType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public void draw(String canvas){
        type.draw(canvas, this.x, this.y);
    }
}
