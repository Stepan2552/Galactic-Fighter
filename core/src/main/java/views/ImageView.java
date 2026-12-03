package views;

// Импортируем класс Texture для хранения графических изображений
import com.badlogic.gdx.graphics.Texture;
// Импортируем SpriteBatch для отрисовки текстуры в графическом окне LibGDX
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

// Класс ImageView предназначен для отображения статических графических элементов UI (подложек, картинок)
public class ImageView extends View {

    // Текстура графического изображения
    public Texture texture;

    // Конструктор: создает изображение в позициях (x, y) по пути к файлу картинки imagePath
    public ImageView(float x, float y, String imagePath) {

        // Вызываем конструктор родительского класса View для сохранения координат (x, y)
        super(x, y);

        // Загружаем текстуру по переданному пути к файлу
        texture = new Texture(imagePath);

        // Устанавливаем ширину элемента равной реальной ширине загруженной картинки в пикселях
        this.width = texture.getWidth();

        // Устанавливаем высоту элемента равной реальной высоте загруженной картинки в пикселях
        this.height = texture.getHeight();
    }

    // Переопределенный метод отрисовки изображения на экране
    @Override
    public void draw(SpriteBatch batch) {

        // Отрисовываем текстуру в координатах (x, y) с заданной шириной и высотой
        batch.draw(texture, x, y, width, height);
    }

    // Переопределенный метод очистки выделенных ресурсов из памяти видеокарты
    @Override
    public void dispose() {

        // Освобождаем память от загруженной текстуры
        texture.dispose();
    }
}
