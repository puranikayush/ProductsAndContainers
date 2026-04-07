package com.packing.model;

public class Container implements Comparable<Container> {
    public String getType() {
        return type;
    }

    private final String type;
    private final int l, b, h;

    public Container(String type, int l, int b, int h) {
        this.type = type;
        this.l = l;
        this.b = b;
        this.h = h;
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

    public double getVolume() {
        return this.l * this.b * this.h;
    }

    @Override
    public int compareTo(Container o) {
        return Double.compare(this.getVolume(), o.getVolume());
    }
}
