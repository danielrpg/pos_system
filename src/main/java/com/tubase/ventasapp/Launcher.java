package com.tubase.ventasapp;

/**
 * Clase Launcher necesaria para arrancar JavaFX desde un fat JAR.
 * <p>
 * Cuando la aplicación se empaqueta con maven-shade-plugin, la clase principal
 * no debe extender {@link javafx.application.Application} directamente, ya que
 * el ClassLoader del JAR no puede inicializar el toolkit de JavaFX en ese
 * contexto. Esta clase actúa como punto de entrada "puro" que delega a
 * {@link VentasApp}.
 * </p>
 */
public class Launcher {

    public static void main(String[] args) {
        VentasApp.main(args);
    }
}
