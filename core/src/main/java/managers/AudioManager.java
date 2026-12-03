package managers;

// Импортируем главный объект Gdx для доступа к аудиосистеме Gdx.audio
import com.badlogic.gdx.Gdx;
// Импортируем интерфейс Music для работы с длинным фоновым аудио
import com.badlogic.gdx.audio.Music;
// Импортируем интерфейс Sound для проигрывания коротких звуковых эффектов
import com.badlogic.gdx.audio.Sound;
// Импортируем каталог путей к ресурсам GameResources
import com.GF.game.GameResources;

// Класс AudioManager управляет загрузкой, воспроизведением и репродукцией музыки и звуков в игре
public class AudioManager {

    // Флаг включения/выключения звуковых эффектов
    public boolean isSoundOn;

    // Флаг включения/выключения фоновой музыки
    public boolean isMusicOn;

    // Уровень общей громкости (0.0f - 1.0f)
    public float masterVolume;

    // Уровень громкости музыки (0.0f - 1.0f)
    public float musicVolume;

    // Уровень громкости звуковых эффектов (0.0f - 1.0f)
    public float soundVolume;

    // Объект фоновой музыки
    public Music backgroundMusic;

    // Звуковой эффект выстрела пули
    public Sound shootSound;

    // Звуковой эффект взрыва/уничтожения астероида
    public Sound explosionSound;

    // Конструктор AudioManager: загружает аудиофайлы из ресурсов и запускает фоновую музыку
    public AudioManager() {

        // Загружаем трек фоновой музыки из папки assets/sounds/
        backgroundMusic = Gdx.audio.newMusic(Gdx.files.internal(GameResources.BACKGROUND_MUSIC_PATH));

        // Загружаем короткий звуковой эффект выстрела
        shootSound = Gdx.audio.newSound(Gdx.files.internal(GameResources.SHOOT_SOUND_PATH));

        // Загружаем короткий звуковой эффект взрыва
        explosionSound = Gdx.audio.newSound(Gdx.files.internal(GameResources.DESTROY_SOUND_PATH));

        // Включаем зацикливание фоновой музыки для непрерывного звучания
        backgroundMusic.setLooping(true);

        // Обновляем все настройки громкости и проигрывания
        updateVolumeSettings();
    }

    // Метод обновления и применения громкостей и флагов воспроизведения
    public void updateVolumeSettings() {

        // Загружаем актуальное значение общего флага музыки
        isMusicOn = MemoryManager.loadIsMusicOn();

        // Загружаем актуальное значение флага звуковых эффектов
        isSoundOn = MemoryManager.loadIsSoundOn();

        // Загружаем общую громкость
        masterVolume = MemoryManager.loadMasterVolume();

        // Загружаем громкость музыки
        musicVolume = MemoryManager.loadMusicVolume();

        // Загружаем громкость звуковых эффектов
        soundVolume = MemoryManager.loadSoundVolume();

        // Расчитываем итоговую громкость музыки
        float effectiveMusicVolume = isMusicOn ? (musicVolume * masterVolume * 0.3f) : 0.0f;

        // Применяем итоговую громкость к треку фоновой музыки
        backgroundMusic.setVolume(effectiveMusicVolume);

        // Если музыка включена и громкость больше нуля — проигрываем
        if (isMusicOn && effectiveMusicVolume > 0) {

            // Если трек еще не играет — запускаем
            if (!backgroundMusic.isPlaying()) {

                // Запускаем музыку
                backgroundMusic.play();
            }

        // Иначе останавливаем фоновую музыку
        } else {

            // Приостанавливаем проигрывание
            backgroundMusic.pause();
        }
    }

    // Метод вычисления эффективной громкости выстрела
    public float getShootVolume() {

        // Возвращаем перемноженную громкость звуков и мастер-громкость
        return isSoundOn ? (soundVolume * masterVolume) : 0.0f;
    }

    // Метод вычисления эффективной громкости взрыва
    public float getExplosionVolume() {

        // Возвращаем итоговую громкость взрыва
        return isSoundOn ? (soundVolume * masterVolume * 0.2f) : 0.0f;
    }

    // Метод сохранения и применения нового значения общей громкости
    public void setMasterVolume(float vol) {

        // Сохраняем общую громкость в памяти
        MemoryManager.saveMasterVolume(vol);

        // Обновляем аудионастройки
        updateVolumeSettings();
    }

    // Метод сохранения и применения новой громкости музыки
    public void setMusicVolume(float vol) {

        // Сохраняем громкость музыки в памяти
        MemoryManager.saveMusicVolume(vol);

        // Обновляем аудионастройки
        updateVolumeSettings();
    }

    // Метод сохранения и применения новой громкости звуков
    public void setSoundVolume(float vol) {

        // Сохраняем громкость звуковых эффектов в памяти
        MemoryManager.saveSoundVolume(vol);

        // Обновляем аудионастройки
        updateVolumeSettings();
    }

    // Метод переключения флага музыки
    public void updateMusicFlag() {

        // Обновляем настройки громкости
        updateVolumeSettings();
    }

    // Метод переключения флага звуков
    public void updateSoundFlag() {

        // Обновляем настройки громкости
        updateVolumeSettings();
    }
}
