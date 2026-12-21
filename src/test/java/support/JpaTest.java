package support;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.util.Map;

public abstract class JpaTest {
    protected EntityManagerFactory emf;
    protected EntityManager em;
    protected EntityTransaction tx;
    @BeforeEach
    void beforeEach() {
        emf = JpaSupport.createEntityManagerFactory(getClass(), properties());
        em = emf.createEntityManager();
        tx = em.getTransaction();
        tx.begin();
    }

    @AfterEach
    void afterEach() {
        if (tx != null && tx.isActive()) {
            tx.rollback();
        }
        if (em != null && em.isOpen()) {
            em.close();
        }
        if (emf != null) {
            emf.close();
        }
    }
    /**
     * 테스트 클래스에서 설정을 추가하거나 바꾸고 싶으면 이 메서드를 오버라이딩한다.
     */
    protected Map<String, Object> properties() {
        return Map.of();
    }

}