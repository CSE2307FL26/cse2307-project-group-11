package main;

@FunctionalInterface
public interface MenuOptionAction {
    Menu.MenuAction execute();
}
