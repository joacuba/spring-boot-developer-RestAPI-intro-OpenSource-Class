package com.hellosprintbootdeveloper.generic.interfaces.rest.controllers;

import com.hellosprintbootdeveloper.generic.domain.model.entity.Developer;
import com.hellosprintbootdeveloper.generic.interfaces.rest.assemblers.DeveloperAssembler;
import com.hellosprintbootdeveloper.generic.interfaces.rest.assemblers.GreetDeveloperAssembler;
import com.hellosprintbootdeveloper.generic.interfaces.rest.resources.GreetDeveloperRequest;
import com.hellosprintbootdeveloper.generic.interfaces.rest.resources.GreetDeveloperResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

/**
 * REST controller for handling greeting-related requests to developers.
 * Provides endpoints to create and retrieving endpoints.
 *
 * @author Open Source Application Development Team
 * @version 1.0.0
 * @since 1.0.0
 */
@RestController
@RequestMapping("/api/v1/greetings")
public class GreetingsController {

    /**
     * Endpoint to greet a developer based on provided first and last names.
     *
     * @param firstName the first name of the developer (optional)
     * @param lastName  the last name of the developer (optional)
     * @return ResponseEntity containing GreetDeveloperResponse with greeting message
     */
    @GetMapping
    public ResponseEntity<GreetDeveloperResponse> greetDeveloper(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName) {
        Developer developer = (Objects.isNull(firstName) || Objects.isNull(lastName)) ?
                null : Developer.builder().firstName(firstName).lastName(lastName).build();
        System.out.println("Greeting developer: " + developer);
        GreetDeveloperResponse response = GreetDeveloperAssembler.toResourceFromEntity(developer);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<GreetDeveloperResponse> createGreeting(
            @RequestBody GreetDeveloperRequest request
    ) {
        Developer developer = DeveloperAssembler.toEntityFromRequest(request);
        GreetDeveloperResponse response = GreetDeveloperAssembler.toResourceFromEntity(developer);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

