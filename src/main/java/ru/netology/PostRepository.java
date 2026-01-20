package ru.netology;


import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class PostRepository {
    private final Map<Long, Post> posts = new ConcurrentHashMap<>();
    private final AtomicLong currentId = new AtomicLong(1);


    public List<Post> all() {
        return Collections.emptyList();
    }
    public Post getById(long id) {
        return posts.get(id);
    }


    public Post save(Post post) {
        if (post.getId() == 0) {
            // Создание нового поста
            long newId = currentId.getAndIncrement();
            post.setId(newId);
            posts.put(newId, post);
        } else {
            // Обновление существующего
            long id = post.getId();
            if (!posts.containsKey(id)) {
                throw new IllegalArgumentException("ru.netology.Post with id=" + id + " does not exist");
            }
            posts.put(id, post);
        }


        return post;
    }

    public void removeById(long id) {
        posts.remove(id);
    }
}

