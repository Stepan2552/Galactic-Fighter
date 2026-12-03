package views;

// Импортируем класс Texture для загрузки фоновой картинки
import com.badlogic.gdx.graphics.Texture;
// Импортируем SpriteBatch для отрисовки текстуры фона на экране
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
// Импортируем настройки игры для доступа к высоте и ширине экрана (SCREEN_HEIGHT, SCREEN_WIDTH)
import com.GF.game.GameSettings;

// Класс MovingBackgroundView описывает плавно скроллящийся бесконечный задний фон космоса
public class MovingBackgroundView extends View {

    // Графическая текстура фонового изображения
    Texture texture;

    // Координата Y для первой копии фоновой картинки
    int texture1Y;

    // Координата Y для второй копии фоновой картинки (идет сразу следом за первой)
    int texture2Y;

    // Скорость смещения фона вниз (в пикселях за кадр)
    int speed = 2;

    // Конструктор: принимает путь к фоновой текстуре
    public MovingBackgroundView(String pathToTexture) {

        // Вызываем конструктор родительского класса View с начальной позицией (0, 0)
        super(0, 0);

        // Первая картинка начинается от нижнего края экрана (Y = 0)
        texture1Y = 0;

        // Вторая картинка начинается ровно над первой на высоте экрана
        texture2Y = GameSettings.SCREEN_HEIGHT;

        // Загружаем текстуру фонового изображения по переданному пути
        texture = new Texture(pathToTexture);
    }

    // Публичный метод сдвига координат фона вниз для создания эффекта бесконечного полета
    public void move() {

        // Смещаем первую картинку вниз на величину speed
        texture1Y -= speed;

        // Смещаем вторую картинку вниз на величину speed
        texture2Y -= speed;

        // Если первая картинка полностью ушла за нижний край экрана
        if (texture1Y <= -GameSettings.SCREEN_HEIGHT) {

            // Телепортируем ее наверх за вторую картинку
            texture1Y = GameSettings.SCREEN_HEIGHT;
        }

        // Если вторая картинка полностью ушла за нижний край экрана
        if (texture2Y <= -GameSettings.SCREEN_HEIGHT) {

            // Телепортируем ее наверх за первую картинку
            texture2Y = GameSettings.SCREEN_HEIGHT;
        }
    }

    // Переопределенный метод отрисовки движущегося фона
    @Override
    public void draw(SpriteBatch batch) {

        // Отрисовываем первую копию текстуры на всю ширину и высоту экрана
        batch.draw(texture, 0, texture1Y, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);

        // Отрисовываем вторую копию текстуры на всю ширину и высоту экрана
        batch.draw(texture, 0, texture2Y, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);
    }

    // Переопределенный метод очистки текстуры фона из памяти видеокарты
    @Override
    public void dispose() {

        // Освобождаем памяти от загруженной текстуры
        texture.dispose();
    }
}
