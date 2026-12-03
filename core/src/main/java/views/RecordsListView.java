package views;

// Импортируем класс BitmapFont для работы со шрифтом
import com.badlogic.gdx.graphics.g2d.BitmapFont;
// Импортируем GlyphLayout для центрирования таблицы рекордов по ширине
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
// Импортируем настройки игры GameSettings для ширины экрана
import com.GF.game.GameSettings;
// Импортируем динамический список ArrayList для таблицы рекордов
import java.util.ArrayList;

// Класс RecordsListView выводит отсортированный список лучших результатов (рекордов)
public class RecordsListView extends TextView {

    // Конструктор: принимает шрифт и координату Y для размещения таблицы рекордов
    public RecordsListView(BitmapFont font, float y) {

        // Вызываем конструктор родителя TextView
        super(font, 0, y, "");
    }

    // Метод установки и форматирования результатов рекордов из списка
    public void setRecords(ArrayList<Integer> recordsList) {

        // Если список рекордов равен null — создаем пустой список
        if (recordsList == null) {

            // Инициализируем пустой список
            recordsList = new ArrayList<>();
        }

        // Обнуляем исходную строку текста
        text = "";

        // Определяем количество отображаемых строк (максимум 5 лучших результатов)
        int countOfRows = Math.min(recordsList.size(), 5);

        // Проходим циклом и формируем нумерованный список рекордов с переносом строки
        for (int i = 0; i < countOfRows; i++) {

            // Добавляем номер строки и значение очков
            text += (i + 1) + ". - " + recordsList.get(i) + "\n";
        }

        // Измеряем ширину сформированного текста с помощью GlyphLayout
        GlyphLayout glyphLayout = new GlyphLayout(font, text);

        // Центрируем таблицу рекордов ровно по центру экрана по горизонтали
        x = (GameSettings.SCREEN_WIDTH - glyphLayout.width) / 2;
    }
}
