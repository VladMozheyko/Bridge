import imlementations.RasterRenderer;
import imlementations.Renderer;
import imlementations.VectorRenderer;


public class Main {


    /*
    Паттерн "Мост"
    1) Создать интерфейс с контрактом на задачи
    2) Создать конкретные реализации контракта
    3) Создать контракт на реализацидю модели
    4) Композицией соеднеить модель с задачей

    ДЗ
    1) Ответить на вопрос почему модели вынесены из пакета models. Что нужно сделать чтобы их вернуть в пакет?
    2) Вдумчиво переписать паттерн
    3) Изменить предметную область паттерна, например, на приготовление кофе
     */

    public static void main(String[] args) {

        Renderer vector = new VectorRenderer();
        Renderer raster = new RasterRenderer();

        Shape circle1 = new Circle(vector, 5);
        Shape circle2 = new Circle(raster, 10);

        circle2.draw();
        circle1.draw();


        Shape triangle = new Triangle(vector);

        triangle.draw();

        Shape triangle2 = new Triangle(raster);
        triangle2.draw();
    }
}