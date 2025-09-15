package gui;
import fighter.Enemy;
import fighter.Player;
import fighter.items.BagOfItems;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class BagFrame extends JFrame {
    private final JPanel p_center = new JPanel();
    private final JPanel p_buttons = new JPanel();
    private final JComboBox<String> itemsBox = new JComboBox<>();
    private final JButton b_use = new JButton("Применить");
    private final JButton b_exit = new JButton("Закрыть");
    private final JTextArea ta_info = new JTextArea("Выберите предмет");
    private final BagOfItems bagOfItems;
    private final Player player;
    private final Enemy enemy;
    private final FightPanel fightPanel;

    public BagFrame(Player player, Enemy enemy, BagOfItems bagOfItems, FightPanel fightPanel) {
        super("Мешок с предметами");
        this.bagOfItems = bagOfItems;
        this.player = player;
        this.enemy = enemy;
        this.fightPanel = fightPanel;
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        ta_info.setEditable(false);
        ta_info.setFont(Design.font);
        ta_info.setForeground(Design.purple);
        ta_info.setOpaque(false);
        itemsBox.setFont(Design.font);
        b_use.setFont(Design.font);
        b_exit.setFont(Design.font);
        b_use.setBackground(Design.green);
        b_use.setForeground(Color.WHITE);
        b_exit.setBackground(Design.red);
        b_exit.setForeground(Color.WHITE);
        itemsBox.addItem("Крест возрождения x" + bagOfItems.getCrossOfRevivalCount());
        itemsBox.addItem("Зелье здоровья x" + bagOfItems.getHealthPotionCount());
        itemsBox.addItem("Зелье урона x" + bagOfItems.getDamagePotionCount());
        itemsBox.addItem("Зелье защиты x" + bagOfItems.getDefPotionCount());
        p_center.setLayout(new BorderLayout());
        p_center.add(itemsBox, BorderLayout.NORTH);
        p_center.add(ta_info, BorderLayout.CENTER);
        p_buttons.add(b_use);
        p_buttons.add(b_exit);
        add(p_center, BorderLayout.CENTER);
        add(p_buttons, BorderLayout.SOUTH);
        itemsBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedItem = (String) itemsBox.getSelectedItem();
                assert selectedItem != null;
                ta_info.setText(getItemDescription(selectedItem));
            }
        });
        b_use.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selectedItem = (String) itemsBox.getSelectedItem();
                if (selectedItem != null) {
                    if (selectedItem.startsWith("Крест возрождения") && bagOfItems.getCrossOfRevivalCount() > 0) {
                        if (player.getCurrentHp() <= 0) { // Проверяем, что здоровье игрока 0
                            bagOfItems.useCrossOfRevival(player);
                            updateItemsBox();
                            fightPanel.changeAllLabels(player, enemy);
                            JOptionPane.showMessageDialog(BagFrame.this,
                                    "Крест возрождения применён! Здоровье восстановлено.",
                                    "Информация", JOptionPane.INFORMATION_MESSAGE);
                            dispose();
                        } else {
                            JOptionPane.showMessageDialog(BagFrame.this,
                                    "Крест возрождения можно использовать только при 0 HP!",
                                    "Ошибка", JOptionPane.WARNING_MESSAGE);
                        }
                    } else if (selectedItem.startsWith("Зелье здоровья") && bagOfItems.getHealthPotionCount() > 0) {
                        bagOfItems.useHealthPotion(player);
                        updateItemsBox();
                        fightPanel.changeAllLabels(player, enemy);
                        dispose();
                    } else if (selectedItem.startsWith("Зелье урона") && bagOfItems.getDamagePotionCount() > 0) {
                        bagOfItems.useDamagePotion(player);
                        updateItemsBox();
                        fightPanel.changeAllLabels(player, enemy);
                        dispose();
                    } else if (selectedItem.startsWith("Зелье защиты") && bagOfItems.getDefPotionCount() > 0) {
                        bagOfItems.useDefPotion(player);
                        updateItemsBox();
                        fightPanel.changeAllLabels(player, enemy);
                        dispose();
                    } else {
                        JOptionPane.showMessageDialog(BagFrame.this,
                                "Предмет отсутствует!",
                                "Ошибка", JOptionPane.WARNING_MESSAGE);
                    }
                }
            }
        });
        b_exit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        setVisible(true);
    }

    private String getItemDescription(String selectedItem) {
        if (selectedItem.startsWith("Крест возрождения")) {
            return "Крест возрождения: Восстанавливает здоровье до максимума при 0 HP.";
        } else if (selectedItem.startsWith("Зелье здоровья")) {
            return "Зелье здоровья: Восстанавливает 100 HP.";
        } else if (selectedItem.startsWith("Зелье урона")) {
            return "Зелье урона: Увеличивает урон на 20.";
        } else if (selectedItem.startsWith("Зелье защиты")) {
            return "Зелье защиты: Снижает получаемый урон на 50% на 1 ход.";
        }
        return "Выберите предмет";
    }

    private void updateItemsBox() {
        itemsBox.removeAllItems();
        itemsBox.addItem("Крест возрождения x" + bagOfItems.getCrossOfRevivalCount());
        itemsBox.addItem("Зелье здоровья x" + bagOfItems.getHealthPotionCount());
        itemsBox.addItem("Зелье урона x" + bagOfItems.getDamagePotionCount());
        itemsBox.addItem("Зелье защиты x" + bagOfItems.getDefPotionCount());
    }
}