package objects;

// Импортируем Texture для хранения картинки/спрайта объекта
import com.badlogic.gdx.graphics.Texture;
// Импортируем SpriteBatch для отрисовки текстуры в окне игры
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
// Импортируем Body — твердое или динамическое физическое тело Box2D
import com.badlogic.gdx.physics.box2d.Body;
// Импортируем BodyDef — параметры создания физического тела (тип, позиция)
import com.badlogic.gdx.physics.box2d.BodyDef;
// Импортируем CircleShape — круглая форма для коллизий (столкновений)
import com.badlogic.gdx.physics.box2d.CircleShape;
// Импортируем FixtureDef — свойства материала тела (плотность, трение, форма)
import com.badlogic.gdx.physics.box2d.FixtureDef;
// Импортируем Fixture — закрепленную на теле форму со свойствами материала
import com.badlogic.gdx.physics.box2d.Fixture;
// Импортируем World — физический мир Box2D
import com.badlogic.gdx.physics.box2d.World;
// Импортируем настройки игры (масштаб SCALE)
import com.GF.game.GameSettings;

// Базовый класс для всех физических объектов в игре (корабль, пуля, мусор)
public class GameObject {

    // Графическая текстура (картинка) объекта
    public Texture texture;

    // Физическое тело объекта в мире Box2D
    public Body body;

    // Ширина объекта в пикселях экрана
    public int width;

    // Высота объекта в пикселях экрана
    public int height;

    // Битовая маска категории столкновений для Box2D
    public short cBits;

    // Конструктор: создает графическую и физическую часть игрового объекта
    public GameObject(String texturePath, int x, int y, int width, int height, short cBits, World world) {

        // Сохраняем ширину объекта
        this.width = width;

        // Сохраняем высоту объекта
        this.height = height;

        // Сохраняем битовую маску категории столкновений объекта
        this.cBits = cBits;

        // Загружаем картинку объекта по переданному пути
        texture = new Texture(texturePath);

        // Создаем физическое тело в мире Box2D и привязываем к переменной body
        body = createBody(x, y, world);
    }

    // Приватный метод создания физического тела в мире Box2D
    private Body createBody(float x, float y, World world) {

        // 1. Создаем шаблон (описание) будущего тела
        BodyDef def = new BodyDef();

        // Указываем тип DynamicBody (подвижное тело, на которое действуют силы и скорости)
        def.type = BodyDef.BodyType.DynamicBody;

        // Запрещаем телу вращаться (корабль и пули не должны крутиться вокруг своей оси)
        def.fixedRotation = true;

        // Создаем само тело в мире world по нашему описанию
        Body body = world.createBody(def);

        // 2. Задаем форму коллизии — круг
        CircleShape circleShape = new CircleShape();

        // Радиус круга берем как половину наибольшей стороны объекта, переведенную в метры Box2D (через SCALE)
        circleShape.setRadius(Math.max(width, height) * GameSettings.SCALE / 2f);

        // 3. Создаем свойства материала (фикстуру)
        FixtureDef fixtureDef = new FixtureDef();

        // Назначаем круглую форму
        fixtureDef.shape = circleShape;

        // Плотность материала (масса тела)
        fixtureDef.density = 0.1f;

        // Сила трения при касании
        fixtureDef.friction = 1f;

        // Устанавливаем битовую маску категории столкновения в фильтр фикстуры
        fixtureDef.filter.categoryBits = cBits;

        // Прикрепляем созданную фикстуру (материал и форму) к нашему физическому телу
        Fixture fixture = body.createFixture(fixtureDef);

        // Сохраняем ссылку на текущий игровой объект (this) в userData фикстуры
        fixture.setUserData(this);

        // Освобождаем память от временного объекта формы круга (он уже скопирован в тело)
        circleShape.dispose();

        // Телепортируем тело в начальную позицию (x, y), переведя пиксели в метры Box2D
        body.setTransform(x * GameSettings.SCALE, y * GameSettings.SCALE, 0);

        // Возвращаем готовое физическое тело
        return body;
    }

    // Метод обработки попадания/столкновения объектов (переопределяется в дочерних классах)
    public void hit() {

        // Базовая реализация (по умолчанию ничего не делает)
    }

    // Геттер: возвращает экранную координату X центра объекта в пикселях
    public int getX() {

        // Делим метры Box2D на коэффициент SCALE, чтобы получить пиксели экрана
        return (int) (body.getPosition().x / GameSettings.SCALE);
    }

    // Геттер: возвращает экранную координату Y центра объекта в пикселях
    public int getY() {

        // Делим метры Box2D на коэффициент SCALE, чтобы получить пиксели экрана
        return (int) (body.getPosition().y / GameSettings.SCALE);
    }

    // Сеттер: принудительно задает новую координату X в пикселях
    public void setX(int x) {

        // Переводим пиксели в метры (x * SCALE) и перемещаем физическое тело
        body.setTransform(x * GameSettings.SCALE, body.getPosition().y, 0);
    }

    // Сеттер: принудительно задает новую координату Y в пикселях
    public void setY(int y) {

        // Переводим пиксели в метры (y * SCALE) и перемещаем физическое тело
        body.setTransform(body.getPosition().x, y * GameSettings.SCALE, 0);
    }

    // Метод отрисовки текстуры в координатах тела Box2D
    public void draw(SpriteBatch batch) {

        // Рисуем текстуру так, чтобы ее центр совпадал с центром физического тела (с вычитанием половины ширины и высоты)
        batch.draw(texture, getX() - (width / 2f), getY() - (height / 2f), width, height);
    }

    // Метод очистки ресурсов из памяти видеокарты при уничтожении объекта
    public void dispose() {

        // Удаляем загруженную текстуру из видеопамяти
        texture.dispose();
    }
}
