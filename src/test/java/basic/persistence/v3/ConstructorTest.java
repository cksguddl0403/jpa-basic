package basic.persistence.v3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import support.JpaTest;

public class ConstructorTest extends JpaTest {

    @BeforeEach
    void initData() {
        // 실습 데이터: 회원 1을 저장해둔다.
        emf.runInTransaction(initEm -> {
            initEm.persist(new Member(1L, "HelloJPA"));
        });
    }

    @Test
    void find() {
        Member findMember = em.find(Member.class, 1L);
        System.out.println("findMember.getName() = " + findMember.getName());

        tx.commit();
    }
}
