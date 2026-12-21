package basic.persistence.v3;

import org.junit.jupiter.api.Test;
import support.JpaTest;

class WriteBehindTest extends JpaTest {

    @Test
    void writeBehind() {
        Member memberA = new Member(1L, "memberA");
        Member memberB = new Member(2L, "memberB");

        em.persist(memberA);
        em.persist(memberB);

        //여기까지 INSERT SQL을 데이터베이스에 보내지 않는다.
        System.out.println("===== persist() 호출 직후 =====");

        tx.commit();
    }
}
