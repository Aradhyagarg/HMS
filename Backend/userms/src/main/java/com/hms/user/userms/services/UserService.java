package com.hms.user.userms.services;

import com.hms.user.userms.dto.userDTO;
import com.hms.user.userms.exception.HmsException;

public interface UserService {
    public void registerUser(userDTO userDTO) throws HmsException;
    public userDTO loginUser(userDTO userDTO) throws HmsException;
    public userDTO getUserId(Long id) throws HmsException;
    public void updateUser(userDTO userDTO);
    public userDTO getUser(String email) throws HmsException;
    public void initiatePasswordReset(String email) throws HmsException;
    public void resetPassword(String token, String newPassword) throws HmsException;
}
