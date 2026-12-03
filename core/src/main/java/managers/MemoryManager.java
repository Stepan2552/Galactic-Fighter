package managers;

// Импортируем интерфейс Preferences из LibGDX для сохранения настроек
import com.badlogic.gdx.Preferences;
// Импортируем главный объект Gdx для получения настроек
import com.badlogic.gdx.Gdx;
// Импортируем утилиту Json из LibGDX для сериализации и десериализации списков
import com.badlogic.gdx.utils.Json;
// Импортируем динамический список ArrayList для таблицы рекордов
import java.util.ArrayList;

// Класс MemoryManager отвечает за сохранение и загрузку пользовательских настроек и рекордов в постоянную память
public class MemoryManager {

    // Объект хранилища настроек Preferences с именем области "User saves"
    private static final Preferences preferences = Gdx.app.getPreferences("User saves");

    // Метод сохранения языка приложения ("RU" или "EN")
    public static void saveLanguage(String lang) {

        // Записываем код языка по ключу "language"
        preferences.putString("language", lang);

        // Применяем и сохраняем изменения на диске
        preferences.flush();
    }

    // Метод загрузки кода языка приложения (по умолчанию "EN")
    public static String loadLanguage() {

        // Читаем значение по ключу "language" с дефолтным значением "EN"
        return preferences.getString("language", "EN");
    }

    // Метод сохранения уровня общей громкости
    public static void saveMasterVolume(float vol) {

        // Записываем значение в диапазоне 0.0f - 1.0f
        preferences.putFloat("masterVolume", vol);

        // Сохраняем на диске
        preferences.flush();
    }

    // Метод загрузки уровня общей громкости (по умолчанию 1.0f)
    public static float loadMasterVolume() {

        // Читаем громкость по ключу "masterVolume"
        return preferences.getFloat("masterVolume", 1.0f);
    }

    // Метод сохранения громкости музыки
    public static void saveMusicVolume(float vol) {

        // Записываем значение громкости музыки
        preferences.putFloat("musicVolume", vol);

        // Сохраняем на диске
        preferences.flush();
    }

    // Метод загрузки громкости музыки (по умолчанию 0.8f)
    public static float loadMusicVolume() {

        // Читаем громкость музыки по ключу "musicVolume"
        return preferences.getFloat("musicVolume", 0.8f);
    }

    // Метод сохранения громкости звуковых эффектов
    public static void saveSoundVolume(float vol) {

        // Записываем значение громкости звуковых эффектов
        preferences.putFloat("soundVolume", vol);

        // Сохраняем на диске
        preferences.flush();
    }

    // Метод загрузки громкости звуков (по умолчанию 0.8f)
    public static float loadSoundVolume() {

        // Читаем громкость звуков по ключу "soundVolume"
        return preferences.getFloat("soundVolume", 0.8f);
    }

    // Метод сохранения состояния звуковых эффектов
    public static void saveSoundSettings(boolean isOn) {

        // Записываем булевский флаг в таблицу настроек по ключу "isSoundOn"
        preferences.putBoolean("isSoundOn", isOn);

        // Применяем и сохраняем изменения на диске
        preferences.flush();
    }

    // Метод загрузки состояния звуковых эффектов (по умолчанию true)
    public static boolean loadIsSoundOn() {

        // Читаем логическое значение по ключу "isSoundOn"
        return preferences.getBoolean("isSoundOn", true);
    }

    // Метод сохранения состояния фоновой музыки
    public static void saveMusicSettings(boolean isOn) {

        // Записываем булевский флаг в таблицу настроек по ключу "isMusicOn"
        preferences.putBoolean("isMusicOn", isOn);

        // Применяем и сохраняем изменения на диске
        preferences.flush();
    }

    // Метод загрузки состояния фоновой музыки (по умолчанию true)
    public static boolean loadIsMusicOn() {

        // Читаем логическое значение по ключу "isMusicOn"
        return preferences.getBoolean("isMusicOn", true);
    }

    // Метод сохранения таблицы рекордов в формате JSON-строки
    public static void saveTableOfRecords(ArrayList<Integer> table) {

        // Создаем объект сериализатора Json
        Json json = new Json();

        // Переводим список рекордов в JSON-строку
        String tableInString = json.toJson(table);

        // Сохраняем полученную строку по ключу "recordTable"
        preferences.putString("recordTable", tableInString);

        // Применяем изменения и сохраняем на диске
        preferences.flush();
    }

    // Метод загрузки таблицы рекордов из памяти
    public static ArrayList<Integer> loadRecordTable() {

        // Проверяем: сохранен ли вообще ключ "recordTable" в настройках?
        if (!preferences.contains("recordTable")) {

            // Если ключа нет — возвращаем null
            return null;
        }

        // Читаем JSON-строку по ключу "recordTable"
        String scores = preferences.getString("recordTable");

        // Создаем десериализатор Json
        Json json = new Json();

        // Десериализуем JSON-строку в объект ArrayList с типом элементов Integer
        ArrayList<Integer> table = json.fromJson(ArrayList.class, scores);

        // Возвращаем загруженную таблицу рекордов
        return table;
    }

    // Метод получения максимального рекорда из сохраненной таблицы
    public static int getHighScore() {

        // Загружаем сохраненную таблицу рекордов из памяти
        ArrayList<Integer> table = loadRecordTable();

        // Если таблица существует и в ней есть результаты
        if (table != null && !table.isEmpty()) {

            // Возвращаем первый (наибольший) элемент таблицы
            return table.get(0);
        }

        // Если рекордов еще нет — возвращаем 0
        return 0;
    }
}
