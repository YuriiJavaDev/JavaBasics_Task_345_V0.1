### You're working on an interactive drawing application. In this application, every shape needs to know how to display itself on the canvas. You want all shapes, regardless of type, to be able to be "asked" to draw themselves in a universal way.

#### - First, define a universal drawing contract called Drawable that includes a single action: draw(), which returns nothing. Then, create a concrete shape called Circle. This Circle must clearly understand how to fulfill the Drawable contract, and when calling draw(), it must declare: "Drawing a circle."

#### - Now, in your main program, imagine you have a universal drawing tool that can hold *any* object that meets the Drawable contract. Assign this tool the Circle you just created. Then, tell your tool to draw(). The message "Drawing a circle" should appear on the screen.

```java
public class DrawingLauncherApp {
    public static void main(String[] args) {
        // Declare a variable of the generic Drawable interface type — "drawing tool"
        Drawable tool = new Circle(); // Assign it a specific shape — a circle

        // Call the draw() method through the interface variable
        tool.draw(); // Expected output: "Drawing a circle"
    }
}
```
