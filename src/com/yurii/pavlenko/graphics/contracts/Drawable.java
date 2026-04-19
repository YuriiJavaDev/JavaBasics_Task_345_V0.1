package com.yurii.pavlenko.graphics.contracts;

/**
 * Universal contract for any object that can be rendered on a canvas.
 */
public interface Drawable {
    /**
     * Performs the drawing action for the specific object.
     */
    void draw();
}