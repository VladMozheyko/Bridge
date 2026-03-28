import imlementations.Renderer;

public class Circle extends Shape {

    private float radius;
    protected Circle(Renderer renderer, float radius) {
        super(renderer);
        this.radius = radius;
    }

    @Override
    void draw() {
        renderer.render();
    }

    @Override
    void resize(float factor) {
        radius *=factor;
    }
}
