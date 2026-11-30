package it.eng.dome.billing.scheduler.config;

import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.databind.introspect.AnnotationIntrospectorPair;

@Configuration 
public class JacksonSerializedNameConfig {

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer gsonSerializedNameCustomizer() {
        return builder -> builder.postConfigurer(objectMapper -> {

        	objectMapper.setAnnotationIntrospector(
                    AnnotationIntrospectorPair.pair(
                        new GsonSerializedNameIntrospector(),
                        objectMapper.getSerializationConfig()
                            .getAnnotationIntrospector()
                    )
                );
        });
    }
}