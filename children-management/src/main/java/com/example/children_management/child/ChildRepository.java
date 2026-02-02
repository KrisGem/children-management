package com.example.children_management.child;

import org.springframework.data.jpa.repository.JpaRepository;

// <Child, Long> = entity type and type of its ID
public interface ChildRepository extends JpaRepository<Child, Long> {
}