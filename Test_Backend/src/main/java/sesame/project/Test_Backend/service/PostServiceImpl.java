package sesame.project.Test_Backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sesame.project.Test_Backend.entity.PostEntity;
import sesame.project.Test_Backend.repository.PostRepository;

import java.util.Date;
import java.util.List;

@Service
public class PostServiceImpl implements PostServiceInter{


    @Autowired
    PostRepository postRepository;

    @Override
    public PostEntity addPost(PostEntity post) {
        post.setCreated(new Date());
        return postRepository.save(post);
    }

    @Override
    public List<PostEntity> getAllPosts() {
        return postRepository.findAll();
    }

    @Override
    public PostEntity getPostById(Long id) {
        return postRepository.findById(id).orElse(null);
    }

    @Override
    public PostEntity updatePost(Long id, PostEntity post) {
        PostEntity existing = postRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setTitle(post.getTitle());
            existing.setBody(post.getBody());
            return postRepository.save(existing);
        }
        return null;
    }

    @Override
    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }

}
