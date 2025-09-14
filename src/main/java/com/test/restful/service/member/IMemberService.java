package com.test.restful.service.member;

import com.test.restful.dto.member.req.MemberCreateReq;
import com.test.restful.dto.member.res.MemberCreateRes;
import com.test.restful.dto.member.res.MemberSearchRes;
import com.test.restful.dto.member.res.MemberViewRes;
import org.springframework.data.domain.Page;

public interface IMemberService {
    MemberCreateRes create(MemberCreateReq newMember);
    Page<MemberSearchRes> list(String kw, int page, int size);
    MemberViewRes findById(Long id);
    MemberCreateRes update(Long id, MemberCreateReq newMember);
    void deleteById(Long id);
}
