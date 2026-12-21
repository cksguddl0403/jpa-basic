package basic.persistence.v2;

import org.hibernate.InstantiationException;                                              import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import support.JpaTest;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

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
        // 기본 생성자가 없어서 예외가 발생한다.
        assertThatThrownBy(() -> em.find(Member.class, 1L))
                .isInstanceOf(InstantiationException.class);
    }
}
