package com.getcat.api.service;

import com.getcat.api.dto.*;
import com.getcat.api.model.Address;
import com.getcat.api.model.User;
import com.getcat.api.repo.RoleRepo;
import com.getcat.api.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;
    private final RoleRepo roleRepo;

    // a method to transform the user object into user dto
    private UserProfileResponseDTO mapToResponseDTO(User user){
        AddressProfileResponseDTO addressProfileResponseDTO = null;
        //if the address is null we fill the address dto with null values to avoid NullPointerException
        if(user.getAddress() != null){
            addressProfileResponseDTO = AddressProfileResponseDTO.builder()
                    .buildingNum(user.getAddress().getBuildingNum())
                    .street(user.getAddress().getStreet())
                    .city(user.getAddress().getCity())
                    .postalCode(user.getAddress().getPostalCode())
                    .build();
        }
        return UserProfileResponseDTO.builder()
                .id(user.getUserId())
                .firstname(user.getFirstname())
                .lastname(user.getLastname())
                .email(user.getEmail())
                .phone(user.getPhone())
                .userPhoto(user.getUserPhoto())
                .address(addressProfileResponseDTO)
                .build();
    }

    private UserPublicProfileResponseDTO mapToPublicResponseDTO(User user){
        AddressPublicResponseDtp addressProfileResponseDTO = null;
        //if the address is null we fill the address dto with null values to avoid NullPointerException
        if(user.getAddress() != null){
            addressProfileResponseDTO = AddressPublicResponseDtp.builder()
                    .city(user.getAddress().getCity())
                    .postalCode(user.getAddress().getPostalCode())
                    .build();
        }
        return UserPublicProfileResponseDTO.builder()
                .id(user.getUserId())
                .firstname(user.getFirstname())
                .lastname(user.getLastname())
                .email(user.getEmail())
                .phone(user.getPhone())
                .userPhoto(user.getUserPhoto())
                .address(addressProfileResponseDTO)
                .build();
    }

    // we need to think og a logic to get users who are not soft deleted
    public List<UserProfileResponseDTO> getAllUsers(){
        return userRepo.findAll().stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public UserProfileResponseDTO getUserById(Integer id){
         User user = userRepo.findById(id).orElseThrow(()->new RuntimeException("user not found with id "+id));
         return mapToResponseDTO(user);
    }

    // this method is used to get user data for public usage (without the exact address)
    public UserPublicProfileResponseDTO getPublicUserById(Integer id){
        User user = userRepo.findById(id).orElseThrow(()->new RuntimeException("user not found with id "+id));
        return mapToPublicResponseDTO(user);
    }

    public UserProfileResponseDTO getUserByEmail(String email){
        User user = userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("user not found with email "+email));
        return mapToResponseDTO(user);
    }

    public UserProfileResponseDTO createUser(UserRequestDTO request){
        // password hash logic to be added here
        User user = new User();
                user.setFirstname(request.getFirstname());
                user.setLastname(request.getLastname());
                user.setEmail(request.getEmail());
                user.setPhone(request.getPhone());
                user.setUserPhoto(request.getUserPhoto());

                // we also check if address does not exist
                if(request.getAddress() != null){
                    Address address = new Address();
                    address.setBuildingNum(request.getAddress().getBuildingNum());
                    address.setStreet(request.getAddress().getStreet());
                    address.setCity(request.getAddress().getCity());
                    address.setPostalCode(request.getAddress().getPostalCode());
                    user.setAddress(address);
                }

        return mapToResponseDTO(userRepo.save(user));
    }

    public UserProfileResponseDTO updateUser(Integer id, UserRequestDTO request){
        User existingUser = userRepo.findById(id)
                .orElseThrow(()->new RuntimeException("user not found with id "+id));
        // by checking if not null we protect data from being lost
        // we can partially update (patch)
        if(request.getFirstname() != null){
            existingUser.setFirstname(request.getFirstname());
        }
        if(request.getLastname() != null){
            existingUser.setLastname(request.getLastname());
        }
        if(request.getEmail() != null){
            existingUser.setEmail(request.getEmail());
        }
        if(request.getPhone() != null){
            existingUser.setPhone(request.getPhone());
        }
        if(request.getUserPhoto() != null){
            existingUser.setUserPhoto(request.getUserPhoto());
        }

        //update address too
        if(request.getAddress() != null){
            Address address = existingUser.getAddress() !=null ? existingUser.getAddress() : new Address();
            if(request.getAddress().getBuildingNum() != null) address.setBuildingNum(request.getAddress().getBuildingNum());
            if(request.getAddress().getStreet() != null) address.setStreet(request.getAddress().getStreet());
            if(request.getAddress().getCity() != null) address.setCity(request.getAddress().getCity());
            if(request.getAddress().getPostalCode() != null) address.setPostalCode(request.getAddress().getPostalCode());

            existingUser.setAddress(address);
        }


        return mapToResponseDTO(userRepo.save(existingUser));
    }

    public UserProfileResponseDTO updateCurrentUser(String mail, UserRequestDTO request){
        User existingUser = userRepo.findByEmail(mail).orElseThrow(()->new RuntimeException("user not found with email "+mail));

        // by checking if not null we protect data from being lost
        // we can partially update (patch)
        if(request.getFirstname() != null){
            existingUser.setFirstname(request.getFirstname());
        }
        if(request.getLastname() != null){
            existingUser.setLastname(request.getLastname());
        }
        if(request.getEmail() != null){
            existingUser.setEmail(request.getEmail());
        }
        if(request.getPhone() != null){
            existingUser.setPhone(request.getPhone());
        }
        if(request.getUserPhoto() != null){
            existingUser.setUserPhoto(request.getUserPhoto());
        }

        //update address too
        if(request.getAddress() != null){
            Address address = existingUser.getAddress() !=null ? existingUser.getAddress() : new Address();
            if(request.getAddress().getBuildingNum() != null) address.setBuildingNum(request.getAddress().getBuildingNum());
            if(request.getAddress().getStreet() != null) address.setStreet(request.getAddress().getStreet());
            if(request.getAddress().getCity() != null) address.setCity(request.getAddress().getCity());
            if(request.getAddress().getPostalCode() != null) address.setPostalCode(request.getAddress().getPostalCode());

            existingUser.setAddress(address);
        }


        return mapToResponseDTO(userRepo.save(existingUser));
    }

    private User findUserById(Integer id){
        return userRepo.findById(id).orElseThrow(()->new RuntimeException("user not found with id "+id));
    }

    public void softDeleteUser(Integer id){
            // to prevent unnecessary operations
        User user = findUserById(id);
        if (Boolean.TRUE.equals(user.getIsDeleted())) {
            throw new RuntimeException("User already deleted");
        }

        if(user.getRole().getRoleLabel().equals("ADMIN")){
            throw  new RuntimeException("you cant delete admins");
        }

        System.out.println(user.getIsDeleted());
        user.setIsDeleted(true);
        userRepo.save(user);
        System.out.println(user.getIsDeleted());
    }

    public void hardDeleteUser(Integer id){
        User User = findUserById(id);
        userRepo.delete(User);
    }
}
