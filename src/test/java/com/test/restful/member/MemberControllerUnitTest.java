package com.test.restful.controller;

import com.test.restful.dto.member.req.MemberCreateReq;
import com.test.restful.dto.member.res.MemberCreateRes;
import com.test.restful.dto.member.res.MemberSearchRes;
import com.test.restful.dto.member.res.MemberViewRes;
import com.test.restful.dto.uitl.SearchReq;
import com.test.restful.service.member.MemberService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MemberControllerUnitTest {

    @Mock
    private MemberService memberService;

    @InjectMocks
    private MemberController memberController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void create() {
        MemberCreateReq req = new MemberCreateReq(
                "kim",
                "dokja",
                "kim@exam.com",
                "0123456798"
        );

        MemberCreateRes res = new MemberCreateRes(
                1L,
                "kim",
                "dokja",
                "kim@exam.com",
                "0123456789"
        );

        when(memberService.create(req)).thenReturn(res);

        ResponseEntity<MemberCreateRes> response = memberController.create(req);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(res, response.getBody());
        verify(memberService, times(1)).create(req);
    }

    @Test
    void findAll() {
        SearchReq searchReq = new SearchReq();
        searchReq.setKeyword("kim");
        searchReq.setPage(0);
        searchReq.setSize(10);

        MemberSearchRes member1 = new MemberSearchRes(
                1L,
                "kim",
                "dokja",
                "kim@exam.com",
                "0123456789"
        );

        Page<MemberSearchRes> page = new PageImpl<>(List.of(member1));
        when(memberService.list("kim", 0, 10)).thenReturn(page);

        ResponseEntity<Page<MemberSearchRes>> response = memberController.findAll(searchReq);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(1, response.getBody().getTotalElements());
        verify(memberService, times(1)).list("kim", 0, 10);
    }

    @Test
    void findById() {
        MemberViewRes res = new MemberViewRes(
                1L,
                "kim",
                "dokja",
                "kim@exam.com",
                "0123456789"
        );

        when(memberService.findById(1L)).thenReturn(res);

        ResponseEntity<MemberViewRes> response = memberController.findById(1L);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(res, response.getBody());
        verify(memberService, times(1)).findById(1L);
    }

    @Test
    void update() {
        MemberCreateReq req = new MemberCreateReq(
                "jin",
                "dokja",
                "kim@exam.com",
                "0123456798"
        );

        MemberCreateRes res = new MemberCreateRes(
                1L,
                "jin",
                "dokja",
                "kim@exam.com",
                "0123456789"
        );

        when(memberService.update(1L, req)).thenReturn(res);

        ResponseEntity<MemberCreateRes> response = memberController.update(1L, req);

        assertEquals(200, response.getStatusCodeValue());
        assertEquals(res, response.getBody());
        verify(memberService, times(1)).update(1L, req);
    }

    @Test
    void deleteById() {
        doNothing().when(memberService).deleteById(1L);

        memberController.deleteById(1L);

        verify(memberService, times(1)).deleteById(1L);
    }
}
