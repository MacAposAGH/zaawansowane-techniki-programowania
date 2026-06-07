package com;

import com.prettifier.OzdobnikGwiazdki;
import com.prettifier.OzdobnikInny;
import com.test.Test;
import com.writer.NiceWriter;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class Writer0Application {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans-constructor.xml");
        BeanFactory factory = (BeanFactory) context;

        NiceWriter writer = (NiceWriter) factory.getBean("niceWriter");

        Test test = (Test) factory.getBean("test");
        test.setWriter(writer);
        test.run();
    }

}
