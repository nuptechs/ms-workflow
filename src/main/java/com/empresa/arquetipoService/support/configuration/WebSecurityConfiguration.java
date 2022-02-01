package com.empresa.arquetipoService.support.configuration;

import com.cloudsupport.security.AuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;
import java.util.Collections;

// Classic Spring Security configuration
@Configuration
public class WebSecurityConfiguration extends WebSecurityConfigurerAdapter {

    @Override
    public void configure(WebSecurity web) {
        web
                .ignoring()

                    // H2
                    .antMatchers("/h2-console/**")

                    // Swagger and OpenAPI
                    .antMatchers("/swagger-ui/**")
                    .antMatchers("/swagger-resources/**")
                    .antMatchers("/webjars/**")
                    .antMatchers("/v2/api-docs/**")
                    .antMatchers("/v3/api-docs/**")

                    // Actuator
                    .antMatchers("/actuator/**");
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
                .csrf()
                    .disable()
                .cors()
                .and()
                .anonymous()
                .and()
                .addFilterBefore(new AuthenticationFilter(), BasicAuthenticationFilter.class);
    }

    @Bean
    public CorsFilter corsFilter() {
        final CorsConfiguration config = new CorsConfiguration();

        // Provide list of origins if you want multiple origins
        config.setAllowedOrigins(Collections.singletonList("*"));

        // Without OPTIONS on list, Spring Security will block OPTIONS request (403 - Invalid CORS request)
        // unless you have @CrossOrigin on the endpoint
        // With OPTIONS, CORS will be globally allowed
        config.setAllowedMethods(Arrays.asList("GET", "POST", "OPTIONS"));

        // For SwaggerUI only
        // Do not use *, because headers will be duplicated by the Gateway CORS filter
        final UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/v2/api-docs/**", config);
        return new CorsFilter(source);
    }
}