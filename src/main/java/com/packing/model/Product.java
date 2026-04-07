package com.packing.model;

public class Product {
    private final String name;
    private final int l, b, h, q;

    public Product(String name, int l, int b, int h, int q) {
        this.name = name;
        this.l = l;
        this.b = b;
        this.h = h;
        this.q = q;
    }

    public int getL() {
        return l;
    }

    public int getB() {
        return b;
    }

    public int getH() {
        return h;
    }

    public int getQ() {
        return q;
    }

    public String getName() {
        return name;
    }

    public double getVolume() {
        return l * b * h * q;
    }
}
