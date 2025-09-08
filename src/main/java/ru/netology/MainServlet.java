package ru.netology;

import ru.netology.PostController;
import ru.netology.config.SpringConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class MainServlet extends HttpServlet {

    private static final String API_POSTS = "/api/posts";
    private static final String METHOD_GET = "GET";
    private static final String METHOD_POST = "POST";
    private static final String METHOD_DELETE = "DELETE";

    private PostController controller;

    @Override
    public void init() {
        // Spring DI через аннотационную конфигурацию
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        controller = context.getBean(PostController.class);
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) {
        try {
            final var path = req.getRequestURI();
            final var method = req.getMethod();

            if (METHOD_GET.equals(method) && API_POSTS.equals(path)) {
                controller.all(resp);
                return;
            }

            if (METHOD_GET.equals(method) && path.matches(API_POSTS + "/\\d+")) {
                final var id = extractId(path);
                controller.getById(id, resp);
                return;
            }

            if (METHOD_POST.equals(method) && API_POSTS.equals(path)) {
                controller.save(req.getReader(), resp);
                return;
            }

            if (METHOD_DELETE.equals(method) && path.matches(API_POSTS + "/\\d+")) {
                final var id = extractId(path);
                controller.removeById(id, resp);
                return;
            }

            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
        } catch (Exception e) {
            e.printStackTrace();
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }

    private long extractId(String path) {
        return Long.parseLong(path.substring(path.lastIndexOf("/") + 1));
    }
}
