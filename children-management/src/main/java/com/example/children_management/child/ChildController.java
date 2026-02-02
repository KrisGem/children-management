package com.example.children_management.child;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/children")  // all endpoints start with /children
public class ChildController {

    private final ChildRepository childRepository;

    public ChildController(ChildRepository childRepository) {
        this.childRepository = childRepository;
    }

    // GET /children  -> list all children
    @GetMapping
    public List<Child> getAllChildren() {
        return childRepository.findAll();
    }

    // GET /children/{id}  -> get one child by id
    @GetMapping("/{id}")
    public Child getChildById(@PathVariable Long id) {
        return childRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Child not found with id " + id)
                );
    }

    // POST /children  -> create a new child
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Child createChild(@RequestBody Child child) {
        // you can add small defaults here if needed
        return childRepository.save(child);
    }

    // PUT /children/{id}  -> update an existing child
    @PutMapping("/{id}")
    public Child updateChild(@PathVariable Long id, @RequestBody Child update) {
        return childRepository.findById(id)
                .map(child -> {
                    if (update.getName() != null) child.setName(update.getName());
                    if (update.getDateOfBirth() != null) child.setDateOfBirth(update.getDateOfBirth());
                    if (update.getInfo() != null) child.setInfo(update.getInfo());
                    if (update.getNeedToLearn() != null) child.setNeedToLearn(update.getNeedToLearn());
                    if (update.getGoal() != null) child.setGoal(update.getGoal());
                    if (update.getTargetDate() != null) child.setTargetDate(update.getTargetDate());
                    return childRepository.save(child);
                })
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Child not found with id " + id)
                );
    }

    // DELETE /children/{id}  -> delete a child
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteChild(@PathVariable Long id) {
        if (!childRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Child not found with id " + id);
        }
        childRepository.deleteById(id);
    }
}
