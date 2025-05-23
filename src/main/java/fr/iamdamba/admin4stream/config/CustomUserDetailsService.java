package fr.iamdamba.admin4stream.config;

import fr.iamdamba.admin4stream.entities.MemberEntity;
import fr.iamdamba.admin4stream.repositories.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private MemberRepository memberRepository;

    /**
     * Load user detail from username
     *
     * @param username - the username of the user
     * @throws UsernameNotFoundException if the user is not found
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<MemberEntity> user = memberRepository.findByUsername(username);

        if (user.isPresent()) {
            MemberEntity memberEntity = user.get();
            String role = memberEntity.getRole().getName();
            return User.builder()
                    .username(memberEntity.getUsername())
                    .password(memberEntity.getPassword())
                    .roles(role)
                    .build();
        } else {
            throw new UsernameNotFoundException(username);
        }
    }
}
