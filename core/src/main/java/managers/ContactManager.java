package managers;

// Импортируем объект Contact, который содержит информацию о столкнувшихся телах
import com.badlogic.gdx.physics.box2d.Contact;
// Импортируем ContactImpulse, содержащий данные о силе импульса при ударе
import com.badlogic.gdx.physics.box2d.ContactImpulse;
// Импортируем интерфейс ContactListener для слушателя событий физических столкновений
import com.badlogic.gdx.physics.box2d.ContactListener;
// Импортируем Fixture для работы с фикстурами столкнувшихся физических тел
import com.badlogic.gdx.physics.box2d.Fixture;
// Импортируем Manifold, содержащий точечную геометрическую информацию о контакте
import com.badlogic.gdx.physics.box2d.Manifold;
// Импортируем World — физический мир Box2D, где происходят взаимодействия
import com.badlogic.gdx.physics.box2d.World;
// Импортируем GameSettings для битовых масок столкновений
import com.GF.game.GameSettings;
// Импортируем базовый класс GameObject для работы с userData фикстур
import objects.GameObject;

// Класс ContactManager управляет слушателем событий столкновений (коллизий) в мире Box2D
public class ContactManager {

    // Объект физического мира World, в котором регистрируются столкновения
    World world;

    // Конструктор ContactManager, принимающий физический мир Box2D в качестве параметра
    public ContactManager(World world) {

        // Сохраняем переданный физический мир world в поле текущего класса
        this.world = world;

        // Назначаем нашему физическому миру world слушатель контактов (ContactListener)
        world.setContactListener(new ContactListener() {

            // Метод beginContact() вызывается автоматически в момент, когда два физических тела начинают касаться друг друга
            @Override
            public void beginContact(Contact contact) {

                // Получаем первую столкнувшуюся фикстуру из объекта контакта
                Fixture fixA = contact.getFixtureA();

                // Получаем вторую столкнувшуюся фикстуру из объекта контакта
                Fixture fixB = contact.getFixtureB();

                // Извлекаем битовую маску категории первой фикстуры (TRASH_BIT, SHIP_BIT или BULLET_BIT)
                int cDef = fixA.getFilterData().categoryBits;

                // Извлекаем битовую маску категории второй фикстуры (TRASH_BIT, SHIP_BIT или BULLET_BIT)
                int cDef2 = fixB.getFilterData().categoryBits;

                // Проверяем: произошло ли столкновение мусор-пуля ИЛИ мусор-корабль?
                if (cDef == GameSettings.TRASH_BIT && cDef2 == GameSettings.BULLET_BIT
                 || cDef2 == GameSettings.TRASH_BIT && cDef == GameSettings.BULLET_BIT
                 || cDef == GameSettings.TRASH_BIT && cDef2 == GameSettings.SHIP_BIT
                 || cDef2 == GameSettings.TRASH_BIT && cDef == GameSettings.SHIP_BIT) {

                    // Вызываем метод hit() у первого столкнувшегося игрового объекта
                    ((GameObject) fixA.getUserData()).hit();

                    // Вызываем метод hit() у второго столкнувшегося игрового объекта
                    ((GameObject) fixB.getUserData()).hit();
                }
            }

            // Метод endContact() вызывается автоматически, когда два тела прекращают касаться друг друга
            @Override
            public void endContact(Contact contact) {

                // Код, выполняющийся после завершения физического контакта
            }

            // Метод preSolve() вызывается перед тем, как Box2D рассчитает физический отскок/трение для участников контакта
            @Override
            public void preSolve(Contact contact, Manifold oldManifold) {

                // Код, выполняющийся перед вычислением результатов всех контактов
            }

            // Метод postSolve() вызывается сразу после расчета физики импульса и силы удара при столкновении
            @Override
            public void postSolve(Contact contact, ContactImpulse impulse) {

                // Код, выполняющийся сразу после вычислений контактов
            }
        });
    }
}
