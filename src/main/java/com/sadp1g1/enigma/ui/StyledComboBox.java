package com.sadp1g1.enigma.ui;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicComboPopup;
import javax.swing.plaf.basic.ComboPopup;
import java.awt.*;

// Combo box in the same style as the cards
public class StyledComboBox<T> extends JComboBox<T> {

    public StyledComboBox() {
        setUI(new StyledComboUI());
        setRenderer(new StyledCell());
        setOpaque(false);
        setForeground(Theme.INK);
        setBackground(Theme.CARD);
        setFont(new Font(Theme.FONT, Font.PLAIN, 15));
        setBorder(BorderFactory.createEmptyBorder(0, 4, 0, 4));
        setMaximumRowCount(9);
        setPreferredSize(new Dimension(82, 34));
    }

    public StyledComboBox(T[] items) {
        this();
        for (T item : items) {
            addItem(item);
        }
    }

    // Look of the box: rounded card background, brass chevron, clean popup
    private static class StyledComboUI extends BasicComboBoxUI {
        @Override
        public void paint(Graphics g, JComponent c) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Theme.CARD);
            g2.fillRoundRect(0, 0, c.getWidth() - 1, c.getHeight() - 1, 14, 14);
            g2.setColor(comboBox.isPopupVisible() ? Theme.BRASS : Theme.LINE);
            g2.drawRoundRect(0, 0, c.getWidth() - 1, c.getHeight() - 1, 14, 14);
            g2.dispose();
            super.paint(g, c);
        }

        // The background is already painted above
        @Override
        public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
        }

        // Never paint the chosen value as "selected"
        @Override
        public void paintCurrentValue(Graphics g, Rectangle bounds, boolean hasFocus) {
            super.paintCurrentValue(g, bounds, false);
        }

        // A small brass chevron instead of the system arrow
        @Override
        protected JButton createArrowButton() {
            JButton arrow = new JButton() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(Theme.BRASS);
                    g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    int x = getWidth() / 2 - 2;
                    int y = getHeight() / 2;
                    g2.drawLine(x - 4, y - 2, x, y + 2);
                    g2.drawLine(x, y + 2, x + 4, y - 2);
                    g2.dispose();
                }
            };
            arrow.setContentAreaFilled(false);
            arrow.setBorderPainted(false);
            arrow.setFocusPainted(false);
            return arrow;
        }

        // Drop-down list with a thin border and no grey scroll bar
        @Override
        protected ComboPopup createPopup() {
            BasicComboPopup popup = new BasicComboPopup(comboBox) {
                @Override
                protected JScrollPane createScroller() {
                    JScrollPane scroll = super.createScroller();
                    scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
                    scroll.setBorder(null);
                    return scroll;
                }
            };
            popup.setBorder(new LineBorder(Theme.LINE, 1));
            return popup;
        }
    }

    // One row of the list: padding, card background, brass when selected
    private static class StyledCell extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                      boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, false);
            setFont(new Font(Theme.FONT, Font.PLAIN, 15));
            if (index >= 0) {
                setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));
            } else {
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 0));
            }
            setOpaque(index >= 0);   // the value inside the closed box has no background
            setBackground(isSelected ? Theme.BRASS : Theme.CARD);
            setForeground(isSelected && index >= 0 ? Color.WHITE : Theme.INK);
            return this;
        }
    }
}