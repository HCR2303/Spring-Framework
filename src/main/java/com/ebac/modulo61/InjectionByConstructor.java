package com.ebac.modulo61;

public class InjectionByConstructor {
    private final Model model;
    public InjectionByConstructor(Model model) {
        this.model = model;
    }
    public void ejecutar() {
        System.out.println(model.ejecutar()+"por Constructor");
    }
}
