package screens;

// Импортируем базовый класс для экранов LibGDX — ScreenAdapter
import com.badlogic.gdx.ScreenAdapter;
// Импортируем Gdx для считывания пользовательского ввода
import com.badlogic.gdx.Gdx;
// Импортируем Vector3 для получения координат нажатия мыши или тапа
import com.badlogic.gdx.math.Vector3;
// Импортируем класс цвета Color для очистки экрана перед кадром
import com.badlogic.gdx.graphics.Color;
// Импортируем утилиту для быстрой очистки экрана ScreenUtils
import com.badlogic.gdx.utils.ScreenUtils;
// Импортируем класс ресурсов игры GameResources
import com.GF.game.GameResources;
// Импортируем главный класс игры MyGdxGame
import com.GF.game.MyGdxGame;
// Импортируем элемент фонового изображения MovingBackgroundView
import views.MovingBackgroundView;
// Импортируем элемент изображения ImageView
import views.ImageView;
// Импортируем элемент текстового блока TextView
import views.TextView;
// Импортируем элемент интерактивной кнопки ButtonView
import views.ButtonView;
// Импортируем компонент слайдера громкости SliderView
import views.SliderView;
// Импортируем утилиту MemoryManager для сохранения и чтения настроек
import managers.MemoryManager;
// Импортируем менеджер локализации языков LanguageManager
import managers.LanguageManager;
// Импортируем динамический список ArrayList
import java.util.ArrayList;

// Класс SettingsScreen управляет логикой и идеальным гармоничным отображением экрана настроек игры без наложений
public class SettingsScreen extends ScreenAdapter {

    // Ссылка на главный класс игры MyGdxGame
    MyGdxGame myGdxGame;

    // Движущийся фон космоса
    MovingBackgroundView backgroundView;

    // Заголовок экрана "Settings"
    TextView titleTextView;

    // Полупрозрачная подложка-блэкаут по центру экрана
    ImageView blackoutImageView;

    // Полное темное затемнение экрана для модального окна выбора языка
    ImageView fullBlackoutView;

    // Кнопка возврата в главное меню "return"
    ButtonView returnButton;

    // Текстовая кнопка вызова меню выбора языка
    TextView languageSettingView;

    // Плавный перетаскиваемый ползунок общей громкости
    SliderView masterSlider;

    // Плавный перетаскиваемый ползунок громкости музыки
    SliderView musicSlider;

    // Плавный перетаскиваемый ползунок громкости звуковых эффектов
    SliderView soundSlider;

    // Текстовая опция сброса рекордов ("Clear records")
    TextView clearSettingView;

    // Флаг открытия модального меню выбора языка
    private boolean isLanguageModalOpen = false;

    // Заголовок всплывающего меню выбора языка
    TextView languageModalTitleView;

    // Кнопка выбора русского языка
    ButtonView russianLangButton;

    // Кнопка выбора английского языка
    ButtonView englishLangButton;

    // Кнопка отмены выбора языка
    ButtonView cancelLangButton;

    // Флаг сброса рекордов
    private boolean isRecordsCleared = false;

    // Конструктор экрана настроек: инициализирует все поля UI элементов с высчитанными высотами
    public SettingsScreen(MyGdxGame myGdxGame) {

        // Сохраняем ссылку на главный класс игры
        this.myGdxGame = myGdxGame;

        // Создаем фоновый рисунок космоса
        backgroundView = new MovingBackgroundView(GameResources.BACKGROUND_IMG_PATH);

        // Создаем заголовок "Settings" над карточкой
        titleTextView = new TextView(myGdxGame.largeWhiteFont, 256, 990, LanguageManager.getSettingsTitleText());

        // Создаем среднюю полупрозрачную подложку экрана настроек
        blackoutImageView = new ImageView(85, 330, GameResources.BLACKOUT_MIDDLE_IMG_PATH);

        // Создаем полное затемнение для меню выбора языка
        fullBlackoutView = new ImageView(0, 0, GameResources.BLACKOUT_FULL_IMG_PATH);

        // Создаем кнопку вызова меню выбора языка
        languageSettingView = new TextView(myGdxGame.commonWhiteFont, 140, 845, getLanguageText());

        // Создаем ползунок общей громкости с высоким отступом под текст
        masterSlider = new SliderView(140, 730, 440, 30, myGdxGame.commonWhiteFont, isRussian() ? "Общая громкость" : "Master Volume", myGdxGame.audioManager.masterVolume);

        // Создаем ползунок громкости музыки
        musicSlider = new SliderView(140, 620, 440, 30, myGdxGame.commonWhiteFont, isRussian() ? "Громкость музыки" : "Music Volume", myGdxGame.audioManager.musicVolume);

        // Создаем ползунок громкости звуков
        soundSlider = new SliderView(140, 510, 440, 30, myGdxGame.commonWhiteFont, isRussian() ? "Громкость звуков" : "Sound Volume", myGdxGame.audioManager.soundVolume);

        // Создаем текстовую опцию сброса рекордов
        clearSettingView = new TextView(myGdxGame.commonWhiteFont, 140, 430, LanguageManager.getClearRecordsText(false));

        // Создаем кнопку возврата в главное меню "return"
        returnButton = new ButtonView(
            280, 350,
            160, 45,
            myGdxGame.commonBlackFont,
            GameResources.BUTTON_SHORT_BG_IMG_PATH,
            LanguageManager.getReturnButtonText()
        );

        // Создаем элементы модального окна выбора языка
        languageModalTitleView = new TextView(myGdxGame.largeWhiteFont, 180, 840, LanguageManager.getLanguageModalTitle());

        // Создаем кнопку выбора английского языка
        englishLangButton = new ButtonView(140, 700, 440, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_LONG_BG_IMG_PATH, getEnglishButtonText());

        // Создаем кнопку выбора русского языка
        russianLangButton = new ButtonView(140, 600, 440, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_LONG_BG_IMG_PATH, getRussianButtonText());

        // Создаем кнопку отмены
        cancelLangButton = new ButtonView(280, 480, 160, 60, myGdxGame.commonBlackFont, GameResources.BUTTON_SHORT_BG_IMG_PATH, LanguageManager.getCancelButtonText());
    }

    // Вспомогательный метод проверки русского языка
    private boolean isRussian() {

        // Проверяем выбранный язык
        return LanguageManager.isRussian();
    }

    // Вспомогательный метод получения отображаемой строки языка
    private String getLanguageText() {

        // Возвращаем строку с пометкой текущего активного языка
        return isRussian() ? "Язык: Русский (RU)" : "Language: English (EN)";
    }

    // Текст для кнопки английского языка
    private String getEnglishButtonText() {

        // Выделяем значком выбранного языка
        return !isRussian() ? "> English (EN) <" : "English (EN)";
    }

    // Текст для кнопки русского языка
    private String getRussianButtonText() {

        // Выделяем значком выбранного языка
        return isRussian() ? "> Русский (RU) <" : "Русский (RU)";
    }

    // Метод show() вызывается автоматически при переходе на экран настроек
    @Override
    public void show() {

        // Закрываем окно выбора языка по умолчанию
        isLanguageModalOpen = false;

        // Сбрасываем флаг очищенных рекордов
        isRecordsCleared = false;

        // Обновляем значения ползунков громкости из аудионастроек
        masterSlider.setValue(myGdxGame.audioManager.masterVolume);
        musicSlider.setValue(myGdxGame.audioManager.musicVolume);
        soundSlider.setValue(myGdxGame.audioManager.soundVolume);

        // Обновляем все тексты под текущий выбранный язык
        updateTexts();
    }

    // Вспомогательный метод обновления текстов элементов под текущие настройки и язык
    private void updateTexts() {

        // Обновляем заголовок настроек
        titleTextView.setText(LanguageManager.getSettingsTitleText());

        // Обновляем кнопку выбора языка
        languageSettingView.setText(getLanguageText());

        // Обновляем заголовок ползунка общей громкости
        masterSlider.setLabel(isRussian() ? "Общая громкость" : "Master Volume");

        // Обновляем заголовок ползунка музыки
        musicSlider.setLabel(isRussian() ? "Громкость музыки" : "Music Volume");

        // Обновляем заголовок ползунка звуковых эффектов
        soundSlider.setLabel(isRussian() ? "Громкость звуков" : "Sound Volume");

        // Обновляем надпись кнопки сброса рекордов
        clearSettingView.setText(LanguageManager.getClearRecordsText(isRecordsCleared));

        // Обновляем надпись на кнопке возврата
        returnButton.setText(LanguageManager.getReturnButtonText());

        // Обновляем заголовок модального окна выбора языка
        languageModalTitleView.setText(LanguageManager.getLanguageModalTitle());

        // Обновляем кнопки вариантов языка
        englishLangButton.setText(getEnglishButtonText());
        russianLangButton.setText(getRussianButtonText());

        // Обновляем надпись кнопки отмены
        cancelLangButton.setText(LanguageManager.getCancelButtonText());
    }

    // Метод обработки тапов/кликов и непрерывных драгов по элементам UI настроек
    private void handleInput() {

        // Переводим экранные координаты клика/касания в координаты 2D-камеры
        myGdxGame.touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));

        // Флаг состояния касания пальцем или мыши
        boolean isTouched = Gdx.input.isTouched();

        // Если модальное окно выбора языка открыто
        if (isLanguageModalOpen) {

            // Проверяем одиночный тап
            if (Gdx.input.justTouched()) {

                // Проверяем клик по кнопке выбора английского языка
                if (englishLangButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                    // Устанавливаем английский язык
                    LanguageManager.setLanguage("EN");

                    // Закрываем модальное окно
                    isLanguageModalOpen = false;

                    // Обновляем тексты
                    updateTexts();
                    return;
                }

                // Проверяем клик по кнопке выбора русского языка
                if (russianLangButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                    // Устанавливаем русский язык
                    LanguageManager.setLanguage("RU");

                    // Закрываем модальное окно
                    isLanguageModalOpen = false;

                    // Обновляем тексты
                    updateTexts();
                    return;
                }

                // Проверяем клик по кнопке закрытия/отмены
                if (cancelLangButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                    // Закрываем модальное окно
                    isLanguageModalOpen = false;
                    return;
                }
            }

            // Выходим из обработки, пока открыто модальное окно выбора языка
            return;
        }

        // Обрабатываем непрерывное перетаскивание ползунка общей громкости
        if (masterSlider.handleTouch(myGdxGame.touch.x, myGdxGame.touch.y, isTouched)) {

            // Сохраняем и применяем общую громкость
            myGdxGame.audioManager.setMasterVolume(masterSlider.getValue());
        }

        // Обрабатываем непрерывное перетаскивание ползунка музыки
        if (musicSlider.handleTouch(myGdxGame.touch.x, myGdxGame.touch.y, isTouched)) {

            // Сохраняем и применяем громкость музыки
            myGdxGame.audioManager.setMusicVolume(musicSlider.getValue());
        }

        // Обрабатываем непрерывное перетаскивание ползунка звуковых эффектов
        if (soundSlider.handleTouch(myGdxGame.touch.x, myGdxGame.touch.y, isTouched)) {

            // Сохраняем и применяем громкость звуков
            myGdxGame.audioManager.setSoundVolume(soundSlider.getValue());
        }

        // Проверяем одиночный клик/тап по отдельным кнопкам
        if (Gdx.input.justTouched()) {

            // Проверяем клик по кнопке возврата "return"
            if (returnButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                // Переключаем экран на главное меню
                myGdxGame.setScreen(myGdxGame.menuScreen);

                // Завершаем метод
                return;
            }

            // Проверяем клик по кнопке вызова меню выбора языка
            if (languageSettingView.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                // Открываем модальное меню выбора языка
                isLanguageModalOpen = true;

                // Завершаем метод
                return;
            }

            // Проверяем клик по надписи сброса рекордов
            if (clearSettingView.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                // Очищаем таблицу рекордов в постоянной памяти
                MemoryManager.saveTableOfRecords(new ArrayList<>());

                // Ставим флаг сброса
                isRecordsCleared = true;

                // Обновляем текст кнопки сброса
                clearSettingView.setText(LanguageManager.getClearRecordsText(true));
            }
        }
    }

    // Главный метод отрисовки кадра экрана настроек
    @Override
    public void render(float delta) {

        // Считываем клики и перетаскивания ползунков
        handleInput();

        // Обновляем матрицу проекции 2D камеры
        myGdxGame.camera.update();

        // Передаем матрицу проекции пакетному отрисовщику SpriteBatch
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);

        // Очищаем предыдущий кадр цветом Color.CLEAR
        ScreenUtils.clear(Color.CLEAR);

        // Открываем пакетную сессию рисования спрайтов
        myGdxGame.batch.begin();

        // Отрисовываем фон космоса
        backgroundView.draw(myGdxGame.batch);

        // Отрисовываем заголовок "Settings"
        titleTextView.draw(myGdxGame.batch);

        // Отрисовываем среднюю полупрозрачную подложку-блэкаут
        blackoutImageView.draw(myGdxGame.batch);

        // Отрисовываем кнопку вызова выбора языка
        languageSettingView.draw(myGdxGame.batch);

        // Отрисовываем плавающий слайдер общей громкости
        masterSlider.draw(myGdxGame.batch);

        // Отрисовываем плавающий слайдер громкости музыки
        musicSlider.draw(myGdxGame.batch);

        // Отрисовываем плавающий слайдер громкости звуковых эффектов
        soundSlider.draw(myGdxGame.batch);

        // Отрисовываем строку сброса рекордов
        clearSettingView.draw(myGdxGame.batch);

        // Отрисовываем кнопку возврата "return"
        returnButton.draw(myGdxGame.batch);

        // Если открыто модальное окно выбора языка — отрисовываем его поверх всех элементов
        if (isLanguageModalOpen) {

            // Отрисовываем полное затемнение экрана
            fullBlackoutView.draw(myGdxGame.batch);

            // Отрисовываем заголовок меню выбора языка
            languageModalTitleView.draw(myGdxGame.batch);

            // Отрисовываем кнопку выбора английского языка
            englishLangButton.draw(myGdxGame.batch);

            // Отрисовываем кнопку выбора русского языка
            russianLangButton.draw(myGdxGame.batch);

            // Отрисовываем кнопку закрытия/отмены
            cancelLangButton.draw(myGdxGame.batch);
        }

        // Закрываем пакетную сессию рисования
        myGdxGame.batch.end();
    }

    // Переопределенный метод очистки выделенных ресурсов из оперативной памяти
    @Override
    public void dispose() {

        // Освобождаем ресурсы фонового изображения
        backgroundView.dispose();

        // Освобождаем ресурсы текстового заголовка
        titleTextView.dispose();

        // Освобождаем ресурсы подложки блэкаута
        blackoutImageView.dispose();

        // Освобождаем ресурсы полного блэкаута
        fullBlackoutView.dispose();

        // Освобождаем ресурсы кнопки возврата
        returnButton.dispose();

        // Освобождаем ресурсы кнопки вызова выбора языка
        languageSettingView.dispose();

        // Освобождаем ресурсы слайдера общей громкости
        masterSlider.dispose();

        // Освобождаем ресурсы слайдера музыки
        musicSlider.dispose();

        // Освобождаем ресурсы слайдера звука
        soundSlider.dispose();

        // Освобождаем ресурсы строки очистки рекордов
        clearSettingView.dispose();

        // Освобождаем ресурсы модального окна
        languageModalTitleView.dispose();

        // Освобождаем ресурсы кнопки русского языка
        russianLangButton.dispose();

        // Освобождаем ресурсы кнопки английского языка
        englishLangButton.dispose();

        // Освобождаем ресурсы кнопки отмены
        cancelLangButton.dispose();
    }
}
