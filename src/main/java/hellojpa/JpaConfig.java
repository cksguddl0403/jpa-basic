package hellojpa;

import jakarta.persistence.PersistenceConfiguration;

public class JpaConfig {
    public static PersistenceConfiguration createConfiguration() {
        PersistenceConfiguration configuration = new PersistenceConfiguration("hello");

        // 필수 속성
        configuration.property("jakarta.persistence.jdbc.driver",
                "org.h2.Driver");
        configuration.property("jakarta.persistence.jdbc.user", "sa");
        configuration.property("jakarta.persistence.jdbc.password", "");
        configuration.property("jakarta.persistence.jdbc.url", "jdbc:h2:tcp://localhost/~/jpabasic");

        // 엔티티 등록
        configuration.managedClass(Member.class);

        // 옵션
        configuration.property("hibernate.show_sql", "true");
        configuration.property("hibernate.format_sql", "true");
        configuration.property("hibernate.use_sql_comments", "true");
        configuration.property("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");

        return configuration;
    }
}
