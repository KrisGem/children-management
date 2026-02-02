package com.example.children_management.child;

import jakarta.persistence.*;
import java.time.LocalDate;


    @Entity                    // This class is mapped to a database table
    @Table(name = "children")  // Table name in MySQL
    public class Child {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;  // Primary key, auto-increment

        @Column(nullable = false)
        private String name;

        private LocalDate dateOfBirth;

        @Column(columnDefinition = "TEXT")
        private String info;

        @Column(columnDefinition = "TEXT")
        private String needToLearn;

        @Column(columnDefinition = "TEXT")
        private String goal;

        private LocalDate targetDate;

        // Empty constructor required by JPA
        public Child() {
        }

        public Child(String name, LocalDate dateOfBirth, String info,
                     String needToLearn, String goal, LocalDate targetDate) {
            this.name = name;
            this.dateOfBirth = dateOfBirth;
            this.info = info;
            this.needToLearn = needToLearn;
            this.goal = goal;
            this.targetDate = targetDate;
        }

        // ---- Getters and setters ----

        public Long getId() { return id; }
        public String getName() { return name; }
        public LocalDate getDateOfBirth() { return dateOfBirth; }
        public String getInfo() { return info; }
        public String getNeedToLearn() { return needToLearn; }
        public String getGoal() { return goal; }
        public LocalDate getTargetDate() { return targetDate; }

        public void setId(Long id) { this.id = id; }
        public void setName(String name) { this.name = name; }
        public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
        public void setInfo(String info) { this.info = info; }
        public void setNeedToLearn(String needToLearn) { this.needToLearn = needToLearn; }
        public void setGoal(String goal) { this.goal = goal; }
        public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }
    }

