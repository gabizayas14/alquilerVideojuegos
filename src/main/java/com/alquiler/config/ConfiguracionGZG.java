package com.alquiler.config;

import java.io.*;
import java.util.Properties;

public class ConfiguracionGZG {
    //Añadimos un atributo privado estático de tipo ConfiguracionGZG llamado instancia,
    // que se utilizará para almacenar la instancia única de la clase.
    private static ConfiguracionGZG instancia;

    //Añadimos los atributos privados para almacenar la configuración de la base de datos.
    private String driverGZG;
    private String urlGZG;
    private String userGZG;
    private String passwordGZG;


    private ConfiguracionGZG() {

    }

    //Creamos el método getInstaciaGZG() que devuelve la instancia de ConfiguracionGZG. Si la instancia es nula,
    // se crea una nueva instancia y se carga la configuración desde el archivo de propiedades.
    public static ConfiguracionGZG getInstanciaGZG() {
        if (instancia == null) {
            instancia = new ConfiguracionGZG();
            instancia.cargarConfiguracionGZG();
        }
        return instancia;
    }

    //Creamos los métodos privados para cargar la configuración de la base de datos.
    private void cargarConfiguracionGZG() {

        Properties propiedadesGZG = new Properties();
        try (FileInputStream fisGZG =
                     new FileInputStream("config/alquilervideojuegosGZG.config")) {

            propiedadesGZG.load(fisGZG);

            driverGZG = propiedadesGZG.getProperty("driver");
            urlGZG = propiedadesGZG.getProperty("url");
            userGZG = propiedadesGZG.getProperty("user");
            passwordGZG = propiedadesGZG.getProperty("password");

        } catch (IOException e) {
            System.out.println("Error al cargar la configuración: " + e.getMessage());
        }
    }

    public String getDriverGZG() {
        return driverGZG;
    }
    public String getUrlGZG() {
        return urlGZG;
    }
    public String getUserGZG() {
        return userGZG;
    }
    public String getPasswordGZG() {
        return passwordGZG;
    }

}
