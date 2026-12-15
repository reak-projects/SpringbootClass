package com.devconnect.DevConnect.controller;
import com.devconnect.DevConnect.dto.developer.*;import com.devconnect.DevConnect.service.DeveloperService;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/v1/developers") public class DeveloperController {
 private final DeveloperService service;public DeveloperController(DeveloperService s){service=s;}
 @GetMapping public ResponseEntity<List<DeveloperResponse>> all(){return ResponseEntity.ok(service.getAllDevelopers());}
 @GetMapping("/{id}") public ResponseEntity<DeveloperResponse> one(@PathVariable Long id){return service.getDeveloperById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
 @GetMapping("/search") public ResponseEntity<List<DeveloperResponse>> search(@RequestParam String skill){return ResponseEntity.ok(service.getDeveloperBySkill(skill));}
 @PostMapping public ResponseEntity<DeveloperResponse> create(@RequestBody CreateDeveloperRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.createDeveloper(r));}
 @PutMapping("/{id}") public ResponseEntity<DeveloperResponse> put(@PathVariable Long id,@RequestBody UpdateDeveloperRequest r){return ResponseEntity.ok(service.replaceDeveloper(id,r));}
 @PatchMapping("/{id}") public ResponseEntity<DeveloperResponse> patch(@PathVariable Long id,@RequestBody UpdateDeveloperRequest r){return service.updateDeveloper(id,r).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
}
