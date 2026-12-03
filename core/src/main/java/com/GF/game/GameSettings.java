package com.GF.game;

// Класс GameSettings содержит глобальные константы (неизменяемые настройки) всей игры.
// Все переменные здесь static (доступны без создания объекта через new) и final (их нельзя изменить).
public class GameSettings {

    // Логическая ширина игрового экрана в пикселях (720 точек)
    public static final int SCREEN_WIDTH = 720;

    // Логическая высота игрового экрана в пикселях (1280 точек, вертикальный формат смартфона)
    public static final int SCREEN_HEIGHT = 1280;

    // Шаг времени для обновления физики Box2D (1/60 секунды = 60 кадров в секунду)
    public static final float STEP_TIME = 1f / 60;

    // Количество итераций расчета скорости физических тел за один шаг (точность расчета скоростей)
    public static final int VELOCITY_ITERATIONS = 6;

    // Количество итераций расчета позиций физических тел за один шаг (точность позиционирования)
    public static final int POSITION_ITERATIONS = 6;

    // Коэффициент перевода пикселей экрана в метры мира Box2D (1 пиксель = 0.05 метра)
    public static final float SCALE = 0.05f;

    // Ширина космического корабля игрока в пикселях
    public static final int SHIP_WIDTH = 150;

    // Высота космического корабля игрока в пикселях
    public static final int SHIP_HEIGHT = 150;

    // Коэффициент силы тяги двигателей корабля (чем выше число, тем быстрее корабль летит за пальцем)
    public static final float SHIP_FORCE_RATIO = 10f;

    // Скорость падения космического мусора сверху вниз (в метрах в секунду Box2D)
    public static final float TRASH_VELOCITY = 20f;

    // Начальный интервал между появлением объектов мусора в миллисекундах (2000 мс = 2 секунды)
    public static final long STARTING_TRASH_APPEARANCE_COOL_DOWN = 2000;

    // Ширина спрайта космического мусора в пикселях
    public static final int TRASH_WIDTH = 140;

    // Высота спрайта космического мусора в пикселях
    public static final int TRASH_HEIGHT = 100;

    // Скорость полета пули вверх (в метрах в секунду Box2D — высокая скорость для быстрого выстрела)
    public static final float BULLET_VELOCITY = 200f;

    // Ширина пули в пикселях (узкая полоска)
    public static final int BULLET_WIDTH = 20;

    // Высота пули в пикселях (вытянутый снаряд)
    public static final int BULLET_HEIGHT = 45;

    // Время перезарядки орудия в миллисекундах (500 мс = 0.5 секунды между выстрелами)
    public static final long SHOOTING_COOL_DOWN = 500;

    // Битовая маска категории коллизий для космического мусора
    public static final short TRASH_BIT = 1;

    // Битовая маска категории коллизий для космического корабля
    public static final short SHIP_BIT = 2;

    // Битовая маска категории коллизий для пули
    public static final short BULLET_BIT = 4;
}
