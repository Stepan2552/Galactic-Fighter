package objects;

// Импортируем класс Vector2 для работы с двумерными векторами (скорость по осям X и Y)
import com.badlogic.gdx.math.Vector2;
// Импортируем класс World, представляющий физический мир Box2D, где действуют законы физики
import com.badlogic.gdx.physics.box2d.World;
// Импортируем наш класс с настройками игры для доступа к константам размеров и скоростей
import com.GF.game.GameSettings;

// Класс BulletObject описывает снаряд (пулю). Он наследует GameObject, получая текстуру и физическое тело.
public class BulletObject extends GameObject {

    // Флаг попадания пули в объект (true — произошло попадание и пулю нужно уничтожить)
    private boolean wasHit;

    // Конструктор пули: принимает начальные координаты (x, y), размеры, картинку и мир Box2D
    public BulletObject(int x, int y, int width, int height, String texturePath, World world) {

        // Вызываем конструктор базового класса GameObject: передаем картинку, координаты, размеры, бит BULLET_BIT и мир Box2D
        super(texturePath, x, y, width, height, GameSettings.BULLET_BIT, world);

        // Инициализируем флаг попадания значением false (при создании пуля еще ни обо что не ударилась)
        wasHit = false;

        // Включаем специальный режим высокой точности столкновений CCD (Continuous Collision Detection).
        // Это нужно, чтобы быстролетящая пуля не "перепрыгивала" сквозь препятствия между кадрами.
        body.setBullet(true);

        // Превращаем физическое тело пули в "сенсор" (триггер).
        // Сенсор не имеет твёрдости: пуля свободно пролетает сквозь корабль игрока и не толкает его,
        // но при этом игра зафиксирует столкновение, когда пуля коснётся астероида.
        body.getFixtureList().first().setSensor(true);

        // Задаем пуле постоянную скорость: 0 по горизонтали (X) и BULLET_VELOCITY вверх по вертикали (Y).
        body.setLinearVelocity(new Vector2(0, GameSettings.BULLET_VELOCITY));
    }

    // Переопределенный метод обработки попадания пули в цель
    @Override
    public void hit() {

        // Устанавливаем флаг попадания в значение true
        wasHit = true;
    }

    // Метод проверки: должна ли пуля быть уничтожена (при попадании ИЛИ вылете за экран)?
    public boolean hasToBeDestroyed() {

        // Возвращаем true, если произошло попадание (wasHit) ИЛИ если пуля вылетела за верхний край экрана
        return wasHit || (getY() - height / 2 > GameSettings.SCREEN_HEIGHT);
    }
}
