package example.securitydemo2.Controller;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
public class HealthController {
    @GetMapping("/health")
//    @PreAuthorize("hasAuthority('APP_READ')") // this will check for the permissions
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')") // this will check for the 'Role'
    public String getHealth() {
        return "The application is healthy.";
    }

    @DeleteMapping("/delete")
    @PreAuthorize("hasAuthority('APP_DELETE')")
//    @PostAuthorize("returnObject.charAt(3) == 'a'") // using this we can return the object only if the given condition is matched
    public String deleteMethod() {
        return "This is a delete method and can only be called with the authority";
    }

    @PostMapping("/write")
    @PreAuthorize("hasAuthority('APP_WRITE')")
    public String writeMethod() {
        return "This is a write method and can only be called with the authority";
    }
}
