package basic.persistence.v1;

import org.junit.jupiter.api.Test;
import support.JpaTest;

class PersistTest extends JpaTest {
    @Test
    void persist() {
        // 비영속
        Member member = new Member();
        member.setId(100L);
        member.setName("HelloJPA");

        // 영속
        System.out.println("=== BEFORE ===");
        em.persist(member);
        System.out.println("=== AFTER ===");
        tx.commit();
    }
}