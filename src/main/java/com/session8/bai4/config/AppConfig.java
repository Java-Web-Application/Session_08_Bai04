package com.session8.bai4.config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;
import org.thymeleaf.templatemode.TemplateMode;

@Configuration
@EnableWebMvc
@ComponentScan("com.session8.bai4")
public class AppConfig implements WebMvcConfigurer, ApplicationContextAware {

    private ApplicationContext applicationContext;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @Bean
    public SpringResourceTemplateResolver templateResolver() {
        SpringResourceTemplateResolver templateResolver = new SpringResourceTemplateResolver();
        templateResolver.setApplicationContext(this.applicationContext);
        templateResolver.setPrefix("/WEB-INF/templates/");
        templateResolver.setSuffix(".html");
        templateResolver.setTemplateMode(TemplateMode.HTML);
        templateResolver.setCharacterEncoding("UTF-8");
        templateResolver.setCacheable(false);
        return templateResolver;
    }

    @Bean
    public SpringTemplateEngine templateEngine() {
        SpringTemplateEngine templateEngine = new SpringTemplateEngine();
        templateEngine.setTemplateResolver(templateResolver());
        templateEngine.setEnableSpringELCompiler(true);
        return templateEngine;
    }

    @Bean
    public ThymeleafViewResolver viewResolver() {
        ThymeleafViewResolver viewResolver = new ThymeleafViewResolver();
        viewResolver.setTemplateEngine(templateEngine());
        viewResolver.setCharacterEncoding("UTF-8");
        return viewResolver;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/static/**")
                .addResourceLocations("/static/");
    }
}

// Phần 1: Báo cáo phân tích và Đề xuất giải pháp1. Xác định Input/Output (I/O)Input: Một đối tượng RegisterDto chứa các thông tin đăng ký: username, password, và confirmPassword.Xử lý (Validation): Kiểm tra xem giá trị của password và confirmPassword có trùng khớp hoàn toàn hay không.Output (Hợp lệ): Dữ liệu được chấp nhận, hệ thống tiếp tục xử lý đăng ký tài khoản.Output (Không hợp lệ): Trả về mã lỗi và thông báo "Mật khẩu xác nhận không khớp".2. Đề xuất giải pháp kỹ thuậtGiải pháp 1: Xử lý thủ công (Manual Check): Sử dụng câu lệnh if-else ngay trong Controller hoặc Service để so sánh hai chuỗi.Giải pháp 2: Custom Class-Level Annotation: Tạo một Annotation tùy chỉnh (ví dụ @PasswordMatch) gắn lên cấp độ lớp (Class-level) của DTO. Validator sẽ nhận vào toàn bộ đối tượng DTO để thực hiện so sánh.Phần 2: So sánh và Lựa chọnDưới đây là bảng so sánh chi tiết để đưa ra lựa chọn tối ưu cho hệ thống:Tiêu chíGiải pháp 1 (Thủ công)Giải pháp 2 (Class-Level Annotation)Boilerplate CodeNhiều (phải lặp lại logic ở mọi nơi có form đổi/đặt mật khẩu)Ít (chỉ cần khai báo Annotation một lần và tái sử dụng)Khả năng tái sử dụngThấpRất caoSeparation of ConcernsVi phạm (Controller phải gánh thêm logic nghiệp vụ)Đảm bảo (Tách biệt hoàn toàn logic kiểm tra khỏi luồng điều hướng)Bẫy dữ liệu (Null)Dễ gây NullPointerException nếu quên kiểm tra thủ côngĐược xử lý tập trung và an toàn bên trong ValidatorChốt giải pháp: Giải pháp 2 (Class-Level Annotation) là lựa chọn tốt nhất, đảm bảo tính chuyên nghiệp và đúng chuẩn Clean Code cho các dự án lớn.