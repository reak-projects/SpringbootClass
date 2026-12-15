package com.devconnect.DevConnect.dto.project;
import java.time.LocalDateTime; import java.util.List;
public class ProjectResponse {
 public Long projectId, developerId; public String projectTitle,projectDescription,gitHubUrl; public List<String> skills; public List<Long> memberIds; public LocalDateTime projectCreatedAt;
}
