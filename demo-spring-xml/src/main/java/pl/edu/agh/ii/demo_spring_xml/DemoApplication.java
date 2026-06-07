package pl.edu.agh.ii.demo_spring_xml;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import prettifier.OzdobnikGwiazdki;
import prettifier.OzdobnikInny;
import test.Test;
import writer.NiceWriter;
import writer.Writer;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext(
                "beans-constructor.xml");
        BeanFactory factory = (BeanFactory) context;
        OzdobnikGwiazdki asteriskPrettifier = (OzdobnikGwiazdki) factory.getBean("asteriskPrettifier");
        OzdobnikInny otherPrettifier = (OzdobnikInny) factory.getBean("otherPrettifier");

        NiceWriter writer = (NiceWriter) factory.getBean("niceWriter");
        writer.setPrettifier(otherPrettifier);

        Test test = (Test) factory.getBean("test");
        test.setWriter(writer);
        test.run();
	}

}
