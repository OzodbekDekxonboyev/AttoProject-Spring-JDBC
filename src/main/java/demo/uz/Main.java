package demo.uz;

import demo.uz.config.ApplicationConfig;
import demo.uz.controller.MainController;
import demo.uz.repository.TableRepository;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        TableRepository tableRepository = context.getBean(TableRepository.class);
        tableRepository.createTable();
        MainController mainController = context.getBean(MainController.class);
        mainController.start();

    }
}
