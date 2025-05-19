package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.members.MemberCreateDTO;
import fr.iamdamba.admin4stream.dtos.members.MemberOneDTO;
import fr.iamdamba.admin4stream.dtos.members.MemberUpdateDTO;
import fr.iamdamba.admin4stream.entities.Member;
import fr.iamdamba.admin4stream.enums.RoleEnum;
import fr.iamdamba.admin4stream.repositories.MemberRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService implements UserDetailsService, ServiceInterface<MemberOneDTO, MemberCreateDTO, MemberUpdateDTO, Long> {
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
        Optional<Member> user = Optional.ofNullable(memberRepository.findByUsername(username));

        if (user.isPresent()) {
            Member memberEntity = user.get();
            return User.builder().username(memberEntity.getUsername()).password(memberEntity.getPassword())
                    .roles(memberEntity.getRole().getName())
                    .build();
        } else {
            throw new UsernameNotFoundException(username);
        }
    }

    @Override
    public MemberOneDTO save(MemberCreateDTO newEntity) {
        Optional<Member> member = memberRepository.findAll().stream().filter(mem -> mem.getUsername().equals(newEntity.getUsername())).findAny(); // TODO : call the repository) // TODO : call the repository); // TODO : return the entity>

        if (member.isPresent()) {
            return null;
        } else {
            Member memberEntity = new Member();
            memberEntity.setUsername(newEntity.getUsername());
            memberEntity.setFirstName(newEntity.getFirstName());
            memberEntity.setLastName(newEntity.getLastName());
            memberEntity.setEmail(newEntity.getEmail());
            memberEntity.setPassword(newEntity.getPassword());
            memberEntity.setRole(RoleEnum.valueOf(newEntity.getRole()));
            memberRepository.save(memberEntity);

            return MemberOneDTO.build(memberEntity);
        }
    }

    @Override
    public List<MemberOneDTO> findAll() {
        return memberRepository.findAll().stream().map(MemberOneDTO::build).toList();
    }

    @Override
    public MemberOneDTO findById(Long id) {
        Optional<Member> member = memberRepository.findById(id);
        if (member.isPresent()) {
            return MemberOneDTO.build(member.get());
        } else {
            return null;
        }
    }

    @Override
    public MemberOneDTO update(Long id, MemberUpdateDTO newEntity) {
        Optional<Member> member = memberRepository.findById(id);
        if (member.isPresent()) {
            Member memberEntity = member.get();
            memberEntity.setUsername(newEntity.getUsername());
            memberEntity.setFirstName(newEntity.getFirstName());
            memberEntity.setLastName(newEntity.getLastName());
            memberEntity.setEmail(newEntity.getEmail());
            memberEntity.setRole(RoleEnum.valueOf(newEntity.getRole()));
            memberRepository.save(memberEntity);

            return MemberOneDTO.build(memberEntity);
        } else {
            return null;
        }
    }

    @Override
    public MemberOneDTO delete(Long id) {
        Optional<Member> member = memberRepository.findById(id);
        if (member.isPresent()) {
            Member memberEntity = member.get();
            memberRepository.delete(memberEntity);
            return MemberOneDTO.build(memberEntity);
        } else {
            return null;
        }
    }

    public String changePassword(Long id, String newPassword) {
        Optional<Member> member = memberRepository.findById(id);
        if (member.isPresent()) {
            Member memberEntity = member.get();
            memberEntity.setPassword(newPassword);
            memberRepository.save(memberEntity);
            return "Password changed";
        } else {
            return null;
        }
    }
}
