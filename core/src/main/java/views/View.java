package views;

// Импортируем SpriteBatch для отрисовки графических элементов UI
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
// Импортируем интерфейс Disposable для очистки выделенных ресурсов памяти LibGDX
import com.badlogic.gdx.utils.Disposable;

// Класс View — базовый родительский класс для всех элементов пользовательского интерфейса (UI)
public class View implements Disposable {

    // Координата X расположения UI-элемента на экране
    public float x;

    // Координата Y расположения UI-элемента на экране
    public float y;

    // Ширина UI-элемента в пикселях
    public float width;

    // Высота UI-элемента в пикселях
    public float height;

    // Конструктор класса View: инициализирует начальные координаты расположения
    public View(float x, float y) {

        // Сохраняем координату X элемента
        this.x = x;

        // Сохраняем координату Y элемента
        this.y = y;
    }

    // Перегруженный конструктор с позицией (x, y) и размерами (width, height)
    public View(float x, float y, float width, float height) {

        // Вызываем первичный конструктор View(x, y)
        this(x, y);

        // Устанавливаем ширину элемента
        this.width = width;

        // Устанавливаем высоту элемента
        this.height = height;
    }

    // Метод проверки: попадает ли точка касания/клика (tx, ty) в область данного UI-элемента
    public boolean isHit(float tx, float ty) {

        // Проверяем, что X клика находится между левым и правым краем И Y клика — между нижним и верхним краем
        return (tx >= x && tx <= x + width && ty >= y && ty <= y + height);
    }

    // Метод отрисовки UI-элемента на экране (переопределяется в дочерних классах)
    public void draw(SpriteBatch batch) {

        // Базовая реализация отрисовки по умолчанию
    }

    // Переопределенный метод очистки ресурсов из оперативной/видеопамяти
    @Override
    public void dispose() {

        // Базовая реализация очистки ресурсов
    }
}
