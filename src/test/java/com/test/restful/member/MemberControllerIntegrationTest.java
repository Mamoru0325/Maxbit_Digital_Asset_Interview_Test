package com.test.restful.member;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.test.restful.dto.member.req.MemberCreateReq;
import com.test.restful.dto.member.res.MemberCreateRes;
import com.test.restful.dto.member.res.MemberSearchRes;
import com.test.restful.dto.member.res.MemberViewRes;
import com.test.restful.service.member.MemberService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class MemberControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private MemberService memberService;

    @Test
    void testCreateMember() throws Exception {
        MemberCreateReq req = new MemberCreateReq();
        req.setFirstName("John");
        req.setLastName("Doe");
        req.setEmail("john.doe@example.com");
        req.setTel("0899999999");

        MemberCreateRes res = new MemberCreateRes();
        res.setId(1L);
        res.setFirstName("John");
        res.setLastName("Doe");
        res.setEmail("john.doe@example.com");
        res.setTel("0899999999");

        Mockito.when(memberService.create(Mockito.any(MemberCreateReq.class))).thenReturn(res);

        mockMvc.perform(post("/members/")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.firstName", is("John")))
                .andExpect(jsonPath("$.lastName", is("Doe")))
                .andExpect(jsonPath("$.email", is("john.doe@example.com")))
                .andExpect(jsonPath("$.tel", is("0899999999")));
    }

    @Test
    void testFindAllMembers() throws Exception {
        MemberSearchRes searchRes = new MemberSearchRes();
        searchRes.setId(1L);
        searchRes.setFirstName("John");
        searchRes.setLastName("Doe");

        Page<MemberSearchRes> page = new PageImpl<>(
                Collections.singletonList(searchRes),
                PageRequest.of(0, 10),
                1
        );

        Mockito.when(memberService.list(Mockito.anyString(), Mockito.anyInt(), Mockito.anyInt()))
                .thenReturn(page);

        mockMvc.perform(get("/members/")
                        .param("keyword", "John")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].id", is(1)))
                .andExpect(jsonPath("$.content[0].firstName", is("John")))
                .andExpect(jsonPath("$.content[0].lastName", is("Doe")));
    }

    @Test
    void testFindMemberById() throws Exception {
        MemberViewRes res = new MemberViewRes();
        res.setId(1L);
        res.setFirstName("John");
        res.setLastName("Doe");

        Mockito.when(memberService.findById(1L)).thenReturn(res);

        mockMvc.perform(get("/members/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.firstName", is("John")))
                .andExpect(jsonPath("$.lastName", is("Doe")));
    }

    @Test
    void testUpdateMember() throws Exception {
        MemberCreateReq req = new MemberCreateReq();
        req.setFirstName("Jane");
        req.setLastName("Smith");
        req.setEmail("jane.smith@example.com"); // ✅ ต้องใส่
        req.setTel("0812345678");               // ✅ ต้องใส่

        MemberCreateRes res = new MemberCreateRes();
        res.setId(1L);
        res.setFirstName("Jane");
        res.setLastName("Smith");
        res.setEmail("jane.smith@example.com");
        res.setTel("0812345678");

        Mockito.when(memberService.update(Mockito.eq(1L), Mockito.any(MemberCreateReq.class)))
                .thenReturn(res);

        mockMvc.perform(patch("/members/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.firstName", is("Jane")))
                .andExpect(jsonPath("$.lastName", is("Smith")))
                .andExpect(jsonPath("$.email", is("jane.smith@example.com")))
                .andExpect(jsonPath("$.tel", is("0812345678")));
    }

    @Test
    void testDeleteMember() throws Exception {
        Mockito.doNothing().when(memberService).deleteById(1L);

        mockMvc.perform(delete("/members/1"))
                .andExpect(status().isOk());
    }
}
