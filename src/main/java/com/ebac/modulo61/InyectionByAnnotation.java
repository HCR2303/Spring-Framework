package com.ebac.modulo61;

import org.springframework.beans.factory.annotation.Autowired;

public class InyectionByAnnotation {
    @Autowired
    Model model;

    public void ejecutar(){
        System.out.println(model.ejecutar()+"por Anotación");
    }
}
