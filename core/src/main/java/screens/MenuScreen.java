package screens;

// Импортируем базовый класс для экранов LibGDX — ScreenAdapter
import com.badlogic.gdx.ScreenAdapter;
// Импортируем объект ввода Gdx.input для считывания тапов
import com.badlogic.gdx.Gdx;
// Импортируем 3D-вектор Vector3 для считывания координат касания
import com.badlogic.gdx.math.Vector3;
// Импортируем класс цвета Color для очистки фона кадра
import com.badlogic.gdx.graphics.Color;
// Импортируем утилиту для быстрой очистки экрана ScreenUtils
import com.badlogic.gdx.utils.ScreenUtils;
// Импортируем класс ресурсов игры GameResources для путей к текстурам
import com.GF.game.GameResources;
// Импортируем главный класс игры MyGdxGame
import com.GF.game.MyGdxGame;
// Импортируем класс фонового изображения MovingBackgroundView
import views.MovingBackgroundView;
// Импортируем класс текстового блока TextView
import views.TextView;
// Импортируем класс интерактивной кнопки ButtonView
import views.ButtonView;

// Импортируем менеджер локализации языка LanguageManager
import managers.LanguageManager;
// Импортируем утилиту MemoryManager для получения рекордов
import managers.MemoryManager;

// Класс MenuScreen управляет логикой и отображением элементов главного меню игры
public class MenuScreen extends ScreenAdapter {

    // Ссылка на главный класс игры MyGdxGame
    MyGdxGame myGdxGame;

    // Фоновый рисунок космоса в меню
    MovingBackgroundView backgroundView;

    // Текстовый заголовок названия игры "Space Cleaner"
    TextView titleView;

    // Текстовый элемент отображения текущего максимального рекорда в меню
    TextView recordView;

    // Кнопка начала игры ("start" / "Старт")
    ButtonView startButtonView;

    // Кнопка перехода в настройки ("settings" / "Настройки")
    ButtonView settingsButtonView;

    // Кнопка выхода из игры ("exit" / "Выход")
    ButtonView exitButtonView;

    // Конструктор экрана меню: инициализирует все визуальные элементы UI
    public MenuScreen(MyGdxGame myGdxGame) {

        // Сохраняем ссылку на главный класс игры
        this.myGdxGame = myGdxGame;

        // Создаем фоновый рисунок космоса
        backgroundView = new MovingBackgroundView(GameResources.BACKGROUND_IMG_PATH);

        // Создаем заголовок названия игры большим белым шрифтом "Space Cleaner"
        titleView = new TextView(myGdxGame.largeWhiteFont, 180, 960, LanguageManager.getGameTitle());

        // Создаем текстовое поле лучшего рекорда под заголовком
        recordView = new TextView(myGdxGame.commonWhiteFont, 240, 870, LanguageManager.getHighScoreText(MemoryManager.getHighScore()));

        // Создаем кнопку начала игры
        startButtonView = new ButtonView(140, 646, 440, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_LONG_BG_IMG_PATH, LanguageManager.getStartButtonText());

        // Создаем кнопку настроек
        settingsButtonView = new ButtonView(140, 551, 440, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_LONG_BG_IMG_PATH, LanguageManager.getSettingsButtonText());

        // Создаем кнопку выхода из игры
        exitButtonView = new ButtonView(140, 456, 440, 70, myGdxGame.commonBlackFont, GameResources.BUTTON_LONG_BG_IMG_PATH, LanguageManager.getExitButtonText());
    }

    // Метод show() вызывается при переключении на экран меню
    @Override
    public void show() {

        // Обновляем локализованные надписи на кнопках главного меню
        titleView.setText(LanguageManager.getGameTitle());
        recordView.setText(LanguageManager.getHighScoreText(MemoryManager.getHighScore()));
        startButtonView.setText(LanguageManager.getStartButtonText());
        settingsButtonView.setText(LanguageManager.getSettingsButtonText());
        exitButtonView.setText(LanguageManager.getExitButtonText());
    }

    // Главный метод отрисовки кадра главного меню
    @Override
    public void render(float delta) {

        // Считываем нажатия клавиш и тапы по кнопкам меню
        handleInput();

        // Обновляем матрицу проекции 2D камеры
        myGdxGame.camera.update();

        // Устанавливаем матрицу проекции для пакетного отрисовщика спрайтов
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);

        // Очищаем предыдущий кадр прозрачным цветом Color.CLEAR
        ScreenUtils.clear(Color.CLEAR);

        // Открываем пакетную сессию рисования
        myGdxGame.batch.begin();

        // Отрисовываем фон космоса в меню
        backgroundView.draw(myGdxGame.batch);

        // Отрисовываем заголовок названия игры "Space Cleaner"
        titleView.draw(myGdxGame.batch);

        // Отрисовываем текущий рекорд под заголовком
        recordView.draw(myGdxGame.batch);

        // Отрисовываем кнопку выхода
        exitButtonView.draw(myGdxGame.batch);

        // Отрисовываем кнопку настроек
        settingsButtonView.draw(myGdxGame.batch);

        // Отрисовываем кнопку начала игры
        startButtonView.draw(myGdxGame.batch);

        // Закрываем пакетную сессию рисования (выводим кадр на экран)
        myGdxGame.batch.end();
    }

    // Метод считывания и обработки нажатий пользователя в меню
    private void handleInput() {

        // Проверяем одиночный клик/тач в данном кадре
        if (Gdx.input.justTouched()) {

            // Переводим экранные координаты касания в координаты 2D-камеры
            myGdxGame.touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));

            // Проверяем клик по кнопке старта игры ("start")
            if (startButtonView.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                // Переключаем экран на игровой экран gameScreen
                myGdxGame.setScreen(myGdxGame.gameScreen);
            }

            // Проверяем клик по кнопке выхода ("exit")
            if (exitButtonView.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                // Завершаем работу приложения
                Gdx.app.exit();
            }

            // Проверяем клик по кнопке настроек ("settings")
            if (settingsButtonView.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                // Переключаем экран на экран настроек settingsScreen
                myGdxGame.setScreen(myGdxGame.settingsScreen);
            }
        }
    }
}
