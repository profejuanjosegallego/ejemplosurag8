package org.example;

import java.util.ArrayList;
import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ArrayList<HashMap<String,Object>> empleados= new ArrayList<>();
        ArrayList<HashMap<String,Object>> productos= new ArrayList<>();

        HashMap<String,Object> empleado1 = new HashMap<>();
        HashMap<String,Object> empleado2 = new HashMap<>();
        HashMap<String,Object> empleado3 = new HashMap<>();
        HashMap<String,Object> empleado4 = new HashMap<>();
        HashMap<String,Object> empleado5 = new HashMap<>();

        HashMap<String,Object> producto1 = new HashMap<>();
        HashMap<String,Object> producto2 = new HashMap<>();
        HashMap<String,Object> producto3 = new HashMap<>();
        HashMap<String,Object> producto4 = new HashMap<>();
        HashMap<String,Object> producto5 = new HashMap<>();

        empleado1.put("id",5);
        empleado1.put("nombre","pacho");
        empleado1.put("cargo","empacador");
        empleado1.put("salario",2000000);



    }
}