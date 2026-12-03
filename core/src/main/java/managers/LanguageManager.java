package managers;

// Класс LanguageManager отвечает за локализацию и перевод текстов игры на русский и английский языки
public class LanguageManager {

    // Код текущего выбранного языка ("EN" по умолчанию или "RU")
    private static String currentLanguage = "EN";

    // Метод установки текущего языка
    public static void setLanguage(String lang) {

        // Сохраняем выбранный язык
        currentLanguage = lang;

        // Сохраняем выбор языка в постоянную память через MemoryManager
        MemoryManager.saveLanguage(lang);
    }

    // Метод получения текущего кода языка
    public static String getLanguage() {

        // Читаем язык из памяти MemoryManager
        currentLanguage = MemoryManager.loadLanguage();

        // Возвращаем текущий язык
        return currentLanguage;
    }

    // Вспомогательный метод проверки, выбран ли русский язык
    public static boolean isRussian() {

        // Возвращаем true, если код языка равен "RU"
        return "RU".equals(getLanguage());
    }

    // Текст названия игры
    public static String getGameTitle() {

        // Возвращаем название игры
        return "Space Cleaner";
    }

    // Текст кнопки старта игры
    public static String getStartButtonText() {

        // Возвращаем переведенный текст кнопки
        return isRussian() ? "Старт" : "start";
    }

    // Текст кнопки настроек в меню
    public static String getSettingsButtonText() {

        // Возвращаем переведенный текст кнопки
        return isRussian() ? "Настройки" : "settings";
    }

    // Текст кнопки выхода из игры
    public static String getExitButtonText() {

        // Возвращаем переведенный текст кнопки
        return isRussian() ? "Выход" : "exit";
    }

    // Текст заголовка меню паузы
    public static String getPauseText() {

        // Возвращаем заголовок паузы
        return isRussian() ? "Пауза" : "Pause";
    }

    // Текст кнопки Главная (Home)
    public static String getHomeButtonText() {

        // Возвращаем текст кнопки Домой
        return isRussian() ? "Главная" : "Home";
    }

    // Текст кнопки Продолжить (Continue)
    public static String getContinueButtonText() {

        // Возвращаем текст кнопки Продолжить
        return isRussian() ? "Продолжить" : "Continue";
    }

    // Текст заголовка таблицы рекордов
    public static String getLastRecordsText() {

        // Возвращаем переведенный заголовок рекордов
        return isRussian() ? "Рекорды" : "Last records";
    }

    // Текст префикса счета
    public static String getScoreText(int score) {

        // Возвращаем отформатированную строку счета
        return (isRussian() ? "Счет: " : "Score: ") + score;
    }

    // Текст рекорда для главного меню
    public static String getHighScoreText(int record) {

        // Возвращаем отформатированную строку рекорда
        return (isRussian() ? "Рекорд: " : "Best: ") + record;
    }

    // Текст совмещенного счета и рекорда во время игры
    public static String getScoreAndRecordText(int score, int record) {

        // Возвращаем совмещенную строку счета и рекорда
        return (isRussian() ? "Счет: " : "Score: ") + score + (isRussian() ? " | Рекорд: " : " | Best: ") + record;
    }

    // Текст заголовка всплывающего окна выбора языка
    public static String getLanguageModalTitle() {

        // Возвращаем заголовок модального окна выбора языка
        return isRussian() ? "Выберите язык" : "Select Language";
    }

    // Текст опции русского языка
    public static String getRussianOptionText() {

        // Возвращаем надпись выбора русского языка
        return "Русский (RU)";
    }

    // Текст опции английского языка
    public static String getEnglishOptionText() {

        // Возвращаем надпись выбора английского языка
        return "English (EN)";
    }

    // Текст кнопки отмены в модальном окне
    public static String getCancelButtonText() {

        // Возвращаем текст кнопки отмены
        return isRussian() ? "Отмена" : "Cancel";
    }

    // Текст заголовка экрана настроек
    public static String getSettingsTitleText() {

        // Возвращаем заголовок экрана настроек
        return isRussian() ? "Настройки" : "Settings";
    }

    // Текст переключателя языка
    public static String getLanguageOptionText() {

        // Возвращаем строку текущего языка
        return isRussian() ? "Язык: RU" : "Language: EN";
    }

    // Текст общей громкости
    public static String getMasterVolumeText(int percent) {

        // Возвращаем строку общей громкости в процентах
        return (isRussian() ? "Общая громк.: " : "Master Vol: ") + percent + "%";
    }

    // Текст настройки музыки
    public static String getMusicOptionText(boolean isOn, int percent) {

        // Формируем статус вкл/выкл
        String status = isOn ? (isRussian() ? "ВКЛ" : "ON") : (isRussian() ? "ВЫКЛ" : "OFF");

        // Возвращаем отформатированную строку настройки музыки
        return (isRussian() ? "Музыка: " : "Music: ") + status + " (" + percent + "%)";
    }

    // Текст настройки звуковых эффектов
    public static String getSoundOptionText(boolean isOn, int percent) {

        // Формируем статус вкл/выкл
        String status = isOn ? (isRussian() ? "ВКЛ" : "ON") : (isRussian() ? "ВЫКЛ" : "OFF");

        // Возвращаем отформатированную строку настройки звука
        return (isRussian() ? "Звуки: " : "Sound: ") + status + " (" + percent + "%)";
    }

    // Текст кнопки сброса рекордов
    public static String getClearRecordsText(boolean cleared) {

        // Если рекорды только что сброшены — добавляем пометку
        if (cleared) {

            // Возвращаем строку об успешной очистке
            return isRussian() ? "Сбросить рекорды (сброшено)" : "Clear records (cleared)";
        }

        // Возвращаем стандартную надпись кнопки сброса
        return isRussian() ? "Сбросить рекорды" : "Clear records";
    }

    // Текст кнопки возврата из настроек
    public static String getReturnButtonText() {

        // Возвращаем текст кнопки возврата
        return isRussian() ? "Назад" : "return";
    }
}
