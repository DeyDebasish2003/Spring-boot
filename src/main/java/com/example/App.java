package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationBeanContext.xml");

 Car x = (Car) context.getBean("test");



 // Car is the class x is the name of the object "test " is the name of the bean which was defined in the applicationBeanContext file

        /*
        the above syntax will print the property method which will be used to print the porperties of the bean
        * */
        System.out.println(x);

    }
}
