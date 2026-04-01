package com.oop_final.oop_final.member;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/members")

@CrossOrigin(origins = "*")

public class MemberController {
    @Autowired
    private MemberService memberService;

    @PostMapping
    public ResponseEntity<Member> create(@RequestBody Member member) {
        Member saved = memberService.createMember(member);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public List<Member> findAll() {
        return memberService.findAll();
    }
}
