package org.jqassistant.demo.architecture.hexagonal.user.application.mapper;

import com.buschmais.jqassistant.plugin.java.annotation.jQASuppress;

import org.jqassistant.demo.architecture.hexagonal.user.application.UserApplicationService;
import org.jqassistant.demo.architecture.hexagonal.user.application.model.User;
import org.mapstruct.Mapper;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Defines the mapper for {@link User}s and their Ids.
 * <p>
 * The actual implementation is generated using MapStruct.
 */
@Mapper
public abstract class UserIdMapper {

    @jQASuppress(value = "spring-injection:FieldInjectionIsNotAllowed", reason = "Field injection is required by MapStruct.", until = "2030-12-31")
    @Autowired
    private UserApplicationService userApplicationService;

    public Long map(User user) {
        return user != null ? user.getId() : null;
    }

    public User map(Long id) {
        return userApplicationService.findById(id);
    }
}

