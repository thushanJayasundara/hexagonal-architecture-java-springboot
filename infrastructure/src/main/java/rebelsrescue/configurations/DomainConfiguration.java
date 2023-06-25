package rebelsrescue.configurations;

import ddd.DomainService;
import ddd.Stub;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import rebelsrescue.fleet.Fleet;

import static org.springframework.context.annotation.FilterType.ANNOTATION;

@Configuration
@ComponentScan(
        basePackageClasses = {Fleet.class},
        includeFilters = {@ComponentScan.Filter(type = ANNOTATION, classes = {DomainService.class, Stub.class})})
public class DomainConfiguration {
}
