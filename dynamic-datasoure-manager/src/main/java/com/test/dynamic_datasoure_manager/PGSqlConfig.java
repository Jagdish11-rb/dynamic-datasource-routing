package com.test.dynamic_datasoure_manager;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.core.env.Environment;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableJpaRepositories(
        basePackages = "com.test.dynamic_datasoure_manager",
        entityManagerFactoryRef = "demoEntityManager",
        transactionManagerRef = "demoTransactionManager"
)
public class PGSqlConfig {
    private static final Logger logger = LoggerFactory.getLogger(PGSqlConfig.class);
    @Autowired
    private Environment env;

    @Autowired
    @Lazy
    private DataSource demoDataSource;

    @Bean
    public LocalContainerEntityManagerFactoryBean demoEntityManager() {
        LocalContainerEntityManagerFactoryBean em = new LocalContainerEntityManagerFactoryBean();
        em.setDataSource(demoDataSource);
        em.setPackagesToScan(new String[]{"com.test.dynamic_datasoure_manager"});
        HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
        em.setJpaVendorAdapter(vendorAdapter);
        HashMap<String, Object> properties = new HashMap<>();
        //        properties.put("hibernate.hbm2ddl.auto", env.getProperty("hibernate.hbm2ddl.auto"));
        properties.put("hibernate.dialect", env.getProperty("hibernate.dialect"));
        em.setJpaPropertyMap(properties);
        return em;
    }

    @Bean
    public DataSource demoDataSource() throws IOException {

        HikariConfig commonHikariConfig = new HikariConfig();
        commonHikariConfig.setMinimumIdle(Integer.parseInt(env.getProperty("spring.datasource.hikari.minimumIdle")));
        commonHikariConfig.setMaximumPoolSize(Integer.parseInt(env.getProperty("spring.datasource.hikari.maximumPoolSize")));
        commonHikariConfig.setIdleTimeout(Integer.parseInt(env.getProperty("spring.datasource.hikari.idleTimeout")));
        commonHikariConfig.setPoolName(env.getProperty("spring.datasource.hikari.poolName"));
        commonHikariConfig.setMaxLifetime(Integer.parseInt(env.getProperty("spring.datasource.hikari.maxLifetime")));
        commonHikariConfig.setConnectionTimeout(Integer.parseInt(env.getProperty("spring.datasource.hikari.connectionTimeout")));
        commonHikariConfig.setLeakDetectionThreshold(Integer.parseInt(env.getProperty("spring.datasource.hikari.leak-detection-threshold")));
        commonHikariConfig.setDriverClassName(env.getProperty("datasource.driver-class-name"));
        commonHikariConfig.setJdbcUrl("jdbc:postgresql://" + env.getProperty("common.ip")+ ":5432/common_admins?autoReconnect=true&useSSL=false");
        commonHikariConfig.setUsername(env.getProperty("common.username"));
        commonHikariConfig.setPassword(env.getProperty("common.password"));

        HikariConfig cscHikariConfig = new HikariConfig();
        cscHikariConfig.setMinimumIdle(Integer.parseInt(env.getProperty("spring.datasource.hikari.minimumIdle")));
        cscHikariConfig.setMaximumPoolSize(Integer.parseInt(env.getProperty("spring.datasource.hikari.maximumPoolSize")));
        cscHikariConfig.setIdleTimeout(Integer.parseInt(env.getProperty("spring.datasource.hikari.idleTimeout")));
        cscHikariConfig.setPoolName(env.getProperty("spring.datasource.hikari.poolName"));
        cscHikariConfig.setMaxLifetime(Integer.parseInt(env.getProperty("spring.datasource.hikari.maxLifetime")));
        cscHikariConfig.setConnectionTimeout(Integer.parseInt(env.getProperty("spring.datasource.hikari.connectionTimeout")));
        cscHikariConfig.setLeakDetectionThreshold(Integer.parseInt(env.getProperty("spring.datasource.hikari.leak-detection-threshold")));
        cscHikariConfig.setDriverClassName(env.getProperty("datasource.driver-class-name"));
        cscHikariConfig.setJdbcUrl("jdbc:postgresql://" + env.getProperty("csc.ip") + ":5432/csc_admin?autoReconnect=true&useSSL=false");
        cscHikariConfig.setUsername(env.getProperty("csc.username"));
        cscHikariConfig.setPassword(env.getProperty("csc.password"));

        Map<Object, Object> resolvedDataSources = new HashMap<>();
        resolvedDataSources.put("common", new HikariDataSource(commonHikariConfig));
        resolvedDataSources.put("csc", new HikariDataSource(cscHikariConfig));

        BankWiseRoutingDataSource dataSource = new BankWiseRoutingDataSource();
        dataSource.setTargetDataSources(resolvedDataSources);
        dataSource.setDefaultTargetDataSource(new HikariDataSource(commonHikariConfig));

        return dataSource;
    }

    @Bean
    public PlatformTransactionManager demoTransactionManager() {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(demoEntityManager().getObject());
        return transactionManager;
    }
}
