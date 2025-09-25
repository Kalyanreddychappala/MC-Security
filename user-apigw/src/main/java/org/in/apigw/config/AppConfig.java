package org.in.apigw.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
	@Value("${create.user.url}")
	private String createUserUrl;
	@Value("${read.single.url}")
	private String readSingleUrl;
	@Value("${delete.url}")
	private String deleteUrl;
	

		
	@Bean
	public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
		return builder.routes().route("user-registration",r->r.path("/employees")
				.and().method("POST")
				.uri(createUserUrl))
				
				.route("user-read-single-record",r->r.path("/getemployee/**")
						.and().method("GET")
						.uri(readSingleUrl))
				
				.route("user-delete",r->r.path("/employee/**")
						.and().method("DELETE")
						.uri(deleteUrl))
				
				.build();
	}
}
