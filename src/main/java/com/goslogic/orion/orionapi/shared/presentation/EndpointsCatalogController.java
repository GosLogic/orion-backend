package com.goslogic.orion.orionapi.shared.presentation;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
public class EndpointsCatalogController {

    private final RequestMappingHandlerMapping handlerMapping;

    public EndpointsCatalogController(
            @Qualifier("requestMappingHandlerMapping") RequestMappingHandlerMapping handlerMapping) {
        this.handlerMapping = handlerMapping;
    }

    @GetMapping("/")
    public Map<String, Object> root() {
        return Map.of(
                "application", "Orion Fleet Management API",
                "version", "0.0.1-SNAPSHOT",
                "endpoints_catalog", "/endpoints",
                "actuator_mappings", "/actuator/mappings",
                "health", "/actuator/health"
        );
    }

    @GetMapping("/endpoints")
    public List<Map<String, String>> listEndpoints() {
        return handlerMapping.getHandlerMethods().entrySet().stream()
                .map(entry -> {
                    String methods = entry.getKey().getMethodsCondition().getMethods().toString();
                    String patterns = entry.getKey().getPatternValues().toString();
                    String controller = entry.getValue().getBeanType().getSimpleName();
                    String method = entry.getValue().getMethod().getName();
                    return Map.of(
                            "methods", methods.isEmpty() ? "[GET,POST,PUT,PATCH,DELETE]" : methods,
                            "path", patterns,
                            "controller", controller,
                            "handler", method
                    );
                })
                .collect(Collectors.toList());
    }
}
