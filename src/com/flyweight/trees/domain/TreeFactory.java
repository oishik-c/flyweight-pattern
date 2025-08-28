package com.flyweight.trees.domain;

import java.util.HashMap;

public class TreeFactory {
    private static final HashMap<String, TreeType> treeTypeHashMap = new HashMap<>();

    public static TreeType getTreeType(String name, String color, String texture){
        TreeType treeType = treeTypeHashMap.get(name+color+texture);
        if (treeType == null){
            treeType = new TreeType(name, color, texture);
            treeTypeHashMap.put(name+color+texture, treeType);
        }
        return treeType;
    }
}
