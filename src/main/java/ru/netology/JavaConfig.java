package ru.netology.config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.netology.*;

public class JavaConfig {

    public static PostController createController() {
        PostRepository repository = new PostRepository();
        PostService service = new PostService(repository);
        return new PostController(service);
    }
}

