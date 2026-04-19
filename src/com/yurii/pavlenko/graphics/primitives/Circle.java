package com.yurii.pavlenko.graphics.primitives;

import com.yurii.pavlenko.graphics.contracts.Drawable;

/**
 * A concrete circular shape that knows how to draw itself.
 */
public class Circle implements Drawable {

    /**
     * Fulfills the Drawable contract by providing specific drawing feedback.
     */
    @Override
    public void draw() {
        System.out.println("Drawing a circle.");
    }
}