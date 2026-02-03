package com.ebac.modulo61;

public class InjectionBySetter {
    Model model;

    public void ejecutar() {
        System.out.println(model.ejecutar()+"por Setter");

    }

    public void setModel(Model model) {
        this.model = model;
    }
}
