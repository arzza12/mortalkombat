package fighter;

import gui.Design;
import java.awt.Image; // Добавлен импорт для Image

public class Player extends Entity {
    private int points;
    private int valueOfExp;
    private int expToNextLevel;
    private boolean isDefending;
    private Image photo; // Добавлено поле photo

    public Player() {
        this.name = "Player";
        this.points = 0;
        this.level = 1;
        this.maxHp = 100;
        this.currentHp = maxHp;
        this.damage = 20;
        this.valueOfExp = 0;
        this.expToNextLevel = 100;
        this.isDefending = false;
        this.photo = Design.playerImage; // Инициализация photo
    }

    public void calculatePoints(int currentHP, int maxHP) {
        points += (currentHP * 100 / maxHP);
    }

    public void calculateExp(Enemy enemy, int numberLocation) {
        valueOfExp += enemy.getLevel() * numberLocation * 10;
    }

    public void calculatePlayerLevel(int numberDefeatedEnemies, boolean flagDebug) {
        if (flagDebug) {
            level = 100;
            maxHp = 5000;
            currentHp = 5000;
            damage = 5000;
        } else {
            int newLevel = numberDefeatedEnemies / 2 + 1;
            if (newLevel > level) {
                level = newLevel;
                maxHp += 20;
                currentHp = maxHp;
                damage += 10;
                expToNextLevel += 100;
            }
        }
    }

    public int getPoints() {
        return points;
    }

    public int getValueOfExp() {
        return valueOfExp;
    }

    public int getExpToNextLevel() {
        return expToNextLevel;
    }

    public void setDefending(boolean defending) {
        this.isDefending = defending;
    }

    public boolean isDefending() {
        return isDefending;
    }

    // Добавлен геттер для photo
    public Image getPhoto() {
        return photo;
    }

    // Добавлен сеттер для photo (на случай, если нужно менять изображение)
    public void setPhoto(Image photo) {
        this.photo = photo;
    }
}