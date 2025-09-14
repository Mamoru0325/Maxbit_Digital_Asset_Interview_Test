package com.test.restful.member;

import com.test.restful.dto.member.req.MemberCreateReq;
import com.test.restful.dto.member.res.MemberCreateRes;
import com.test.restful.dto.member.res.MemberSearchRes;
import com.test.restful.dto.member.res.MemberViewRes;
import com.test.restful.entity.Member;
import com.test.restful.exception.NotFoundException;
import com.test.restful.repository.MemberRepository;
import com.test.restful.service.member.MemberService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MemberServiceUnitTest {

    @Mock
    private MemberRepository memberRepository;

    @InjectMocks
    private MemberService memberService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void create() {
        MemberCreateReq req = new MemberCreateReq(
                "Dokja",
                "Kim",
                "Kim@example.com",
                "0123456789"
        );

        Member savedMember = new Member(
                "Dokja",
                "Kim",
                "Kim@example.com",
                "0123456789",
                LocalDateTime.now(),
                LocalDateTime.now());
        savedMember.setId(1L);

        when(memberRepository.save(any(Member.class))).thenReturn(savedMember);

        MemberCreateRes res = memberService.create(req);

        assertNotNull(res);
        assertEquals(1L, res.getId());
        assertEquals("Dokja", res.getFirstName());
        assertEquals("Kim", res.getLastName());
        assertEquals("Kim@example.com", res.getEmail());
        assertEquals("0123456789", res.getTel());

        verify(memberRepository, times(1)).save(any(Member.class));
    }

    @Test
    void list() {
        List<Member> members = List.of(
                new Member(
                        1L,
                        "Dokja",
                        "Kim",
                        "Kim@example.com",
                        "0123456789",
                        LocalDateTime.now(),
                        LocalDateTime.now()
                ),
                new Member(
                        1L,
                        "Paweenwich",
                        "Thajadee",
                        "paweenwich@example.com",
                        "0234567891",
                        LocalDateTime.now(),
                        LocalDateTime.now()
                )
        );

        Page<Member> page = new PageImpl<>(members);
        when(((JpaSpecificationExecutor<Member>) memberRepository)
                .findAll(any(Specification.class), any(Pageable.class)))
                .thenReturn(page);

        Page<MemberSearchRes> res = memberService.list("Dokja", 0, 10);

        assertEquals(2, res.getTotalElements());
        assertEquals("Dokja", res.getContent().get(0).getFirstName());
        assertEquals("Paweenwich", res.getContent().get(1).getFirstName());
    }

    @Test
    void findById() {
        Member member = new Member(
                "Dokja",
                "Kim",
                "Kim@example.com",
                "0123456789",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        member.setId(1L);

        when(memberRepository.findOne(any(Specification.class))).thenReturn(Optional.of(member));

        MemberViewRes res = memberService.findById(1L);

        assertNotNull(res);
        assertEquals(1L, res.getId());
        assertEquals("Dokja", res.getFirstName());
    }

    @Test
    void findByIdNotFound() {
        when(memberRepository.findOne(any(Specification.class))).thenReturn(Optional.empty());
        assertThrows(NotFoundException.class, () -> memberService.findById(5L));
    }

    @Test
    void update() {
        Long memberId = 1L;
        MemberCreateReq req = new MemberCreateReq(
                "Dokja",
                "Kim",
                "kim@example.com",
                "0123456789"

        );

        Member exiting = new Member(
                memberId,
                "Demon King",
                "Salvation",
                "Salvation@example.com",
                "0123456789",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        exiting.setId(memberId);

        Member updated = new Member(
                memberId,
                "Dokja",
                "Kim",
                "kim@example.com",
                "0123456789",
                LocalDateTime.now(),
                LocalDateTime.now()
        );
        updated.setId(1L);

        when(memberRepository.findOne(any(Specification.class)))
                .thenReturn(Optional.of(exiting));

        when(memberRepository.save(any(Member.class))).thenReturn(updated);

        MemberCreateRes res = memberService.update(memberId, req);

        assertEquals("Dokja", res.getFirstName());
        assertEquals("Kim", res.getLastName());

        verify(memberRepository, times(1)).findOne(any(Specification.class));
        verify(memberRepository, times(1)).save(exiting);
    }

    @Test
    void deleteById() {
        Long memberId = 1L;
        Member member = new Member(
                memberId,
                "Dokja",
                "Kim",
                "kim@example.com",
                "0123456789",
                LocalDateTime.now(),
                LocalDateTime.now());

        when(memberRepository.findOne(any(Specification.class)))
                .thenReturn(Optional.of(member));

        memberService.deleteById(1L);

        assertNotNull(member.getDeletedAt());
    }

    @Test
    void deleteByIdNotFound() {
        when(memberRepository.findOne(any(Specification.class))).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> memberService.deleteById(1L));
    }
}
