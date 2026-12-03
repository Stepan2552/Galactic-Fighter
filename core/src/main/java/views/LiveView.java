package views;

// Импортируем класс Texture для загрузки иконки сердечка
import com.badlogic.gdx.graphics.Texture;
// Импортируем SpriteBatch для отрисовки спрайтов сердечек
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
// Импортируем класс ресурсов GameResources для доступа к пути картинки сердечка
import com.GF.game.GameResources;

// Класс LiveView управляет отображением оставшихся жизней игрока в виде иконок сердечек на панели UI
public class LiveView extends View {

    // Текстура графической иконки сердечка
    private Texture texture;

    // Расстояние (отступ) в пикселях между соседними сердечками
    private final int livePadding = 6;

    // Текущее количество жизней для отрисовки
    private int leftLives;

    // Конструктор: принимаем начальные координаты (x, y) самого левого сердечка
    public LiveView(float x, float y) {

        // Вызываем конструктор родительского класса View
        super(x, y);

        // Загружаем текстуру сердечка по пути из ресурсов
        texture = new Texture(GameResources.LIVE_IMG_PATH);

        // Устанавливаем ширину элемента равной реальной ширине текстуры
        this.width = texture.getWidth();

        // Устанавливаем высоту элемента равной реальной высоте текстуры
        this.height = texture.getHeight();

        // По умолчанию инициализируем 0 жизней
        leftLives = 0;
    }

    // Сеттер количества жизней для отображения
    public void setLeftLives(int leftLives) {

        // Обновляем значение оставшихся жизней
        this.leftLives = leftLives;
    }

    // Переопределенный метод отрисовки сердечек на панели
    @Override
    public void draw(SpriteBatch batch) {

        // Если жизней больше 0 — отрисовываем ЦЕНТРАЛЬНОЕ сердечко
        if (leftLives > 0) batch.draw(texture, x + (texture.getWidth() + livePadding), y, width, height);

        // Если жизней больше 1 — отрисовываем ЛЕВОЕ сердечко
        if (leftLives > 1) batch.draw(texture, x, y, width, height);

        // Если жизней больше 2 — отрисовываем ПРАВОЕ сердечко
        if (leftLives > 2) batch.draw(texture, x + 2 * (texture.getWidth() + livePadding), y, width, height);
    }

    // Переопределенный метод очистки текстуры из памяти видеокарты
    @Override
    public void dispose() {

        // Освобождаем память от текстуры сердечка
        texture.dispose();
    }
}
