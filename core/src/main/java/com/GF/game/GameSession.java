package com.GF.game;

// Импортируем утилиту TimeUtils для измерения системного времени игры в миллисекундах
import com.badlogic.gdx.utils.TimeUtils;
// Импортируем утилиты списков ArrayList и MemoryManager для рекордов
import java.util.ArrayList;
import managers.MemoryManager;

// Класс GameSession управляет текущей игровой сессией (временем игры, таймерами появления мусора и нарастанием сложности).
public class GameSession {

    // Приватная переменная набранных очков
    private int score;

    // Количество сбитых астероидов/мусора
    int destructedTrashNumber;

    // Текущее состояние игры (PLAYING, PAUSED, ENDED)
    public GameState state;

    // Временная метка (в миллисекундах), когда игра была поставлена на паузу
    public long pauseStartTime;

    // Временная метка (в миллисекундах), когда должен появиться следующий объект космического мусора
    public long nextTrashSpawnTime;

    // Временная метка (в миллисекундах), когда началась текущая игра
    public long sessionStartTime;

    // Конструктор игровой сессии: вызывается при создании игры и сразу запускает отсчет
    public GameSession() {

        // Вызываем метод запуска игры
        startGame();
    }

    // Метод регистрации уничтожения одного астероида
    public void destructionRegistration() {

        // Увеличиваем счетчик сбитого мусора на 1
        destructedTrashNumber += 1;
    }

    // Метод обновления набранных очков игры
    public void updateScore() {

        // Формула расчета очков: время игры в десятых долях секунды плюс по 100 очков за каждый сбитый мусор
        score = (int) (TimeUtils.millis() - sessionStartTime) / 100 + destructedTrashNumber * 100;
    }

    // Геттер текущего значения очков
    public int getScore() {

        // Возвращаем текущий счет
        return score;
    }

    // Метод завершения игры (установка состояния ENDED и вставка результата в таблицу рекордов)
    public void endGame() {

        // Обновляем текущий счет очков
        updateScore();

        // Устанавливаем новое состояние сессии — ENDED
        state = GameState.ENDED;

        // Загружаем таблицу рекордов из памяти
        ArrayList<Integer> recordsTable = MemoryManager.loadRecordTable();

        // Если ранее таблица рекордов не создавалась — делаем новый список
        if (recordsTable == null) {

            // Создаем новый пустой список рекордов
            recordsTable = new ArrayList<>();
        }

        // Поиск позиции для вставки текущего результата (от наибольшего к наименьшему)
        int foundIdx = 0;
        for (; foundIdx < recordsTable.size(); foundIdx++) {

            // Если нашли результат, который меньше нашего — останавливаемся
            if (recordsTable.get(foundIdx) < getScore()) break;
        }

        // Вставляем текущий счет на найденный индекс
        recordsTable.add(foundIdx, getScore());

        // Сохраняем обновленную таблицу рекордов в постоянную память
        MemoryManager.saveTableOfRecords(recordsTable);
    }

    // Метод старта или перезапуска игры
    public void startGame() {

        // Устанавливаем начальное состояние игры — идет игра (PLAYING)
        state = GameState.PLAYING;

        // Сбрасываем количество сбитого мусора и счет
        destructedTrashNumber = 0;
        score = 0;

        // Запоминаем текущее системное время как время старта игры
        sessionStartTime = TimeUtils.millis();

        // Запоминаем текущее системное время как время старта игры
        sessionStartTime = TimeUtils.millis();

        // Вычисляем время появления самого первого астероида:
        // к текущему времени прибавляем 2000 мс (STARTING_TRASH_APPEARANCE_COOL_DOWN), помноженное на начальный коэффициент сложности
        nextTrashSpawnTime = sessionStartTime + (long) (GameSettings.STARTING_TRASH_APPEARANCE_COOL_DOWN * getTrashPeriodCoolDown());
    }

    // Метод перевода игры в состояние паузы
    public void pauseGame() {

        // Меняем состояние игры на PAUSED
        state = GameState.PAUSED;

        // Фиксируем текущее время старта паузы в миллисекундах
        pauseStartTime = TimeUtils.millis();
    }

    // Метод возобновления игры после паузы
    public void resumeGame() {

        // Меняем состояние игры обратно на PLAYING
        state = GameState.PLAYING;

        // Считаем длительность прошедшей паузы в миллисекундах
        long pauseDuration = TimeUtils.millis() - pauseStartTime;

        // Корректируем время старта сессии, добавляя длительность паузы
        sessionStartTime += pauseDuration;

        // Корректируем время спавна следующего мусора, сдвигая его вперед на длительность паузы
        nextTrashSpawnTime += pauseDuration;
    }

    // Метод проверки: пришло ли время создать новый кусок мусора на экране?
    public boolean shouldSpawnTrash() {

        // Сравниваем: если текущее время на часах уже больше или равно запланированному времени спавна
        if (nextTrashSpawnTime <= TimeUtils.millis()) {

            // Рассчитываем время появления следующего куска мусора в будущем
            nextTrashSpawnTime = TimeUtils.millis() + (long) (GameSettings.STARTING_TRASH_APPEARANCE_COOL_DOWN * getTrashPeriodCoolDown());

            // Возвращаем true — сигнал экрану: "Создай новый мусор!"
            return true;
        }

        // Если время еще не подошло — возвращаем false
        return false;
    }

    // Приватный математический метод для расчета нарастания сложности со временем игры
    private float getTrashPeriodCoolDown() {

        // Считаем, сколько секунд длится игра: (TimeUtils.millis() - sessionStartTime) / 1000
        // Применяем экспоненту: со временем этот коэффициент плавно уменьшается от 1.0 до меньших значений,
        // поэтому паузы между появлением астероидов становятся короче, а игра — сложнее и динамичнее!
        return (float) Math.exp(-0.001 * (TimeUtils.millis() - sessionStartTime) / 1000);
    }
}
