package com.packing.service;

import com.packing.model.Container;
import com.packing.model.Product;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class PackingService {
    public String findBestContainer(List<Product> products, List<Container> containers) {
        //sort containers SMALL->LARGE
        Collections.sort(containers);

        double totalProductsVolume = products.stream().mapToDouble(Product::getVolume).sum();

        for (Container container : containers) {
            if (canFitProducts(products, container) && container.getVolume() >= totalProductsVolume)
                return container.getType();
        }

        return "No Container Found";
    }

    private boolean canFitProducts(List<Product> products, Container container) {
        for (Product product : products) {
            int[] pDims = {product.getL(), product.getB(), product.getH()};
            int[] cDims = {container.getL(), container.getB(), container.getH()};
            Arrays.sort(pDims);
            Arrays.sort(cDims);
            if (pDims[0] > cDims[0] || pDims[1] > cDims[1] || pDims[2] > cDims[2]) return false;
        }
        return true;
    }
}
