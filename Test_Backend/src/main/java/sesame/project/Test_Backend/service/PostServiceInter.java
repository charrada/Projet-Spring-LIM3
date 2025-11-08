package sesame.project.Test_Backend.service;

import sesame.project.Test_Backend.entity.PostEntity;

import java.util.List;

public interface PostServiceInter {
    PostEntity addPost(PostEntity post);

    List<PostEntity> getAllPosts();

    PostEntity getPostById(Long id);

    PostEntity updatePost(Long id, PostEntity post);

    void deletePost(Long id);
}
