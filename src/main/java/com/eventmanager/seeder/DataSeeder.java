package com.eventmanager.seeder;

import com.eventmanager.model.Event;
import com.eventmanager.repository.EventRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final EventRepository eventRepository;

    public DataSeeder(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (eventRepository.count() == 0) {
            List<Event> seedEvents = Arrays.asList(
                Event.builder().name("React Workshop").date("2026-06-20").category("Workshop").location("Bangalore").build(),
                Event.builder().name("AI/ML Seminar").date("2026-06-22").category("Seminar").location("Mumbai").build(),
                Event.builder().name("Hackathon 2026").date("2026-06-25").category("Hackathon").location("Delhi").build(),
                Event.builder().name("Spring Boot Bootcamp").date("2026-06-28").category("Workshop").location("Hyderabad").build(),
                Event.builder().name("Cloud Computing Seminar").date("2026-07-01").category("Seminar").location("Pune").build(),
                Event.builder().name("Code Sprint").date("2026-07-05").category("Hackathon").location("Chennai").build(),
                Event.builder().name("UI/UX Design Workshop").date("2026-07-08").category("Workshop").location("Bangalore").build(),
                Event.builder().name("Cybersecurity Seminar").date("2026-07-10").category("Seminar").location("Kolkata").build(),
                Event.builder().name("Build-a-thon").date("2026-07-12").category("Hackathon").location("Bangalore").build(),
                Event.builder().name("Docker & Kubernetes Workshop").date("2026-07-15").category("Workshop").location("Mumbai").build(),
                Event.builder().name("Data Science Seminar").date("2026-07-18").category("Seminar").location("Delhi").build(),
                Event.builder().name("Startup Hackathon").date("2026-07-20").category("Hackathon").location("Hyderabad").build(),
                Event.builder().name("MongoDB Workshop").date("2026-07-22").category("Workshop").location("Pune").build(),
                Event.builder().name("Open Source Seminar").date("2026-07-25").category("Seminar").location("Bangalore").build(),
                Event.builder().name("National Code Fest").date("2026-07-28").category("Hackathon").location("Chennai").build()
            );

            eventRepository.saveAll(seedEvents);
            System.out.println("Database seeded successfully with " + seedEvents.size() + " events.");
        } else {
            System.out.println("Database already contains events, skipping seeding.");
        }
    }
}
