package com.ebac.modulo61;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Contexto {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("META-INF/application.xml");

        InjectionBySetter bySetter = (InjectionBySetter) context.getBean("bySetter");
        InjectionByConstructor byConstructor = (InjectionByConstructor) context.getBean("byConstructor");
        InyectionByAnnotation byAnnotation = (InyectionByAnnotation) context.getBean("byAnnotation");

        bySetter.ejecutar();
        byConstructor.ejecutar();
        byAnnotation.ejecutar();

    }
}
