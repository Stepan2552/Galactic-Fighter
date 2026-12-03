package com.GF.game;

// Импортируем главный объект окружения LibGDX для работы с внутренними файлами (Gdx.files)
import com.badlogic.gdx.Gdx;
// Импортируем класс цвета Color для настройки цвета генерируемого шрифта
import com.badlogic.gdx.graphics.Color;
// Импортируем BitmapFont — растровый шрифт LibGDX, используемый для отрисовки текста
import com.badlogic.gdx.graphics.g2d.BitmapFont;
// Импортируем генератор шрифтов FreeTypeFontGenerator из пакета freetype
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;

// Класс FontBuilder утилита для сборки и генерации растровых шрифтов BitmapFont из файлов TTF
public class FontBuilder {

    // Статический метод генерации растрового шрифта по размеру, цвету и пути к TTF файлу
    public static BitmapFont generate(int size, Color color, String fontPath) {

        // Создаем генератор шрифта из файла по указанному внутреннему пути
        FreeTypeFontGenerator generator = new FreeTypeFontGenerator(Gdx.files.internal(fontPath));

        // Создаем объект параметров настройки генерации шрифта (размер, цвет и т.д.)
        FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();

        // Константа со всеми латинскими и кириллическими символами для генерации генератором
        parameter.characters = FreeTypeFontGenerator.DEFAULT_CHARS + "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯабвгдеёжзийклмнопрстуфхцчшщъыьэюя№";

        // Устанавливаем размер шрифта в пикселях
        parameter.size = size;

        // Устанавливаем цвет шрифта
        parameter.color = color;

        // Генерируем готовый объект растрового шрифта BitmapFont с заданными параметрами
        BitmapFont font = generator.generateFont(parameter);

        // Освобождаем ресурсы временного генератора шрифтов из памяти
        generator.dispose();

        // Возвращаем сгенерированный растровый шрифт
        return font;
    }
}
