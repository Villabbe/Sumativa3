package app;

import ui.MenuLlanquihueTour;

public class Main {

    public static void main(String[] args) {

        // ------------------------------------------------------------
        //CONECTAR MAIN CON EL MENU VISUAL.
        // Al ejecutar el proyecto, se abre MenuLlanquihueTour.
        // ------------------------------------------------------------
        MenuLlanquihueTour menu = new MenuLlanquihueTour();
        menu.mostrarMenu();
    }
}
