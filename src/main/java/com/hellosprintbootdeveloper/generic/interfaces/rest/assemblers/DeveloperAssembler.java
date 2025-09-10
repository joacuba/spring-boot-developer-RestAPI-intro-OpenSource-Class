package com.hellosprintbootdeveloper.generic.interfaces.rest.assemblers;

import com.hellosprintbootdeveloper.generic.domain.model.entity.Developer;
import com.hellosprintbootdeveloper.generic.interfaces.rest.resources.GreetDeveloperRequest;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;

/**
 * Assembler class to convert a {@link GreetDeveloperRequest}
 * into a {@link Developer} entity
 *
 * @author Open Source Application Development Team
 * @version 1.0
 */
public class DeveloperAssembler {

    /**
     * Converts a {@link GreetDeveloperRequest} into a {@link Developer} entity.
     * @param request the GreetDeveloperRequest object containing developer details, contains firstName and lastName.
     * @return the Developer entity or null if the request is invalid.
     */
    public static Developer toEntityFromRequest(GreetDeveloperRequest request) {
        if (ObjectUtils.isEmpty(request) || StringUtils.isAnyBlank(request.firstName(), request.lastName())) {
            return null;
        }
        return Developer.builder().firstName(request.firstName())
                .lastName(request.lastName())
                .build();
    }
}
