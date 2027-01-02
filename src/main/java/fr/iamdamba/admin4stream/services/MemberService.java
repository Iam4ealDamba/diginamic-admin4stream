package fr.iamdamba.admin4stream.services;

import fr.iamdamba.admin4stream.dtos.members.*;
import fr.iamdamba.admin4stream.entities.MemberEntity;
import fr.iamdamba.admin4stream.enums.RoleEnum;
import fr.iamdamba.admin4stream.repositories.MemberRepository;
import fr.iamdamba.admin4stream.services.interfaces.ServiceInterface;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MemberService implements ServiceInterface<MemberOneDTO, MemberCreateDTO, MemberUpdateDTO, Long> {
    @Autowired
    private MemberRepository memberRepository;

    protected final Log logger = LogFactory.getLog(this.getClass());

    public Page<MemberOneDTO> search(String search, Pageable pageable) {
        search = search == null ? "" : search.trim();
        Page<MemberEntity> resultPage = memberRepository.searchMember(search, pageable);
        Page<MemberOneDTO> result = resultPage.map(MemberOneDTO::build);
        return result;
    }

    @Override
    public MemberOneDTO save(MemberCreateDTO newEntity) {

        Optional<MemberEntity> member = memberRepository.findAll().stream().filter(mem -> mem.getUsername().equals(newEntity.getUsername())).findAny(); // TODO : call the repository) // TODO : call the repository); // TODO : return the entity>

        if (member.isPresent()) {
            return null;
        } else {
            MemberEntity memberEntity = new MemberEntity();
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
        Optional<MemberEntity> member = memberRepository.findById(id);
        if (member.isPresent()) {
            return MemberOneDTO.build(member.get());
        } else {
            return null;
        }
    }

    public MemberOneDTO findByName(String name) {
        Optional<MemberEntity> member = memberRepository.findByUsername(name);
        if (member.isPresent()) {
            return MemberOneDTO.build(member.get());
        } else {
            return null;
        }
    }

    @Override
    public MemberOneDTO update(Long id, MemberUpdateDTO newEntity) {
        Optional<MemberEntity> member = memberRepository.findById(id);
        if (member.isPresent()) {
            MemberEntity memberEntity = member.get();
            memberEntity.setUsername(newEntity.getUsername());
            memberEntity.setFirstName(newEntity.getFirstName());
            memberEntity.setLastName(newEntity.getLastName());
            memberEntity.setEmail(newEntity.getEmail());
            memberEntity.setRole(RoleEnum.valueOf(newEntity.getRole()));

            MemberEntity memberEntityUpdated = memberRepository.save(memberEntity);
            MemberOneDTO memberOneDTO = MemberOneDTO.build(memberEntityUpdated);

            return MemberOneDTO.build(memberEntity);
        } else {
            return null;
        }
    }

    @Override
    public MemberOneDTO delete(Long id) {
        Optional<MemberEntity> member = memberRepository.findById(id);
        if (member.isPresent()) {
            MemberEntity memberEntity = member.get();
            memberRepository.delete(memberEntity);

            return MemberOneDTO.build(memberEntity);
        } else {
            return null;
        }
    }

    public String changePassword(Long id, String newPassword) {
        Optional<MemberEntity> member = memberRepository.findById(id);
        if (member.isPresent()) {
            MemberEntity memberEntity = member.get();
            memberEntity.setPassword(newPassword);
            memberRepository.save(memberEntity);
            return "Password changed";
        } else {
            return null;
        }
    }
}
