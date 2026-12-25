package com.deepak.airbnb.service;

import com.deepak.airbnb.dto.ProfileUpdateRequestDto;
import com.deepak.airbnb.dto.UserDto;
import com.deepak.airbnb.entity.User;

public interface UserService {
    User getUserById(Long id);
    void updateProfile(ProfileUpdateRequestDto profileUpdateRequestDto);

    UserDto getMyProfile();
}
