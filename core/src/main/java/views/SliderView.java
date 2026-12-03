package views;

// Импортируем растровый шрифт BitmapFont для вывода подписи слайдера
import com.badlogic.gdx.graphics.g2d.BitmapFont;
// Импортируем SpriteBatch для рисования графических элементов слайдера
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
// Импортируем Texture для фоновой полосы и ползунка
import com.badlogic.gdx.graphics.Texture;
// Импортируем пути к ресурсам картинок из GameResources
import com.GF.game.GameResources;

// Класс SliderView отвечает за интерактивный плавный ползунок (слайдер) для прямого перетаскивания пальцем или мышью
public class SliderView extends View {

    // Заголовок слайдера
    private String label;

    // Текущее значение ползунка в диапазоне от 0.0f до 1.0f
    private float value;

    // Текстовый элемент отображения подписи и процента
    private TextView textView;

    // Текстура фоновой полосы-дорожки ползунка
    private Texture trackTexture;

    // Текстура ручки-ползунка
    private Texture knobTexture;

    // Конструктор слайдера: создает визуальную полосу и настраивает параметры
    public SliderView(float x, float y, float width, float height, BitmapFont font, String label, float initialValue) {

        // Вызываем конструктор класса View
        super(x, y, width, height);

        // Сохраняем заголовок ползунка
        this.label = label;

        // Ограничиваем и устанавливаем начальное значение
        this.value = Math.max(0.0f, Math.min(1.0f, initialValue));

        // Создаем текстовую подпись строго над ползунком с достаточным вертикальным отступом (y + 50)
        textView = new TextView(font, x, y + 50, getFormattedText());

        // Загружаем текстуру полосы-дорожки ползунка
        trackTexture = new Texture(GameResources.BUTTON_LONG_BG_IMG_PATH);

        // Загружаем текстуру перетаскиваемой ручки-ползунка
        knobTexture = new Texture(GameResources.BUTTON_SHORT_BG_IMG_PATH);
    }

    // Вспомогательный метод формирования текста подписи
    private String getFormattedText() {

        // Рассчитываем значение в процентах от 0 до 100%
        int percent = Math.round(value * 100);

        // Возвращаем отформатированную строку
        return label + ": " + percent + "%";
    }

    // Метод установки текущего значения ползунка
    public void setValue(float value) {

        // Ограничиваем значение в диапазоне от 0.0f до 1.0f
        this.value = Math.max(0.0f, Math.min(1.0f, value));

        // Обновляем текст подписи ползунка
        textView.setText(getFormattedText());
    }

    // Метод обновления заголовка слайдера (для локализации)
    public void setLabel(String label) {

        // Обновляем заголовок
        this.label = label;

        // Пересчитываем текстовую строку
        textView.setText(getFormattedText());
    }

    // Геттер текущего значения
    public float getValue() {

        // Возвращаем значение слайдера
        return value;
    }

    // Метод обработки касания и непрерывного перетаскивания ползунка пальцем или мышью
    public boolean handleTouch(float touchX, float touchY, boolean isTouched) {

        // Если экран касается пальца или мыши
        if (isTouched) {

            // Проверяем: попадает ли точка касания в область дорожки слайдера (с удобным запасом по высоте)
            if (touchX >= x - 20 && touchX <= x + width + 20 && touchY >= y - 25 && touchY <= y + 60) {

                // Вычисляем новое относительное значение слайдера от 0.0f до 1.0f
                float newValue = (touchX - (x + 15)) / (width - 30);

                // Применяем новое значение ползунка
                setValue(newValue);

                // Возвращаем true — значение слайдера изменилось
                return true;
            }
        }

        // Возвращаем false — касания слайдера не было
        return false;
    }

    // Переопределенный метод отрисовки слайдера
    @Override
    public void draw(SpriteBatch batch) {

        // Рисуем текстовую подпись с процентами над ползунком
        textView.draw(batch);

        // Рисуем фоновую полосу-дорожку ползунка
        batch.draw(trackTexture, x, y, width, 16);

        // Вычисляем X-координату центра перетаскиваемой ручки ползунка без захода за края
        float knobX = x + value * (width - 30);

        // Рисуем ручку ползунка поверху дорожки
        batch.draw(knobTexture, knobX, y - 6, 30, 28);
    }

    // Переопределенный метод очистки выделенных ресурсов из памяти
    @Override
    public void dispose() {

        // Освобождаем память от текстуры дорожки
        trackTexture.dispose();

        // Освобождаем память от текстуры ручки
        knobTexture.dispose();

        // Освобождаем ресурсы текстового поля
        textView.dispose();
    }
}
