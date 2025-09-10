package com.hellosprintbootdeveloper.generic.interfaces.rest.assemblers;

import com.hellosprintbootdeveloper.generic.domain.model.entity.Developer;
import com.hellosprintbootdeveloper.generic.interfaces.rest.resources.GreetDeveloperResponse;
import org.apache.commons.lang3.ObjectUtils;

/**
 * Assembler class to convert a {@link Developer} entity into a {@link GreetDeveloperResponse}
 *
 * @author Open Source Application Development Team
 * @version 1.0
 */
public class GreetDeveloperAssembler {

    /**
     * Converts a {@link Developer} entity into a {@link GreetDeveloperResponse}.
     *
     * @param developer the Developer entity containing developer details.
     * @return the GreetDeveloperResponse object or a default message if the developer is null or has empty/blank names.
     */
    public static GreetDeveloperResponse toResourceFromEntity(Developer developer) {
        if (isDeveloperNullOrEmptyNamed(developer)) {
            return new GreetDeveloperResponse("Welcome Anonymous Spring Boot Developer!");
        }
        return new GreetDeveloperResponse(
                developer.getId(),
                developer.getFullName(),
                "Congrats " + developer.getFullName() + " ! You are a Spring Boot Developer!");
    }

    /**
     * Validates if the {@link Developer} is null or has empty/blank names.
     * @param developer the {@link Developer} entity to validate.
     * @return true if the developer is null or has empty/blank names, false otherwise.
     */
    private static boolean isDeveloperNullOrEmptyNamed(Developer developer) {
        return ObjectUtils.isEmpty(developer) || developer.isAnyNameEmpty() || developer.isAnyNameBlank();
    }
}
