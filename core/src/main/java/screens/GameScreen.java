package screens;

// Импортируем главный объект LibGDX для работы с вводом (касания, клики)
import com.badlogic.gdx.Gdx;
// Импортируем ScreenAdapter — базовый класс для экранов игры (меню, игра, настройки)
import com.badlogic.gdx.ScreenAdapter;
// Импортируем класс цвета Color для очистки экрана перед каждым кадром
import com.badlogic.gdx.graphics.Color;
// Импортируем трехмерный вектор Vector3 для хранения координат касания
import com.badlogic.gdx.math.Vector3;
// Импортируем утилиту для быстрой очистки экрана
import com.badlogic.gdx.utils.ScreenUtils;
// Импортируем пути к картинкам и ресурсам
import com.GF.game.GameResources;
// Импортируем игровую сессию (таймеры появления мусора)
import com.GF.game.GameSession;
// Импортируем настройки игры (размеры экрана, скорости)
import com.GF.game.GameSettings;
// Импортируем главный класс игры MyGdxGame для доступа к общему миру, камере и отрисовщику
import com.GF.game.MyGdxGame;
// Импортируем менеджер контактов ContactManager из пакета managers для регистрации коллизий
import managers.ContactManager;
// Импортируем класс пули
import objects.BulletObject;
// Импортируем класс корабля
import objects.ShipObject;
// Импортируем класс космического мусора
import objects.TrashObject;
// Импортируем динамический массив ArrayList для хранения списков пуль и мусора
import java.util.ArrayList;
// Импортируем скроллящийся фон MovingBackgroundView
import views.MovingBackgroundView;
// Импортируем элемент изображения ImageView
import views.ImageView;
// Импортируем отображение жизней LiveView
import views.LiveView;
// Импортируем текстовый элемент TextView
import views.TextView;
// Импортируем класс интерактивной кнопки ButtonView
import views.ButtonView;

// Импортируем утилиту MemoryManager для сохранения и чтения рекордов
import managers.MemoryManager;
// Импортируем менеджер локализации языка LanguageManager
import managers.LanguageManager;
// Импортируем отображение списка рекордов RecordsListView
import views.RecordsListView;

// Класс GameScreen — экран самого игрового процесса
public class GameScreen extends ScreenAdapter {

    // Ссылка на главный класс игры (в нем хранятся общие объекты: мир Box2D, камера, SpriteBatch)
    MyGdxGame myGdxGame;

    // Менеджер контактов для отслеживания столкновений физических тел в мире Box2D
    ContactManager contactManager;

    // Бесконечный движущийся задний фон космоса
    MovingBackgroundView backgroundView;

    // Верхняя полупрозрачная плашка UI для очков, жизней и паузы
    ImageView topBlackoutView;

    // Полное темное затемнение экрана при включении паузы и завершении игры
    ImageView fullBlackoutView;

    // Заголовок текста "Pause" в режиме паузы
    TextView pauseTextView;

    // Заголовок "Last records" в режиме ENDED
    TextView recordsTextView;

    // Отображение списка последних рекордов
    RecordsListView recordsListView;

    // Кнопка выхода в главное меню из меню паузы
    ButtonView homeButton;

    // Вторая кнопка выхода в главное меню с экрана рекордов (ENDED)
    ButtonView homeButton2;

    // Кнопка возобновления игры
    ButtonView continueButton;

    // Отображение набранного счета очков
    TextView scoreTextView;

    // Отображение количества жизней корабля в виде сердечек
    LiveView liveView;

    // Кнопка паузы на панели интерфейса
    ButtonView pauseButton;

    // Объект космического корабля, которым управляет игрок
    ShipObject shipObject;

    // Объект сессии игры (отслеживает таймеры спавна объектов)
    GameSession gameSession;

    // Список всех астероидов/мусора, которые сейчас летят на экране
    ArrayList<TrashObject> trashArray;

    // Список всех пуль, которые сейчас летят на экране
    ArrayList<BulletObject> bulletArray;

    // Конструктор экрана: вызывается один раз при создании игрового экрана
    public GameScreen(MyGdxGame myGdxGame) {

        // Сохраняем переданную ссылку на главный класс игры
        this.myGdxGame = myGdxGame;

        // Инициализируем менеджер контактов, передавая ему физический мир Box2D
        contactManager = new ContactManager(myGdxGame.world);

        // Создаем объект движущегося фонового изображения космоса
        backgroundView = new MovingBackgroundView(GameResources.BACKGROUND_IMG_PATH);

        // Создаем объект верхней полупрозрачной подложки UI
        topBlackoutView = new ImageView(0, 1180, GameResources.BLACKOUT_TOP_IMG_PATH);

        // Создаем текстовый элемент отображения набранных очков
        scoreTextView = new TextView(myGdxGame.commonWhiteFont, 50, 1215);

        // Создаем объект жизней (сердечек) с координатами расположения на плашке
        liveView = new LiveView(305, 1215);

        // Создаем иконку-кнопку паузы с координатами и размерами
        pauseButton = new ButtonView(605, 1200, 46, 54, GameResources.PAUSE_IMG_PATH);

        // Создаем полное темное затемнение экрана для режима паузы
        fullBlackoutView = new ImageView(0, 0, GameResources.BLACKOUT_FULL_IMG_PATH);

        // Создаем заголовок текста "Pause" по центру экрана
        pauseTextView = new TextView(myGdxGame.commonWhiteFont, 290, 850, "Pause");

        // Создаем кнопку перехода на главный экран (Home)
        homeButton = new ButtonView(140, 600, 200, 70, myGdxGame.commonWhiteFont, GameResources.BUTTON_SHORT_BG_IMG_PATH, "Home");

        // Создаем кнопку возобновления игры (Continue)
        continueButton = new ButtonView(380, 600, 200, 70, myGdxGame.commonWhiteFont, GameResources.BUTTON_SHORT_BG_IMG_PATH, "Continue");

        // Создаем список лучших рекордов для экрана ENDED
        recordsListView = new RecordsListView(myGdxGame.commonWhiteFont, 690);

        // Создаем заголовок "Last records"
        recordsTextView = new TextView(myGdxGame.largeWhiteFont, 206, 842, "Last records");

        // Создаем вторую кнопку Home для экрана завершения игры
        homeButton2 = new ButtonView(
            280, 365,
            160, 70,
            myGdxGame.commonBlackFont,
            GameResources.BUTTON_SHORT_BG_IMG_PATH,
            "Home"
        );

        // Создаем объект игровой сессии
        gameSession = new GameSession();

        // Создаем пустой список для хранения астероидов мусора
        trashArray = new ArrayList<>();

        // Создаем пустой список для хранения выпущенных пуль
        bulletArray = new ArrayList<>();

        // Создаем объект корабля игрока
        shipObject = new ShipObject(
            GameSettings.SCREEN_WIDTH / 2, // Координата X: ровно по центру экрана
            150,                           // Координата Y: чуть выше нижней границы экрана
            GameSettings.SHIP_WIDTH,       // Ширина корабля из настроек (150 пикселей)
            GameSettings.SHIP_HEIGHT,      // Высота корабля из настроек (150 пикселей)
            GameResources.SHIP_IMG_PATH,   // Путь к файлу картинки корабля
            myGdxGame.world                // Передаем ссылку на физический мир Box2D
        );
    }

    // Метод show() вызывается автоматически, когда этот экран становится активным
    @Override
    public void show() {

        // Запускаем метод сброса и перезапуска игры при открытии экрана
        restartGame();

        // Обновляем локализованные надписи текстовых кнопок и заголовков
        pauseTextView.setText(LanguageManager.getPauseText());
        recordsTextView.setText(LanguageManager.getLastRecordsText());
        homeButton.setText(LanguageManager.getHomeButtonText());
        homeButton2.setText(LanguageManager.getHomeButtonText());
        continueButton.setText(LanguageManager.getContinueButtonText());
    }

    // Приватный метод сброса и перезапуска игры (очистка тел Box2D, списков и респавн корабля)
    private void restartGame() {

        // Проходим циклом по всему списку мусора и уничтожаем их физические тела в Box2D
        for (int i = 0; i < trashArray.size(); i++) {

            // Уничтожаем тело текущего астероида в физическом мире Box2D
            myGdxGame.world.destroyBody(trashArray.get(i).body);

            // Удаляем элемент из списка Java (и декрементируем индекс i)
            trashArray.remove(i--);
        }

        // Если старый объект корабля уже существовал — уничтожаем его физическое тело
        if (shipObject != null) {

            // Уничтожаем тело корабля в Box2D
            myGdxGame.world.destroyBody(shipObject.body);
        }

        // Пересоздаем объект корабля игрока в начальной позиции по центру экрана
        shipObject = new ShipObject(
            GameSettings.SCREEN_WIDTH / 2, // Координата X
            150,                           // Координата Y
            GameSettings.SHIP_WIDTH,       // Ширина корабля
            GameSettings.SHIP_HEIGHT,      // Высота корабля
            GameResources.SHIP_IMG_PATH,   // Текстура корабля
            myGdxGame.world                // Физический мир Box2D
        );

        // Очищаем список активных пуль
        bulletArray.clear();

        // Запускаем отсчет времени и состояние сессии игры заново
        gameSession.startGame();
    }

    // Главный игровой цикл: метод render() вызывается LibGDX примерно 60 раз в секунду (каждый кадр)
    @Override
    public void render(float delta) {

        // 1. Считываем палец/мышь игрока
        handleInput();

        // 2. Проверяем: находится ли игра в активном режиме полета (PLAYING)?
        if (gameSession.state == com.GF.game.GameState.PLAYING) {

            // Проверяем: пришло ли время создать новый кусок космического мусора?
            if (gameSession.shouldSpawnTrash()) {

                // Создаем новый астероид мусора в верхней части экрана
                TrashObject trashObject = new TrashObject(
                    GameSettings.TRASH_WIDTH,     // Ширина мусора из настроек
                    GameSettings.TRASH_HEIGHT,    // Высота мусора из настроек
                    GameResources.TRASH_IMG_PATH, // Картинка мусора
                    myGdxGame.world               // Физический мир Box2D
                );

                // Добавляем созданный мусор в наш общий список мусора
                trashArray.add(trashObject);
            }

            // Проверяем: готов ли корабль выстрелить (прошло ли время перезарядки)?
            if (shipObject.needToShoot()) {

                // Создаем новую пулю на кончике носа корабля
                BulletObject laserBullet = new BulletObject(
                    shipObject.getX(),
                    shipObject.getY() + shipObject.height / 2,
                    GameSettings.BULLET_WIDTH,
                    GameSettings.BULLET_HEIGHT,
                    GameResources.BULLET_IMG_PATH,
                    myGdxGame.world
                );

                // Добавляем новую пулю в список активных пуль
                bulletArray.add(laserBullet);

                // Рассчитываем громкость звука выстрела с учетом общих настроек
                float shootVol = myGdxGame.audioManager.getShootVolume();

                // Проигрываем звук выстрела
                if (shootVol > 0) {
                    myGdxGame.audioManager.shootSound.play(shootVol);
                }
            }

            // Проверяем: уничтожен ли корабль игрока?
            if (!shipObject.isAlive()) {

                // Завершаем сессию игры и рассчитываем рекорды
                gameSession.endGame();

                // Загружаем и обновляем таблицу рекордов для отображения
                recordsListView.setRecords(MemoryManager.loadRecordTable());
            }

            // Обновляем состояния объектов мусора и пуль
            updateTrash();
            updateBullets();

            // Двигаем задний фон космоса
            backgroundView.move();

            // Обновляем текущий счет очков в сессии
            gameSession.updateScore();

            // Определяем актуальный максимальный рекорд (текущие очки или рекорд из памяти)
            int currentRecord = Math.max(gameSession.getScore(), MemoryManager.getHighScore());

            // Отображаем обновленный локализованный счет и рекорд вместе на экране
            scoreTextView.setText(LanguageManager.getScoreAndRecordText(gameSession.getScore(), currentRecord));

            // Обновляем количество отображаемых сердечек жизней на UI
            liveView.setLeftLives(shipObject.getLiveLeft());

            // Делаем шаг физической симуляции мира Box2D (расчет скоростей и позиций)
            myGdxGame.stepWorld();
        }

        // 3. Отрисовываем все объекты текущего кадра на экране
        draw();
    }

    // Метод удаления объектов мусора, которые пролетели мимо экрана вниз или разрушены
    private void updateTrash() {

        // Проходим циклом по всему списку мусора
        for (int i = 0; i < trashArray.size(); i++) {

            // Проверяем: подлежит ли астероид уничтожению (подбит ИЛИ улетел за экран)
            boolean hasToBeDestroyed = !trashArray.get(i).isAlive() || !trashArray.get(i).isInFrame();

            // Если астероид уничтожен выстрелом (жизни <= 0), регистрируем подбитие и проигрываем звук
            if (!trashArray.get(i).isAlive()) {

                // Регистрируем сбитый мусор в сессии для подсчета очков
                gameSession.destructionRegistration();

                // Рассчитываем громкость взрыва с учетом общих настроек
                float explosionVol = myGdxGame.audioManager.getExplosionVolume();

                // Проигрываем звук взрыва
                if (explosionVol > 0) {
                    myGdxGame.audioManager.explosionSound.play(explosionVol);
                }
            }

            // Если астероид подлежит уничтожению
            if (hasToBeDestroyed) {

                // Сначала удаляем его физическое тело из физического мира Box2D
                myGdxGame.world.destroyBody(trashArray.get(i).body);

                // Затем удаляем сам объект из списка Java (и делаем i--, чтобы не пропустить следующий)
                trashArray.remove(i--);
            }
        }
    }

    // Метод удаления пуль, которые улетели выше верхнего края экрана
    private void updateBullets() {

        // Проходим циклом по всему списку активных пуль
        for (int i = 0; i < bulletArray.size(); i++) {

            // Спрашиваем у пули: вылетела ли она за верх экрана (hasToBeDestroyed())?
            if (bulletArray.get(i).hasToBeDestroyed()) {

                // Удаляем физическое тело пули из физического мира Box2D
                myGdxGame.world.destroyBody(bulletArray.get(i).body);

                // Удаляем пулю из списка пуль Java (и делаем i--, чтобы не пропустить следующий элемент)
                bulletArray.remove(i--);
            }
        }
    }

    // Метод считывания нажатий игрока (пальцем по экрану смартфона или кликом мыши на ПК)
    private void handleInput() {

        // Проверяем: зажат ли экран прямо сейчас?
        if (Gdx.input.isTouched()) {

            // Переводим пиксели окна в виртуальные координаты нашей камеры
            myGdxGame.touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));

            // Проверяем текущее состояние игры через switch
            switch (gameSession.state) {

                // В состоянии нормальной игры
                case PLAYING:

                    // Проверяем клик по кнопке паузы
                    if (pauseButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                        // Приостанавливаем игру
                        gameSession.pauseGame();
                    }

                    // Двигаем корабль за пальцем
                    shipObject.move(myGdxGame.touch);
                    break;

                // В состоянии паузы
                case PAUSED:

                    // Проверяем клик по кнопке выхода в главное меню "Home"
                    if (homeButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                        // Сбрасываем игру при возврате в меню
                        gameSession.startGame();

                        // Переключаем экран на главное меню
                        myGdxGame.setScreen(myGdxGame.menuScreen);
                    }

                    // Проверяем клик по кнопке продолжения
                    if (continueButton.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                        // Возобновляем игру
                        gameSession.resumeGame();
                    }
                    break;

                // В состоянии окончания игры (ENDED)
                case ENDED:

                    // Проверяем клик по кнопке выхода в главное меню "Home"
                    if (homeButton2.isHit(myGdxGame.touch.x, myGdxGame.touch.y)) {

                        // Переключаем экран на главное меню
                        myGdxGame.setScreen(myGdxGame.menuScreen);
                    }
                    break;
            }
        }
    }

    // Метод отрисовки всей графики игры на экране
    private void draw() {

        // Обновляем матрицу проекции камеры
        myGdxGame.camera.update();

        // Передаем отрисовщику SpriteBatch проекцию камеры (масштаб и координаты)
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);

        // Очищаем предыдущий кадр экрана (заливка цветом Color.CLEAR)
        ScreenUtils.clear(Color.CLEAR);

        // Открываем сессию рисования спрайтов
        myGdxGame.batch.begin();

        // Отрисовываем движущийся фоновый рисунок космоса
        backgroundView.draw(myGdxGame.batch);

        // Рисуем картинку корабля игрока
        shipObject.draw(myGdxGame.batch);

        // Рисуем все активные астероиды мусора из списка trashArray
        for (TrashObject trash : trashArray) {
            trash.draw(myGdxGame.batch);
        }

        // Рисуем все активные пули из списка bulletArray
        for (BulletObject bullet : bulletArray) {
            bullet.draw(myGdxGame.batch);
        }

        // Отрисовываем верхнюю полупрозрачную подложку интерфейса
        topBlackoutView.draw(myGdxGame.batch);

        // Отрисовываем текстом текущий счет очков
        scoreTextView.draw(myGdxGame.batch);

        // Отрисовываем сердечки оставшихся жизней на подложке интерфейса
        liveView.draw(myGdxGame.batch);

        // Отрисовываем кнопку паузы на верхней подложке
        pauseButton.draw(myGdxGame.batch);

        // Если игра на паузе — отрисовываем UI меню паузы
        if (gameSession.state == com.GF.game.GameState.PAUSED) {

            // Отрисовываем темное затемнение всего экрана
            fullBlackoutView.draw(myGdxGame.batch);

            // Отрисовываем заголовок "Pause"
            pauseTextView.draw(myGdxGame.batch);

            // Отрисовываем кнопку "Home"
            homeButton.draw(myGdxGame.batch);

            // Отрисовываем кнопку "Continue"
            continueButton.draw(myGdxGame.batch);

        // Если игра завершена — отрисовываем экран результатов и рекордов
        } else if (gameSession.state == com.GF.game.GameState.ENDED) {

            // Отрисовываем полное темное затемнение экрана
            fullBlackoutView.draw(myGdxGame.batch);

            // Отрисовываем заголовок "Last records"
            recordsTextView.draw(myGdxGame.batch);

            // Отрисовываем отформатированный список 5 лучших результатов
            recordsListView.draw(myGdxGame.batch);

            // Отрисовываем кнопку выхода в главное меню "Home"
            homeButton2.draw(myGdxGame.batch);
        }

        // Закрываем сессию рисования спрайтов (выводим картинку на экран)
        myGdxGame.batch.end();
    }
}
