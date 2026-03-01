package com.flipkart.profile.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flipkart.profile.entity.ProfileEntity;
import com.flipkart.profile.repository.ProfileRepository;
import com.flipkart.profile.request.ProfileRequest;

@Service
public class ProfileService {

    @Autowired
    ProfileRepository profileRepository;

    // CREATE
    public int createProfile(ProfileRequest profileRequest) {

        ProfileEntity profileEntity = new ProfileEntity();
        profileEntity.setName(profileRequest.getName());
        profileEntity.setEmail(profileRequest.getEmail());
        profileEntity.setPhone(profileRequest.getPhone());

        return profileRepository.saveProfile(profileEntity);
    }

    // READ ALL
    public List<ProfileEntity> fetchAllProfiles() {
        return profileRepository.getAllProfiles();
    }

    // READ BY ID
    public ProfileEntity fetchProfileById(int id) {
        return profileRepository.getProfileById(id);
    }

    // UPDATE
    public void updateProfile(ProfileRequest profileRequest) {

        ProfileEntity entity = new ProfileEntity();
        entity.setId(profileRequest.getId());   // IMPORTANT
        entity.setName(profileRequest.getName());
        entity.setEmail(profileRequest.getEmail());
        entity.setPhone(profileRequest.getPhone());

        profileRepository.updateProfile(entity);
    }

    // DELETE
    public void deleteProfile(int id) {
        profileRepository.deleteProfile(id);
    }
}
