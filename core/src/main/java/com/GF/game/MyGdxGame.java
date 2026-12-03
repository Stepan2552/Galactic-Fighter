package com.GF.game;

// Импортируем базовый класс Game из LibGDX, который умеет переключать экраны (через setScreen)
import com.badlogic.gdx.Game;
// Импортируем главный объект окружения Gdx для доступа к графике и времени
import com.badlogic.gdx.Gdx;
// Импортируем 2D-камеру OrthographicCamera, проецирующую игровой мир на экран смартфона/монитора
import com.badlogic.gdx.graphics.OrthographicCamera;
// Импортируем SpriteBatch — специальный сборщик для быстрой пакетной отрисовки картинок видеокартой
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
// Импортируем 2D вектор Vector2 (гравитация, скорость)
import com.badlogic.gdx.math.Vector2;
// Импортируем 3D вектор Vector3 для пересчета координат касания мыши или пальца
import com.badlogic.gdx.math.Vector3;
// Импортируем библиотеку Box2D
import com.badlogic.gdx.physics.box2d.Box2D;
// Импортируем World — физический мир, в котором симулируются столкновения и гравитация
import com.badlogic.gdx.physics.box2d.World;
// Импортируем наш игровой экран GameScreen
import screens.GameScreen;
// Импортируем экран главного меню MenuScreen
import screens.MenuScreen;
// Импортируем экран настроек SettingsScreen
import screens.SettingsScreen;

// Импортируем менеджер звуков AudioManager из пакета managers
import managers.AudioManager;

// Импортируем растровый шрифт BitmapFont для вывода текста
import com.badlogic.gdx.graphics.g2d.BitmapFont;
// Импортируем класс цвета Color для настройки цвета шрифта
import com.badlogic.gdx.graphics.Color;

// Главный класс игры MyGdxGame — сердце приложения. Он создает все общие ресурсы и запускает первый экран.
public class MyGdxGame extends Game {

    // Менеджер фоновой музыки и аудиоэффектов
    public AudioManager audioManager;

    // Общий белый шрифт размером 24 пикселя для отображения текстовой информации UI
    public BitmapFont commonWhiteFont;

    // Большой белый шрифт размером 48 пикселей для заголовков экранов
    public BitmapFont largeWhiteFont;

    // Черный шрифт размером 24 пикселя для подписей кнопок
    public BitmapFont commonBlackFont;

    // Отрисовщик спрайтов (один на всю игру для экономии памяти)
    public SpriteBatch batch;

    // Игровая ортографическая 2D-камера
    public OrthographicCamera camera;

    // Вектор для хранения точки текущего касания экрана игроком
    public Vector3 touch;

    // Ссылка на экран игры
    public GameScreen gameScreen;

    // Ссылка на экран главного меню
    public MenuScreen menuScreen;

    // Ссылка на экран настроек игры
    public SettingsScreen settingsScreen;

    // Физический мир Box2D
    public World world;

    // Накопитель времени (аккумулятор) для стабильного фиксированного шага физики
    private float accumulator = 0;

    // Метод create() вызывается один раз при самом первом запуске игры
    @Override
    public void create() {

        // Инициализируем нативный физический движок Box2D
        Box2D.init();

        // Создаем физический мир: вектор гравитации (0, 0) — невесомость открытого космоса;
        // флаг doSleep = true — разрешаем "усыплять" неподвижные тела для экономии ресурсов
        world = new World(new Vector2(0, 0), true);

        // Создаем отрисовщик картинок SpriteBatch
        batch = new SpriteBatch();

        // Создаем 2D камеру
        camera = new OrthographicCamera();

        // Настраиваем камеру на наши виртуальные размеры экрана (720x1280),
        // yDown = false означает, что начало координат (0,0) находится внизу слева
        camera.setToOrtho(false, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);

        // Создаем объект вектора для записи координат касаний
        touch = new Vector3();

        // Генерируем общий белый растровый шрифт размером 24 пикселя из векторного файла TTF
        commonWhiteFont = FontBuilder.generate(24, Color.WHITE, GameResources.FONT_PATH);

        // Генерируем большой белый шрифт размером 48 пикселей для заголовков
        largeWhiteFont = FontBuilder.generate(48, Color.WHITE, GameResources.FONT_PATH);

        // Генерируем черный шрифт размером 24 пикселя для текстов на кнопках
        commonBlackFont = FontBuilder.generate(24, Color.BLACK, GameResources.FONT_PATH);

        // Создаем менеджер аудио ресурсов и проигрывания музыки
        audioManager = new AudioManager();

        // Создаем игровой экран, экран главного меню и экран настроек
        gameScreen = new GameScreen(this);
        menuScreen = new MenuScreen(this);
        settingsScreen = new SettingsScreen(this);

        // Переключаем игру на отображение созданного экрана главного меню menuScreen
        setScreen(menuScreen);
    }

    // Метод для плавного и адаптивного обновления физики Box2D вне зависимости от FPS устройства
    public void stepWorld() {

        // Получаем дельта-тайм и ограничиваем максимальный скачок времени до 0.25 секунды
        float delta = Math.min(Gdx.graphics.getDeltaTime(), 0.25f);

        // Накапливаем прошедшее время
        accumulator += delta;

        // В цикле выполняем шаги физики, пока накопитель превышает фиксированный шаг времени (1/60 с)
        while (accumulator >= GameSettings.STEP_TIME) {

            // Списываем шаг времени
            accumulator -= GameSettings.STEP_TIME;

            // Выполняем шаг физического мира Box2D
            world.step(GameSettings.STEP_TIME, GameSettings.VELOCITY_ITERATIONS, GameSettings.POSITION_ITERATIONS);
        }
    }

    // Метод dispose() вызывается при закрытии игры для освобождения оперативной памяти
    @Override
    public void dispose() {

        // Освобождаем память от сгенерированного белого шрифта
        commonWhiteFont.dispose();

        // Освобождаем память от большого белого шрифта
        largeWhiteFont.dispose();

        // Освобождаем память от черного шрифта кнопок
        commonBlackFont.dispose();

        // Освобождаем ресурсы отрисовщика спрайтов
        batch.dispose();
    }
}
