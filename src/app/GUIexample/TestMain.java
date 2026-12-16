package app.GUIexample;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JPanel;
import javax.swing.JFrame;

/**
 * TestMain
 */
public class TestMain {

    /**
     * A test Main
     * 
     * @param args args
     */
    public static void main(String[] args) {

        // Layout Manager = Defines the natural layout for components within a container

        // 3 common managers

        // BorderLayout = 	A BorderLayout places components in five areas: NORTH,SOUTH,WEST,EAST,CENTER.
        //					All extra space is placed in the center area.

        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setLayout(new BorderLayout());
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);

        JPanel panel1 = new JPanel();
        JPanel panel2 = new JPanel();
        JPanel panel3 = new JPanel();
        JPanel panel4 = new JPanel();
        JPanel panel5 = new JPanel();

        // NORTH
        panel1.setBackground(Color.red);
        // WEST
        panel2.setBackground(Color.green);
        // EAST
        panel3.setBackground(Color.yellow);
        // SOUTH
        panel4.setBackground(Color.magenta);
        // CENTER
        panel5.setBackground(Color.blue);

        // set layout inside center panel of frame
        panel5.setLayout(new BorderLayout());

        panel1.setPreferredSize(new Dimension(100,100));
        panel2.setPreferredSize(new Dimension(150,100));
        panel3.setPreferredSize(new Dimension(150,100));
        panel4.setPreferredSize(new Dimension(100,100));
        panel5.setPreferredSize(new Dimension(100,100));

        //------------- sub panels --------------------

        JPanel panel6 = new JPanel();
        JPanel panel7 = new JPanel();
        JPanel panel8 = new JPanel();
        JPanel panel9 = new JPanel();
        JPanel panel10 = new JPanel();

        // NORTH
        panel6.setBackground(Color.black);
        // WEST
        panel7.setBackground(Color.darkGray);
        // EAST
        panel8.setBackground(Color.gray);
        // SOUTH
        panel9.setBackground(Color.lightGray);
        // CENTER
        panel10.setBackground(Color.white);

        panel6.setPreferredSize(new Dimension(50,50));
        panel7.setPreferredSize(new Dimension(50,50));
        panel8.setPreferredSize(new Dimension(50,50));
        panel9.setPreferredSize(new Dimension(50,50));
        panel10.setPreferredSize(new Dimension(50,50));

        // TODO: add optionMenu title here
        //          -> panel6 has flow layout
        panel5.add(panel6,BorderLayout.NORTH);

        panel5.add(panel7,BorderLayout.SOUTH);
        panel5.add(panel8,BorderLayout.WEST);
        panel5.add(panel9,BorderLayout.EAST);

        // TODO: add optionMenu buttons
        //          -> panel10 has grid layout
        panel5.add(panel10,BorderLayout.CENTER);

        //------------- sub panels --------------------

        frame.add(panel1,BorderLayout.NORTH);
        frame.add(panel2,BorderLayout.WEST);
        frame.add(panel3,BorderLayout.EAST);

        // TODO: add navigation menu here (back/to main menu)
        //          -> panel4 has flow layout
        frame.add(panel4,BorderLayout.SOUTH);

        // TODO: add currentPage panel here
        //          -> panel5 has border layout
        frame.add(panel5,BorderLayout.CENTER);
    }
}

//package test;
//
//import java.awt.*;
//        import javax.swing.*;
//
//public class TestMain {
//
//    public static void main(String[] args) {
//
//        // Layout Manager = Defines the natural layout for components within a container
//
//        // 3 common managers
//
//        // BorderLayout = 	A BorderLayout places components in five areas: NORTH,SOUTH,WEST,EAST,CENTER.
//        //					All extra space is placed in the center area.
//
//        JFrame frame = new JFrame();
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setSize(500, 500);
//        frame.setLayout(new BorderLayout());
//        frame.setVisible(true);
//        frame.setLocationRelativeTo(null);
//
//        JPanel panel1 = new JPanel();
//        JPanel panel2 = new JPanel();
//        JPanel panel3 = new JPanel();
//
//        JPanel navMenu = new JPanel();
//
//        JPanel currentPage = new JPanel(); // border layout
//
//        // NORTH
//        panel1.setBackground(Color.red);
//        // WEST
//        panel2.setBackground(Color.green);
//        // EAST
//        panel3.setBackground(Color.yellow);
//        // SOUTH
//        navMenu.setBackground(Color.magenta);
//
//        // CENTER
//        currentPage.setBackground(Color.blue);
//
//
//        panel1.setPreferredSize(new Dimension(100,100));
//        panel2.setPreferredSize(new Dimension(150,100));
//        panel3.setPreferredSize(new Dimension(150,100));
//
//        navMenu.setPreferredSize(new Dimension(100,100));
//
//        currentPage.setPreferredSize(new Dimension(100,100));
//
//        //------------- sub panels --------------------
//
//        JPanel menuTitle = new JPanel(); // flow layout
//        JLabel titleLabel = new JLabel("Menu Title", JLabel.CENTER);
//        titleLabel.setFont(new Font("Arial", Font.BOLD, 30));
//        menuTitle.add(titleLabel);
//
//        JPanel panel7 = new JPanel();
//        JPanel panel8 = new JPanel();
//        JPanel panel9 = new JPanel();
//
//        JPanel menuOptions = new JPanel(); // grid layout 3,1
//
//        // NORTH
////        menuTitle.setBackground(Color.black);
//
//        // WEST
//        panel7.setBackground(Color.darkGray);
//        // EAST
//        panel8.setBackground(Color.gray);
//        // SOUTH
//        panel9.setBackground(Color.lightGray);
//
//        // CENTER
//        menuOptions.setBackground(Color.white);
//
//        menuTitle.setPreferredSize(new Dimension(50,50));
//
//        panel7.setPreferredSize(new Dimension(50,50));
//        panel8.setPreferredSize(new Dimension(50,50));
//        panel9.setPreferredSize(new Dimension(50,50));
//
//        menuOptions.setPreferredSize(new Dimension(50,50));
//
//        // TODO: add optionMenu title here
//        //          -> menuTitle has flow layout
//        currentPage.add(menuTitle,BorderLayout.NORTH);
//
//        currentPage.add(panel7,BorderLayout.SOUTH);
//        currentPage.add(panel8,BorderLayout.WEST);
//        currentPage.add(panel9,BorderLayout.EAST);
//
//        // TODO: add optionMenu buttons
//        //          -> menuOptions has grid layout
//        currentPage.add(menuOptions,BorderLayout.CENTER);
//
//        //------------- sub panels --------------------
//
//        frame.add(panel1,BorderLayout.NORTH);
//        frame.add(panel2,BorderLayout.WEST);
//        frame.add(panel3,BorderLayout.EAST);
//
//        // TODO: add navigation menu here (back/to main menu)
//        //          -> navMenu has flow layout
//        frame.add(navMenu,BorderLayout.SOUTH);
//
//        // TODO: add currentPage panel here
//        //          -> currentPage has border layout
//        frame.add(currentPage,BorderLayout.CENTER);
//    }
//}