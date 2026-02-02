package com.example.children_management.child;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component  // tells Spring to create this class and run it
public class ChildDataLoader implements CommandLineRunner {

    private final ChildRepository childRepository;

    public ChildDataLoader(ChildRepository childRepository) {
        this.childRepository = childRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Only insert example data if there are no children yet
        if (childRepository.count() == 0) {
            Child child = new Child();
            child.setName("Mato");
            child.setDateOfBirth(LocalDate.of(2016, 9, 11));
            child.setInfo("Likes math and LEGO.");
            child.setNeedToLearn("Improve reading in Slovak.");
            child.setGoal("Read one simple book alone.");
            child.setTargetDate(LocalDate.of(2025, 12, 31));

            childRepository.save(child);
        }

        // Print all children from DB
        List<Child> allChildren = childRepository.findAll();
        System.out.println("---- Children in database ----");
        for (Child c : allChildren) {
            System.out.println(
                    c.getId() + " | " +
                            c.getName() + " | " +
                            c.getNeedToLearn() + " | " +
                            c.getGoal()
            );
        }
    }
}