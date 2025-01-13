package org.example.coursesservice.controller;

import lombok.RequiredArgsConstructor;
import org.example.coursesservice.DTO.CreateGroupDTO;
import org.example.coursesservice.DTO.GroupDTO;
import org.example.coursesservice.entity.Group;
import org.example.coursesservice.service.GroupService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("restapi/groups")
public class GroupsRestController {

    private final GroupService groupService;

    @PostMapping
    public ResponseEntity<Group> createGroup(@RequestBody CreateGroupDTO dto){
        Group group = this.groupService.createGroup(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(group);
    }
}
