package com.test.restful.member;
import com.test.restful.dto.member.req.MemberCreateReq;
import com.test.restful.dto.member.res.MemberCreateRes;
import com.test.restful.dto.member.res.MemberSearchRes;

import com.test.restful.entity.Member;
import com.test.restful.repository.MemberRepository;
import com.test.restful.service.member.MemberService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@AutoConfigureTestDatabase
@Transactional
public class MemberServiceIntegrationTest {
    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private MemberService memberService;

    @BeforeEach
    void setUp() {
        memberRepository.deleteAll();
    }

    @Test
    void create() {
        MemberCreateReq req = new MemberCreateReq(
                "Dokja",
                "Kim",
                "kim@example.com",
                "0123456789"
        );
        MemberCreateRes res = memberService.create(req);

        assertNotNull(res.getId());
        assertEquals("Dokja", res.getFirstName());
        assertEquals("Kim", res.getLastName());
        assertEquals("kim@example.com", res.getEmail());
        assertEquals("0123456789", res.getTel());

        Optional<Member> memberOpt = memberRepository.findById(res.getId());
        assertTrue(memberOpt.isPresent());
    }

    @Test
    void list() {
        memberRepository.save(
                new Member(
                        "Kim",
                        "Soo Hyoung",
                        "ham@example.com",
                        "0987654321",
                        LocalDateTime.now(),
                        LocalDateTime.now()
                )
        );
        memberRepository.save(
                new Member(
                        "Kim",
                        "Dokebi",
                        "King@example.com",
                        "1234567890",
                        LocalDateTime.now(),
                        LocalDateTime.now()
                )
        );

        Page<MemberSearchRes> result = memberService.list(null, 0, 10);

        assertEquals(2, result.getContent().size());
    }

    @Test
    void update() {
        MemberCreateReq memberReq = new MemberCreateReq(
                "kim",
                "dokja",
                "kim@example.com",
                "0123456798"
        );

        MemberCreateRes created = memberService.create(memberReq);

        MemberCreateReq updateReq = new MemberCreateReq(
                "han",
                "soohyoung",
                "han@example.com",
                "0000000000"
        );

        MemberCreateRes updated = memberService.update(created.getId(), updateReq);

        assertEquals("han", updated.getFirstName());
        assertEquals("soohyoung", updated.getLastName());
        assertEquals("han@example.com", updated.getEmail());
    }

    @Test
    void deleteById() {
        MemberCreateReq memberReq = new MemberCreateReq(
                "kim",
                "dokja",
                "kim@example.com",
                "0123456798"
        );

        // สร้าง member
        MemberCreateRes created = memberService.create(memberReq);

        memberService.deleteById(created.getId());

        Member deletedMember = memberRepository.findById(created.getId()).orElseThrow();
        assertNotNull(deletedMember.getDeletedAt());

        assertThrows(
                RuntimeException.class, // หรือ NotFoundException.class ถ้า import class แล้ว
                () -> memberService.findById(created.getId())
        );
    }
}
