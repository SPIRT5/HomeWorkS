package ru.netology;

import com.google.gson.Gson;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.Reader;

public class PostController {
    private final PostService service;
    private final Gson gson = new Gson();

    public PostController(PostService service) {
        this.service = service;
    }

    public void all(HttpServletResponse resp) throws IOException {
        writeResponse(resp, service.all());
    }

    public void getById(long id, HttpServletResponse resp) throws IOException {
        final var post = service.getById(id);
        if (post == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            return;
        }
        writeResponse(resp, post);
    }

    public void save(Reader body, HttpServletResponse resp) throws IOException {
        final var post = gson.fromJson(body, Post.class);
        final var saved = service.save(post);
        writeResponse(resp, saved);
    }

    public void removeById(long id, HttpServletResponse resp) {
        service.removeById(id);
        resp.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }

    private void writeResponse(HttpServletResponse resp, Object data) throws IOException {
        resp.setContentType("application/json");
        resp.getWriter().print(gson.toJson(data));
    }
}

