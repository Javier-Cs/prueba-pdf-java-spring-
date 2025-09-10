package com.proyectPr.generadorFactura.controller.tools;

public final class Tools {

    public static String replaceSpace(String str) {
        return str.replaceAll(" ", "_");
    }

    public static String removeHyphens(String str) {
        return str.replaceAll("-", "");
    }

}
