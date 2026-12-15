package com.devconnect.DevConnect.controller;
import com.devconnect.DevConnect.dto.project.*;import com.devconnect.DevConnect.service.ProjectService;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/v1/projects") public class ProjectController {
 private final ProjectService service;public ProjectController(ProjectService s){service=s;}
 @GetMapping public ResponseEntity<List<ProjectResponse>> all(){return ResponseEntity.ok(service.getAllProjects());}
 @GetMapping("/{id}") public ResponseEntity<ProjectResponse> one(@PathVariable Long id){return service.getProjectById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
 @GetMapping("/search") public ResponseEntity<List<ProjectResponse>> search(@RequestParam String skill){return ResponseEntity.ok(service.getProjectBySkill(skill));}
 @GetMapping("/developer/{developerId}") public ResponseEntity<List<ProjectResponse>> byDeveloper(@PathVariable Long developerId){return ResponseEntity.ok(service.getProjectByDeveloperId(developerId));}
 @PostMapping public ResponseEntity<ProjectResponse> create(@RequestBody ProjectRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.createProject(r));}
 @PutMapping("/{id}") public ResponseEntity<ProjectResponse> put(@PathVariable Long id,@RequestBody ProjectRequest r){return service.replaceProject(id,r).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
 @PatchMapping("/{id}") public ResponseEntity<ProjectResponse> patch(@PathVariable Long id,@RequestBody ProjectRequest r){return service.updateProject(id,r).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
}
