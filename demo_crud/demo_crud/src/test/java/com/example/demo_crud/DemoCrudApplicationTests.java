package com.example.demo_crud;

import com.example.demo_crud.entity.Profile;
import com.example.demo_crud.entity.User;
import com.example.demo_crud.repo.ProfileRepository;
import com.example.demo_crud.repo.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoCrudApplicationTests {

    @Autowired
    private ProfileRepository pRepo;

    @Autowired
    private UserRepository uRepo;

	@Test
	void addUserWithProfile() {
        Profile p =new Profile();
        p.setBio("master of python");

        User user =new User();
        user.setName("shubham");
        user.setProfile(p);
        uRepo.save(user);

	}
    @Test
    void saveUser(){
        User user =new User();
        user.setName("Ankush");
        uRepo.save(user);
    }

    @Test
    void userWithProfile() {
        Profile p = new Profile();
        p.setBio("master of Sql");


        User user = uRepo.findById(4L).get();
        user.setProfile(p);
        uRepo.save(user);

    }
    }


