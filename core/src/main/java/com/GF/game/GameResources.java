package com.GF.game;

// Класс GameResources служит единым каталогом путей ко всем ресурсам (картинкам, звукам).
// Это удобно: если картинка переедет в другую папку, путь придется поменять только здесь в одном месте.
public class GameResources {

    // Путь к файлу изображения космического корабля игрока внутри папки assets/
    public static final String SHIP_IMG_PATH = "textures/ship.png";

    // Путь к файлу изображения космического мусора (астероида) внутри папки assets/
    public static final String TRASH_IMG_PATH = "textures/trash.png";

    // Путь к файлу изображения снаряда (пули) внутри папки assets/
    public static final String BULLET_IMG_PATH = "textures/bullet.png";

    // Путь к файлу фонового изображения космоса внутри папки assets/
    public static final String BACKGROUND_IMG_PATH = "textures/background.png";

    // Путь к файлу изображения верхней полупрозрачной плашки UI
    public static final String BLACKOUT_TOP_IMG_PATH = "textures/blackout_top.png";

    // Путь к файлу изображения иконки жизни (сердечка)
    public static final String LIVE_IMG_PATH = "textures/life.png";

    // Путь к файлу векторного шрифта Montserrat-Bold внутри папки assets/
    public static final String FONT_PATH = "fonts/Montserrat-Bold.ttf";

    // Путь к файлу изображения кнопки паузы
    public static final String PAUSE_IMG_PATH = "textures/pause_icon.png";

    // Путь к текстуре полного затемнения экрана (блэкаут)
    public static final String BLACKOUT_FULL_IMG_PATH = "textures/blackout_full.png";

    // Путь к текстуре короткой кнопки UI
    public static final String BUTTON_SHORT_BG_IMG_PATH = "textures/button_background_short.png";

    // Путь к текстуре длинной кнопки UI
    public static final String BUTTON_LONG_BG_IMG_PATH = "textures/button_background_long.png";

    // Путь к файлу фоновой музыки
    public static final String BACKGROUND_MUSIC_PATH = "sounds/background_music.mp3";

    // Путь к файлу звукового эффекта выстрела
    public static final String SHOOT_SOUND_PATH = "sounds/shoot.mp3";

    // Путь к файлу звукового эффекта взрыва/уничтожения
    public static final String DESTROY_SOUND_PATH = "sounds/destroy.mp3";

    // Путь к текстуре средней полупрозрачной подложки (блэкаут)
    public static final String BLACKOUT_MIDDLE_IMG_PATH = "textures/blackout_middle.png";
}
