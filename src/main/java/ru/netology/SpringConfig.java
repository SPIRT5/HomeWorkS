package ru.netology.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.netology.*;

@Configuration
public class SpringConfig {

    @Bean
    public PostRepository repository() {
        return new PostRepository();
    }

    @Bean
    public PostService service(PostRepository repository) {
        return new PostService(repository);
    }

    @Bean
    public PostController controller(PostService service) {
        return new PostController(service);
    }
}

