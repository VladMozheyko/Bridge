import imlementations.Renderer;

public class Triangle extends Shape{

    protected Triangle(Renderer renderer) {
        super(renderer);
    }

    @Override
    void draw() {
        renderer.render();
    }

    @Override
    void resize(float factor) {

    }
}
