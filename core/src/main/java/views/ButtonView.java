package views;

// Импортируем Texture для загрузки фонового изображения кнопки
import com.badlogic.gdx.graphics.Texture;
// Импортируем BitmapFont для отрисовки надписи на кнопке
import com.badlogic.gdx.graphics.g2d.BitmapFont;
// Импортируем GlyphLayout для вычисления размеров и центрирования надписи
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
// Импортируем SpriteBatch для вывода графики кнопки в окне игры
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

// Класс ButtonView отвечает за создание и отображение интерактивных кнопок (с текстом и без)
public class ButtonView extends View {

    // Текстура фонового изображения кнопки
    private Texture texture;

    // Шрифт текста кнопки
    private BitmapFont bitmapFont;

    // Надпись на кнопке
    private String text;

    // Координата X для отцентрированного текста кнопки
    private float textX;

    // Координата Y для отцентрированного текста кнопки
    private float textY;

    // Конструктор 1: кнопка с текстом и фоновой картинкой
    public ButtonView(float x, float y, float width, float height, BitmapFont font, String texturePath, String text) {

        // Вызываем перегруженный конструктор родителя View с позицией и размерами
        super(x, y, width, height);

        // Сохраняем текст надписи
        this.text = text;

        // Сохраняем переданный шрифт
        this.bitmapFont = font;

        // Загружаем текстуру фонового изображения кнопки
        texture = new Texture(texturePath);

        // Рассчитываем размеры надписи для точного центрирования
        GlyphLayout glyphLayout = new GlyphLayout(bitmapFont, text);
        float textWidth = glyphLayout.width;
        float textHeight = glyphLayout.height;

        // Рассчитываем отцентрированную координату X для текста
        textX = x + (width - textWidth) / 2;

        // Рассчитываем отцентрированную координату Y для текста
        textY = y + (height + textHeight) / 2;
    }

    // Конструктор 2: иконка-кнопка без текста (например, кнопка паузы)
    public ButtonView(float x, float y, float width, float height, String texturePath) {

        // Вызываем перегруженный конструктор родителя View с позицией и размерами
        super(x, y, width, height);

        // Загружаем текстуру иконки кнопки по переданному пути
        texture = new Texture(texturePath);
    }

    // Метод обновления текста кнопки и пересчета координат его центрирования
    public void setText(String text) {

        // Обновляем строку надписи кнопки
        this.text = text;

        // Если у кнопки есть шрифт — пересчитываем позицию текста
        if (bitmapFont != null) {

            // Рассчитываем размеры надписи для точного центрирования
            GlyphLayout glyphLayout = new GlyphLayout(bitmapFont, text);

            // Получаем ширину текста
            float textWidth = glyphLayout.width;

            // Получаем высоту текста
            float textHeight = glyphLayout.height;

            // Вычисляем отцентрированную координату X
            textX = x + (width - textWidth) / 2;

            // Вычисляем отцентрированную координату Y
            textY = y + (height + textHeight) / 2;
        }
    }

    // Переопределенный метод отрисовки кнопки на экране
    @Override
    public void draw(SpriteBatch batch) {

        // Отрисовываем фон/иконку кнопки
        batch.draw(texture, x, y, width, height);

        // Если задан шрифт и текст — отрисовываем надпись поверх кнопки
        if (bitmapFont != null) {
            bitmapFont.draw(batch, text, textX, textY);
        }
    }

    // Переопределенный метод очистки выделенных ресурсов из оперативной/видеопамяти
    @Override
    public void dispose() {

        // Освобождаем память от загруженной текстуры
        texture.dispose();

        // Если у кнопки есть шрифт — освобождаем и его
        if (bitmapFont != null) {
            bitmapFont.dispose();
        }
    }
}
