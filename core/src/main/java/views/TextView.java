package views;

// Импортируем BitmapFont для отрисовки текстовых символов
import com.badlogic.gdx.graphics.g2d.BitmapFont;
// Импортируем GlyphLayout для вычисления размеров текста в пикселях
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
// Импортируем SpriteBatch для вывода текста на экран
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

// Класс TextView предназначен для отображения текстовой информации (счета, надписей) на экране
public class TextView extends View {

    // Растровый шрифт BitmapFont для отрисовки текста (доступен в наследниках)
    protected BitmapFont font;

    // Текстовая строка для отображения (доступна в наследниках)
    protected String text;

    // Первый конструктор: принимает шрифт и координаты установки
    public TextView(BitmapFont font, float x, float y) {

        // Вызываем конструктор родительского класса View для сохранения координат (x, y)
        super(x, y);

        // Сохраняем переданный растровый шрифт
        this.font = font;

        // По умолчанию выставляем пустую строку
        this.text = "";
    }

    // Второй конструктор: принимает шрифт, координаты и начальный текст
    public TextView(BitmapFont font, float x, float y, String text) {

        // Вызываем первый конструктор текущего класса
        this(font, x, y);

        // Устанавливаем и измеряем переданный текст
        setText(text);
    }

    // Метод установки/обновления текста и автоматического пересчета его ширины и высоты
    public void setText(String text) {

        // Сохраняем новый текст
        this.text = text;

        // Используем GlyphLayout для измерения пиксельных размеров надписи
        GlyphLayout glyphLayout = new GlyphLayout(font, text);

        // Сохраняем измеренную ширину текста
        width = glyphLayout.width;

        // Сохраняем измеренную высоту текста
        height = glyphLayout.height;
    }

    // Переопределенный метод отрисовки текста на экране
    @Override
    public void draw(SpriteBatch batch) {

        // Отрисовываем текст шрифтом font в координатах (x, y)
        font.draw(batch, text, x, y);
    }

    // Переопределенный метод очистки ресурсов шрифта из памяти
    @Override
    public void dispose() {

        // Освобождаем память от шрифта
        font.dispose();
    }
}
