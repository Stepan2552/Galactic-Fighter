package objects;

// Импортируем инструмент для пакетной отрисовки картинок и текстур на экране
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
// Импортируем двумерный вектор (X, Y) для расчета направления и силы тяги
import com.badlogic.gdx.math.Vector2;
// Импортируем трехмерный вектор (X, Y, Z) для получения координат нажатия на экран
import com.badlogic.gdx.math.Vector3;
// Импортируем класс физического мира Box2D
import com.badlogic.gdx.physics.box2d.World;
// Импортируем инструмент TimeUtils для получения текущего игрового времени в миллисекундах
import com.badlogic.gdx.utils.TimeUtils;
// Импортируем класс с настройками игры
import com.GF.game.GameSettings;

// Класс космического корабля игрока. Расширяет GameObject, добавляя управление и стрельбу.
public class ShipObject extends GameObject {

    // Переменная для сохранения времени (в миллисекундах), когда произошел последний выстрел
    private long lastShotTime;

    // Переменная количества оставшихся жизней корабля
    int livesLeft;

    // Конструктор корабля: вызывается один раз при создании корабля на экране игры
    public ShipObject(int x, int y, int width, int height, String texturePath, World world) {

        // Вызываем конструктор родителя GameObject для загрузки картинки корабля, бита SHIP_BIT и создания тела в Box2D
        super(texturePath, x, y, width, height, GameSettings.SHIP_BIT, world);

        // Инициализируем количество жизней корабля значением 3
        livesLeft = 3;

        // Устанавливаем линейное торможение (сопротивление среды = 10).
        // Без этого корабль скользил бы по экрану как по льду и не останавливался.
        body.setLinearDamping(10);
    }

    // Переопределенный метод обработки попадания в корабль
    @Override
    public void hit() {

        // Вычитаем одну жизнь при попадании в корабль
        livesLeft -= 1;
    }

    // Метод проверки: жив ли еще корабль (остались ли у него жизни)
    public boolean isAlive() {

        // Возвращаем true, если количество жизней строго больше 0
        return livesLeft > 0;
    }

    // Геттер количества оставшихся жизней корабля
    public int getLiveLeft() {

        // Возвращаем текущее значение переменной livesLeft
        return livesLeft;
    }

    // Метод перемещения корабля: прикладывает к кораблю силу в сторону пальца игрока (vector3)
    public void move(Vector3 vector3) {

        // Прикладываем силу тяги двигателя к центру физического тела корабля
        body.applyForceToCenter(
            // Создаем вектор силы: расстояние от корабля до пальца умножаем на коэффициент тяги
            new Vector2(
                (vector3.x - getX()) * GameSettings.SHIP_FORCE_RATIO, // Сила по горизонтали (X)
                (vector3.y - getY()) * GameSettings.SHIP_FORCE_RATIO  // Сила по вертикали (Y)
            ),
            // Флаг awake = true: говорит движку Box2D разбудить тело корабля для движения
            true
        );
    }

    // Метод удержания корабля в рамках игрового экрана (чтобы он не улетел за края)
    private void putInFrame() {

        // Проверяем верх: корабль не должен подниматься выше середины экрана
        if (getY() > (GameSettings.SCREEN_HEIGHT / 2f - height / 2f)) {
            // Если поднялся выше — принудительно возвращаем его на допустимую высоту
            setY(GameSettings.SCREEN_HEIGHT / 2 - height / 2);
        }

        // Проверяем низ: корабль не должен опускаться ниже видимого края экрана
        if (getY() <= (height / 2f)) {
            // Если опустился слишком низко — возвращаем его на нижнюю границу
            setY(height / 2);
        }

        // Проверяем левый край: если корабль полностью улетел влево за экран
        if (getX() < (-width / 2f)) {
            // Телепортируем его на правый край экрана (эффект замкнутого космоса)
            setX(GameSettings.SCREEN_WIDTH);
        }

        // Проверяем правый край: если корабль полностью улетел вправо за экран
        if (getX() > (GameSettings.SCREEN_WIDTH + width / 2f)) {
            // Телепортируем его на левый край экрана
            setX(0);
        }
    }

    // Метод отрисовки корабля: вызывается LibGDX в каждом кадре игры
    @Override
    public void draw(SpriteBatch batch) {

        // Сначала корректируем координаты, удерживая корабль в границах экрана
        putInFrame();

        // Затем вызываем базовый метод GameObject, который рисует текстуру корабля в нужной точке
        super.draw(batch);
    }

    // Метод проверки: готов ли корабль сделать следующий выстрел?
    public boolean needToShoot() {

        // Проверяем: разница между текущим временем и временем прошлого выстрела
        // должна быть больше либо равна времени перезарядки орудия (кулдауну)
        if (TimeUtils.millis() - lastShotTime >= GameSettings.SHOOTING_COOL_DOWN) {

            // Если время пришло, перезаписываем время последнего выстрела на текущее
            lastShotTime = TimeUtils.millis();

            // Возвращаем true — корабль дает команду: "Огонь!"
            return true;
        }

        // Если перезарядка еще длится — возвращаем false (выстрел запрещен)
        return false;
    }
}
