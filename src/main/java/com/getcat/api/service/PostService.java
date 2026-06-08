package com.getcat.api.service;

import com.getcat.api.dto.*;
import com.getcat.api.enums.ServiceType;
import com.getcat.api.model.Animal;
import com.getcat.api.model.PetService;
import com.getcat.api.model.Post;
import com.getcat.api.model.User;
import com.getcat.api.repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepo postRepo;
    private final UserRepo userRepo;
    private final PetServiceRepo petServiceRepo;
    private final AnimalRepo animalRepo;

    public List<PostResponseDTO> getAllPosts(ServiceType serviceType){
        List<Post> posts;
        if (serviceType != null) {
            posts = postRepo.findAllByPetService_ServiceType(serviceType);
        }else {
            posts = postRepo.findAll();
        }
        return posts.stream()
                .map(this::mapToPostResponse)
                .toList();
    }

    public Post getPostById(Integer id){
        return postRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found with id: " + id));
    }

    public PostResponseDTO getPostResponseById(Integer id){
        return mapToPostResponse(getPostById(id));
    }

    public PostResponseDTO createPost(PostRequestDTO postRequestDTO, String email){
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));

        Animal animal = animalRepo.findBySpecies(postRequestDTO.getAnimalSpecies())
                .orElseThrow(() -> new RuntimeException("Animal not found"));

        PetService petService = petServiceRepo.findPetServiceByServiceType(postRequestDTO.getServiceType())
                .orElseThrow(() -> new RuntimeException("service not found"));

        Post post = new Post();
        post.setDescription(postRequestDTO.getDescription());
        post.setAnimalPhoto(postRequestDTO.getAnimalPhoto());

        post.setStartDate(postRequestDTO.getStartDate());
        post.setEndDate(postRequestDTO.getEndDate());

        post.setUser(user);
        post.setPetService(petService);
        post.setAnimal(animal);
        
        Post savedPost = postRepo.save(post);
        return mapToPostResponse(savedPost);
    }

    private PostResponseDTO mapToPostResponse(Post post){
        return PostResponseDTO.builder()
                .postId(post.getPostId())
                .description(post.getDescription())
                .animalPhoto(post.getAnimalPhoto())
                .startDate(post.getStartDate())
                .endDate(post.getEndDate())
                .createdAt(post.getCreatedAt())
                .user(
                        UserBasicDTO.builder()
                                .id(post.getUser().getUserId())
                                .firstname(post.getUser().getFirstname())
                                .lastname(post.getUser().getLastname())
                                .email(post.getUser().getEmail())
                                .userPhoto(post.getUser().getUserPhoto())
                                .build()
                )

                .animal(
                        AnimalBasicDTO.builder()
                                .animalId(post.getAnimal().getAnimalId())
                                .species(post.getAnimal().getSpecies())
                                .build()
                )

                .petService(
                        PetServiceBasicDTO.builder()
                                .serviceId(post.getPetService().getServiceId())
                                .serviceType(post.getPetService().getServiceType())
                                .build()
                )

                .build();
    }

    public PostResponseDTO updatePost(Integer id, Post post){
        Post existing = getPostById(id);

        if (post.getDescription() != null)
            existing.setDescription(post.getDescription());

        if (post.getAnimalPhoto() != null)
            existing.setAnimalPhoto(post.getAnimalPhoto());

        if (post.getStartDate() != null)
            existing.setStartDate(post.getStartDate());

        if (post.getEndDate() != null)
            existing.setEndDate(post.getEndDate());

        postRepo.save(existing);
        return mapToPostResponse(existing);
    }

    public void softDeletePost(Integer id){
        Post post = getPostById(id);
        post.setIsDeleted(true);
        postRepo.save(post);
    }

    public void hardDeletePost(Integer id){
        Post post = getPostById(id);
        postRepo.delete(post);
    }
}
