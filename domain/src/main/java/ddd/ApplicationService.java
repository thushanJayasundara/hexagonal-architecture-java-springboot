package ddd;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * <p>
 * An Application Service, i.e. a class that orchestrates business decisions
 * </p>
 */
@Retention(RetentionPolicy.RUNTIME)
public @interface ApplicationService {
}
