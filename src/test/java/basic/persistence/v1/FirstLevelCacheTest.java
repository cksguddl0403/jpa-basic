package basic.persistence.v1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import support.JpaTest;

class FirstLevelCacheTest extends JpaTest {

    @Test
    void findFromCache() {
        // 비영속
        Member member = new Member();
        member.setId(100L);
        member.setName("HelloJPA");

        // 영속
        System.out.println("=== BEFORE ===");
        em.persist(member);
        System.out.println("=== AFTER ===");

        Member findMember = em.find(Member.class, 100L);
        System.out.println("findMember.getId() = " + findMember.getId());
        System.out.println("findMember.getName() = " + findMember.getName());

        tx.commit();
    }

    @Test
    void findTwice() {
        System.out.println("=== 첫 번째 조회 ===");
        Member findMember1 = em.find(Member.class, 1L);
        System.out.println("=== 두 번째 조회 ===");
        Member findMember2 = em.find(Member.class, 1L);
        System.out.println("=== 조회 완료 ===");
    }

    @Test
    void identity() {
        Member findMember1 = em.find(Member.class, 1L);
        Member findMember2 = em.find(Member.class, 1L);

        System.out.println("findMember1 = " + findMember1);
        System.out.println("findMember2 = " + findMember2);
        System.out.println("result = " + (findMember1 == findMember2));

        tx.commit();
    }

    @BeforeEach
    void initData() {
        emf.runInTransaction(initEm -> {
            Member member = new Member();
            member.setId(1L);
            member.setName("HelloJPA");
            initEm.persist(member);
        });
    }
}