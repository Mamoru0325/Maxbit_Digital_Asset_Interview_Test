package com.test.restful.controller;

import com.test.restful.dto.member.req.MemberCreateReq;
import com.test.restful.dto.member.res.MemberCreateRes;
import com.test.restful.dto.member.res.MemberSearchRes;
import com.test.restful.dto.member.res.MemberViewRes;
import com.test.restful.dto.uitl.SearchReq;
import com.test.restful.service.member.MemberService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/members")
public class MemberController {
    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping("/")
    public ResponseEntity<MemberCreateRes> create(@RequestBody @Valid MemberCreateReq body) {
        return ResponseEntity.ok(memberService.create(body));
    }

    @GetMapping("/")
    public ResponseEntity<Page<MemberSearchRes>> findAll(@ModelAttribute SearchReq req) {
        return ResponseEntity.ok(memberService.list(req.getKeyword(), req.getPage(), req.getSize()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberViewRes> findById(@PathVariable Long id) {
        return ResponseEntity.ok(memberService.findById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<MemberCreateRes> update(
            @PathVariable Long id,
            @RequestBody @Valid MemberCreateReq memberCreateReq
    ) {
        return ResponseEntity.ok(memberService.update(id, memberCreateReq));
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        memberService.deleteById(id);
    }
}
