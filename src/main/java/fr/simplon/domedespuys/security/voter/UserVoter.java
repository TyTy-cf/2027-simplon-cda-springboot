package fr.simplon.domedespuys.security.voter;

import fr.simplon.domedespuys.entity.User;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component("userVoter")
public class UserVoter {

    public boolean canEdit(String userId, Authentication authentication) {
        return authentication.getPrincipal() instanceof User currentUser
                && currentUser.getId().toString().equals(userId);
    }

}
