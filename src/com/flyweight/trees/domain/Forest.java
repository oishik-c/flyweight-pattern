package com.flyweight.trees.domain;

import java.util.ArrayList;

public class Forest {
    public ArrayList<Tree> trees;

    public Forest(){
        trees = new ArrayList<>();
    }

    public Tree plantTree(double x, double y, String name, String color, String texture){
//        Access type using TreeFactory class and then create new extrinsic Tree object and store
        TreeType type = TreeFactory.getTreeType(name, color, texture);
        Tree tree = new Tree(x, y, type);
        trees.add(tree);
        return tree;
    }

    public void draw(String canvas){
        for (Tree tree:trees){
            tree.draw(canvas);
        }
    }
}
