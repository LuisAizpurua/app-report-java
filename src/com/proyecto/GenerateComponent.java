package com.proyecto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public record GenerateComponent(String text, int x, int y, int width, int height, JPanel panel) {

    private JComponent genPrincipal(JComponent comp, boolean hasPanel){
        comp.setName(text);
        comp.setBounds(x, y, width, height);
        if(hasPanel) panel.add(comp);
        return comp;
    }

    JMenu genMenu(){
        return (JMenu) genPrincipal(new JMenu(text), false);
    }
    JMenuItem genMenuItemWithListener(ActionListener actionListener){
        JMenuItem menuItem = (JMenuItem) genPrincipal(new JMenuItem(text),false);
        menuItem.addActionListener(actionListener);
        return menuItem;
    }

    JPanel genPanel(Color bgColor){
        JPanel panel = (JPanel) genPrincipal(new JPanel(), false);
        panel.setLayout(null);
        panel.setBackground(bgColor);
        return panel;
    }

    JRadioButton genRadioButton(){
        return (JRadioButton) genPrincipal(new JRadioButton(), true);
    }

    JTextField genTextField(){
        return (JTextField) genPrincipal(new JTextField(), true);
    }

    JButton genButton(){
        return (JButton) genPrincipal(new JButton(text),true);
    }

    AbstractButton genButtonWithActionListener(ActionListener actionListener, boolean isRadio){
        AbstractButton button = isRadio? genRadioButton() : genButton();
        button.addActionListener(actionListener);
        return button;
    }

    JLabel genLabel(){
        return (JLabel) genPrincipal(new JLabel(text),true);
    }
    JLabel genLabelWithFont(Font font){
        JLabel label = this.genLabel();
        label.setFont(font);
        return label;
    }
}