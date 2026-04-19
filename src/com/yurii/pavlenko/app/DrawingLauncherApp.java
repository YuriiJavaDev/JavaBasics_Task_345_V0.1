package com.yurii.pavlenko.app;

import com.yurii.pavlenko.graphics.contracts.Drawable;
import com.yurii.pavlenko.graphics.primitives.Circle;

/**
 * Demonstrates the use of the Drawable interface as a universal tool.
 */
public class DrawingLauncherApp {

    public static void main(String[] args) {
        // The "tool" is defined by the interface, not the concrete class
        Drawable tool = new Circle();

        // The tool doesn't need to know it's a circle, only that it can draw
        tool.draw();
    }
}