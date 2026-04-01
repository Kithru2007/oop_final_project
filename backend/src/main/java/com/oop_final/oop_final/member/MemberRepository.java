package com.oop_final.oop_final.member;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository

public interface MemberRepository  extends JpaRepository<Member, Long> {

}
