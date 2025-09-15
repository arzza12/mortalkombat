package fighter.items;
import fighter.Player;
import java.util.Random;

public class BagOfItems {
    private int healthPotionCount;
    private int damagePotionCount;
    private int defPotionCount;
    private int crossOfRevivalCount;

    public BagOfItems() {
        this.healthPotionCount = 1;
        this.damagePotionCount = 1;
        this.defPotionCount = 1;
        this.crossOfRevivalCount = 1;
    }

    public void dropItem() {
        Random random = new Random();
        int chance = random.nextInt(100);
        if (chance < 20) {
            healthPotionCount++;
        } else if (chance < 40) {
            damagePotionCount++;
        } else if (chance < 60) {
            defPotionCount++;
        } else if (chance < 80) {
            crossOfRevivalCount++;
        }
    }

    public void useHealthPotion(Player player) {
        if (healthPotionCount > 0) {
            player.setCurrentHp(player.getCurrentHp() + 100);
            if (player.getCurrentHp() > player.getMaxHp()) {
                player.setCurrentHp(player.getMaxHp());
            }
            healthPotionCount--;
        }
    }

    public void useDamagePotion(Player player) {
        if (damagePotionCount > 0) {
            player.setDamage(player.getDamage() + 20);
            damagePotionCount--;
        }
    }

    public void useDefPotion(Player player) {
        if (defPotionCount > 0) {
            player.setDefending(true); // Используется новый метод
            defPotionCount--;
        }
    }

    public void useCrossOfRevival(Player player) {
        if (crossOfRevivalCount > 0 && player.getCurrentHp() <= 0) {
            player.setCurrentHp(player.getMaxHp());
            crossOfRevivalCount--;
        }
    }

    public void autoUsingCross(Player player) {
        if (crossOfRevivalCount > 0 && player.getCurrentHp() <= 0) {
            player.setCurrentHp(player.getMaxHp());
            crossOfRevivalCount--;
        }
    }

    public int getHealthPotionCount() {
        return healthPotionCount;
    }

    public int getDamagePotionCount() {
        return damagePotionCount;
    }

    public int getDefPotionCount() {
        return defPotionCount;
    }

    public int getCrossOfRevivalCount() {
        return crossOfRevivalCount;
    }
}