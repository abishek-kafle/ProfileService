package com.abi.ProfileService.service;

import com.abi.ProfileService.dto.ProfileRequest;
import com.abi.ProfileService.dto.ProfileResponse;
import com.abi.ProfileService.entity.UserProfile;
import com.abi.ProfileService.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserProfileService {

    private final UserProfileRepository profileRepository;

    // Called internally (from Auth Service via REST)
    public ProfileResponse createProfile(ProfileRequest request){
        if (profileRepository.findByUserId(request.getUserId()).isPresent()){

        }
        UserProfile profile = UserProfile.builder()
                .userId(request.getUserId())
                .name(request.getName())
                .address(request.getAddress())
                .build();

        UserProfile saved = profileRepository.save(profile);
        return toResponse(saved);
    }

    // GET by userId
    public ProfileResponse getProfile(String userId){
        UserProfile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Profile not found for userId: " + userId
                ));
        return toResponse(profile);
    }

    // PUT - update name and/or address
    public ProfileResponse updateProfile(String userId, ProfileRequest request){
        UserProfile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Profile not found for userId: " + userId
                ));
        profile.setName(request.getName());
        profile.setAddress(request.getAddress());
        return toResponse(profileRepository.save(profile));
    }

    // DELETE
    public void deleteProfile(String userId){
        UserProfile profile = profileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Profile not found for userId: " + userId
                ));
        profileRepository.delete(profile);
    }

    private ProfileResponse toResponse(UserProfile profile){
        return ProfileResponse.builder()
                .userId(profile.getUserId())
                .name(profile.getName())
                .address(profile.getAddress())
                .build();
    }
}
