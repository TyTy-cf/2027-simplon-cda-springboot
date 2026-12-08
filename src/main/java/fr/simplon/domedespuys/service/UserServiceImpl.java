package fr.simplon.domedespuys.service;

import fr.simplon.domedespuys.dto.UserPostDTO;
import fr.simplon.domedespuys.dto.UserPutDTO;
import fr.simplon.domedespuys.entity.User;
import fr.simplon.domedespuys.repository.UserRepository;
import fr.simplon.domedespuys.service.interfaces.IUserService;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements IUserService {

    private UserRepository userRepository;
    private BCryptPasswordEncoder passwordEncoder;

    @Override
    public User create(UserPostDTO dto) {
        User user = new User();
        user.setRoles("[\"ROLE_USER\"]");
        user.setEmail(dto.email);
        user.setFirstName(dto.firstname);
        user.setLastName(dto.lastname);
        user.setPassword(passwordEncoder.encode(dto.password));

        return userRepository.saveAndFlush(user);
    }

    @Override
    public boolean delete(String id) {
        return false;
    }

    @Override
    public User getById(String id) {
        return userRepository
                .findById(Long.valueOf(id))
                .orElse(null);
    }

    @Override
    public User update(String id, UserPutDTO dto) {
        User user = getById(id);
        if (user != null) {
            user.setFirstName(dto.firstname);
            user.setLastName(dto.lastname);
            user.setPhone(dto.phone);
            userRepository.saveAndFlush(user);
        }
        return user;
    }

    @Override
    public UserDetails loadUserByUsername(@NonNull String username) {
        User user;
        try {
            Long id =  Long.valueOf(username);
            user = userRepository.findById(id)
                    .orElseThrow(() -> new UsernameNotFoundException(username));
        } catch (Exception e) {
            user = userRepository.findByEmail(username)
                    .orElseThrow(() -> new UsernameNotFoundException(username));
        }
        return user;
    }

}
