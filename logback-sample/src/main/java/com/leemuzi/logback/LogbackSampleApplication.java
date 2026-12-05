package com.leemuzi.logback;

import ch.qos.logback.core.util.StatusPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.ConfigurableEnvironment;

@SpringBootApplication
public class LogbackSampleApplication {

    private static final Logger LOG = LoggerFactory.getLogger(LogbackSampleApplication.class);

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(LogbackSampleApplication.class);
        ConfigurableEnvironment env = app.run(args).getEnvironment();
        LOG.info("{} 应用启动成功", "LogbackSampleApplication");
    }

}
