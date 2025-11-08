package sesame.project.Test_Backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sesame.project.Test_Backend.entity.PostEntity;
import sesame.project.Test_Backend.service.PostServiceInter;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("post")
public class PostController {
    @Autowired
    PostServiceInter postServiceInter;



    @PostMapping("/add")
    public PostEntity addPost(@RequestBody PostEntity post) {
        return postServiceInter.addPost(post);
    }


    @GetMapping("getAll")
    public List<PostEntity> getAllPosts() {
        return postServiceInter.getAllPosts();
    }

    @GetMapping("get/{id}")
    public PostEntity getPostById(@PathVariable Long id) {
        return postServiceInter.getPostById(id);
    }

    @PutMapping("update/{id}")
    public PostEntity updatePost(@PathVariable Long id, @RequestBody PostEntity post) {
        return postServiceInter.updatePost(id, post);
    }

    @DeleteMapping("delete/{id}")
    public void deletePost(@PathVariable Long id) {
        postServiceInter.deletePost(id);
    }

}
