package com.flyweight.trees;

import com.flyweight.trees.domain.Forest;
import java.util.Random;

public class TestForestFlyweight {
    public static void main(String[] args) {
        Forest forest = new Forest();
        Random random = new Random();

//        Add new trees
        for (int i = 0; i < 50; i++) {
            forest.plantTree(random.nextDouble()*100, random.nextDouble()*100, "Birch", "White", "Smooth");
        }

        for (int i = 0; i < 50; i++) {
            forest.plantTree(random.nextDouble()*100, random.nextDouble()*100, "Oak", "Brown", "Streaky");
        }

        for (int i = 0; i < 50; i++) {
            forest.plantTree(random.nextDouble()*100, random.nextDouble()*100, "Mango", "Green", "Fruity");
        }

        forest.draw("Canvas Oishik");
    }
}
