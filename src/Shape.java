import imlementations.Renderer;

public abstract class Shape {
    protected Renderer renderer;

    protected Shape(Renderer renderer) {
        this.renderer = renderer;
    }


    // Абстрактные методы, функционал которых будем изменять
    abstract void draw();

    abstract void resize(float factor);

}


