package ch.resmo.myapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import nz.net.ultraq.thymeleaf.layoutdialect.LayoutDialect;
import org.thymeleaf.extras.minify.dialect.MinifierDialect;


@Configuration
public class WebTemplateConfig  {
    @Bean
    public LayoutDialect layoutDialect() {
        return new LayoutDialect();
    }

    @Bean
    public MinifierDialect minifierDialect() {
        return new MinifierDialect();
    }
}
