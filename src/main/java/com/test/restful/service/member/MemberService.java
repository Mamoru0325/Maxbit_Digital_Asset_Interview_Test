package com.test.restful.service.member;

import com.test.restful.dto.member.req.MemberCreateReq;
import com.test.restful.dto.member.res.MemberCreateRes;
import com.test.restful.dto.member.res.MemberSearchRes;
import com.test.restful.dto.member.res.MemberViewRes;
import com.test.restful.entity.Member;
import com.test.restful.exception.NotFoundException;
import com.test.restful.repository.MemberRepository;
import com.test.restful.specification.member.MemberSearchSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class MemberService implements IMemberService{
    private final MemberRepository memberRepository;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Override
    public MemberCreateRes create(MemberCreateReq newMember) {
        Member member = new Member(
                newMember.getFirstName(),
                newMember.getLastName(),
                newMember.getEmail(),
                newMember.getTel(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        member = memberRepository.save(member);
        return new MemberCreateRes(
                member.getId(),
                member.getFirstName(),
                member.getLastName(),
                member.getEmail(),
                member.getTel()
        );
    }

    @Override
    public Page<MemberSearchRes> list(String kw, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id"));
        Specification<Member> spec = MemberSearchSpecification.nullDeletedAt();
        if(kw != null && !kw.isBlank()) {
            Specification<Member> searchSpec = Specification.anyOf(
                    MemberSearchSpecification.hasFirstName(kw),
                    MemberSearchSpecification.hasLastName(kw),
                    MemberSearchSpecification.hasEmail(kw),
                    MemberSearchSpecification.hasTel(kw)
            );
            spec = spec.and(searchSpec);
        }
        return memberRepository
                .findAll(spec, pageable)
                .map(
                        query -> new MemberSearchRes(
                                query.getId(),
                                query.getFirstName(),
                                query.getLastName(),
                                query.getEmail(),
                                query.getTel()
                        )
                );
    }

    @Override
    public MemberViewRes findById(Long id) {
        Specification<Member> spec = Specification.allOf(
                MemberSearchSpecification.nullDeletedAt(),
                MemberSearchSpecification.hasId(id)
        );
        Member member = memberRepository
                .findOne(spec)
                .orElseThrow(() -> new NotFoundException("Member", id));
        return new MemberViewRes(
                member.getId(),
                member.getFirstName(),
                member.getLastName(),
                member.getEmail(),
                member.getTel()
        );
    }

    @Override
    public MemberCreateRes update(Long id, MemberCreateReq newMember) {
        if (newMember == null) {
            throw new IllegalArgumentException("Update request cannot be null");
        }
        Specification<Member> spec = Specification.allOf(
                MemberSearchSpecification.nullDeletedAt(),
                MemberSearchSpecification.hasId(id)
        );
        Member oldMember = memberRepository
                .findOne(spec)
                .orElseThrow(() -> new NotFoundException("Member", id));
        oldMember.setUpdatedAt(LocalDateTime.now());
        oldMember.setFirstName(newMember.getFirstName());
        oldMember.setLastName(newMember.getLastName());
        oldMember.setEmail(newMember.getEmail());
        oldMember.setTel(newMember.getTel());
        oldMember = memberRepository.save(oldMember);
        return new MemberCreateRes(
                oldMember.getId(),
                oldMember.getFirstName(),
                oldMember.getLastName(),
                oldMember.getEmail(),
                oldMember.getTel()
        );
    }

    @Override
    public void deleteById(Long id) {
        Specification<Member> spec = Specification.allOf(
                MemberSearchSpecification.nullDeletedAt(),
                MemberSearchSpecification.hasId(id)
        );
        Member member = memberRepository
                .findOne(spec)
                .orElseThrow(() -> new NotFoundException("Member", id));
        member.setDeletedAt(LocalDateTime.now());
        memberRepository.save(member);
    }
}
