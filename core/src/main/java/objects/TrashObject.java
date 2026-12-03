package objects;

// Импортируем двумерный вектор Vector2 для задания скорости полета
import com.badlogic.gdx.math.Vector2;
// Импортируем класс физического мира World
import com.badlogic.gdx.physics.box2d.World;
// Импортируем класс настроек игры (размеры экрана, скорости)
import com.GF.game.GameSettings;
// Импортируем генератор случайных чисел Random для случайной позиции появления
import java.util.Random;

// Класс TrashObject описывает космический мусор (астероид), летящий сверху вниз.
public class TrashObject extends GameObject {

    // Минимальный отступ от левого и правого края экрана в пикселях (чтобы мусор не появлялся вплотную к стенке)
    private static final int paddingHorizontal = 30;

    // Переменная количества оставшихся жизней (прочности) мусора
    private int livesLeft;

    // Конструктор мусора: принимает ширину, высоту, путь к картинке и физический мир
    public TrashObject(int width, int height, String texturePath, World world) {

        // Вызываем базовый конструктор GameObject
        super(
            // Передаем путь к файлу текстуры
            texturePath,

            // Случайно рассчитываем координату X появления:
            // берем ширину экрана, отнимаем отступы и получаем случайное число в этом диапазоне
            width / 2 + paddingHorizontal + (new Random()).nextInt(GameSettings.SCREEN_WIDTH - 2 * paddingHorizontal - width),

            // Координата Y появления: ровно над верхним краем экрана (высота экрана + половина высоты самого астероида)
            GameSettings.SCREEN_HEIGHT + height / 2,

            // Ширина астероида в пикселях
            width,

            // Высота астероида в пикселях
            height,

            // Передаем битовую маску категории столкновения для мусора
            GameSettings.TRASH_BIT,

            // Передаем физический мир Box2D
            world
        );

        // Инициализируем количество жизней (прочность) астероида значением 1
        livesLeft = 1;

        // Задаем физическому телу мусора скорость:
        // 0 по горизонтали (X) и -TRASH_VELOCITY по вертикали (Y) — знак минус направляет полет вниз
        body.setLinearVelocity(new Vector2(0, -GameSettings.TRASH_VELOCITY));
    }

    // Переопределенный метод обработки попадания в астероид
    @Override
    public void hit() {

        // Уменьшаем запас жизней астероида на 1 при столкновении
        livesLeft -= 1;
    }

    // Метод проверки: уничтожен ли астероид (остались ли у него жизни)
    public boolean isAlive() {

        // Возвращаем true, если запас жизней строго больше 0
        return livesLeft > 0;
    }

    // Метод проверки: виден ли еще астероид на экране и жив ли он?
    public boolean isInFrame() {

        // Возвращаем true, если астероид еще не пролетел нижнюю границу экрана И его жизни > 0
        return getY() + height / 2 > 0 && isAlive();
    }
}
