package com.restaurant.bai4.configuration;

import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;

@Configuration
@EnableWebMvc
public class WebConfig implements WebMvcConfigurer {

    @Bean
    public SpringResourceTemplateResolver templateResolver() {
        SpringResourceTemplateResolver resolver = new SpringResourceTemplateResolver();
        resolver.setPrefix("/WEB-INF/templates/");
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");
        resolver.setTemplateMode("HTML"); // Quan trọng: chỉ định chế độ HTML
        return resolver;
    }

    //Sai phần mở rộng (suffix)
    //
    //Bạn đang để resolver.setSuffix(".jsp").
    //
    //Thymeleaf không làm việc với .jsp, mà chuẩn của nó là .html hoặc .xhtml.
    //
    //Đây là nguyên nhân khiến hệ thống không tìm thấy template đúng định dạng.
    //
    //Sai thư mục chứa template (prefix)
    //
    //Bạn đang để resolver.setPrefix("/WEB-INF/views").
    //
    //Theo convention của Thymeleaf, template thường đặt trong /WEB-INF/templates/.
    //
    //Nếu để sai đường dẫn, hệ thống sẽ báo lỗi 404 hoặc 500 vì không tìm thấy file.

    @Bean
    public SpringTemplateEngine templateEngine() {
        SpringTemplateEngine engine = new SpringTemplateEngine();
        engine.setTemplateResolver(templateResolver());
        engine.setEnableSpringELCompiler(true);
        return engine;
    }

    @Bean
    public ViewResolver viewResolver() {
        ThymeleafViewResolver viewResolver = new ThymeleafViewResolver();
        viewResolver.setTemplateEngine(templateEngine());
        viewResolver.setCharacterEncoding("UTF-8");
        return viewResolver;
    }


}
