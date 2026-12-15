package com.devconnect.DevConnect.service;
import com.devconnect.DevConnect.dto.developer.*; import java.util.*;
public interface DeveloperService { List<DeveloperResponse> getAllDevelopers(); Optional<DeveloperResponse> getDeveloperById(Long id); List<DeveloperResponse> getDeveloperBySkill(String skill); DeveloperResponse createDeveloper(CreateDeveloperRequest request); DeveloperResponse replaceDeveloper(Long id,UpdateDeveloperRequest request); Optional<DeveloperResponse> updateDeveloper(Long id,UpdateDeveloperRequest request); }
