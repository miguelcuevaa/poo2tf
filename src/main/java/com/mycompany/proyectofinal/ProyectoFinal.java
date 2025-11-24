package com.mycompany.proyectofinal;

import com.mycompany.proyectofinal.Vista.FrmMenuPrincipal;


//Clase Principal desde donde se ejecutara todo el código
//Por buenas Practicas la clase Main debe ser lo más corto posible

public class ProyectoFinal {
    public static void main(String[] args) {
        new FrmMenuPrincipal().setVisible(true);  //Creamos la ventana MenuPrincipal y la hacemos visible al usuario
    }
}