package com.sadevio.patterns.test.factory;

import com.sadevio.pattern.factory.Shape;
import com.sadevio.pattern.factory.ShapeFactory;
import com.sadevio.patterns.facade.BankAccountFacade;
import org.junit.jupiter.api.Test;

public class FactoryPatternTest {

    @Test
    void executeMyTest() {

        ShapeFactory shapeFactory = new ShapeFactory();

        //get an object of Circle and call its draw method.
        Shape shape1 = shapeFactory.getShape("CIRCLE");

        //call draw method of Circle
        shape1.draw();

        //get an object of Rectangle and call its draw method.
        Shape shape2 = shapeFactory.getShape("RECTANGLE");

        //call draw method of Rectangle
        shape2.draw();

        //get an object of Square and call its draw method.
        Shape shape3 = shapeFactory.getShape("SQUARE");

        //call draw method of square
        shape3.draw();

    }

}
