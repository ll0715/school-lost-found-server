package com.campus.lostfound.config;
import com.campus.lostfound.util.JwtUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;

@Configuration
public class JwtConfig implements WebMvcConfigurer {
    @Resource
    private JwtUtil jwtUtil;

    @Value("${file.upload-dir:./uploads}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String absolutePath = new File(uploadDir).getAbsolutePath() + File.separator;
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + absolutePath);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new HandlerInterceptor() {
            @Override
            public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
                String token = request.getHeader("token");
                String uri = request.getRequestURI();
                if(uri.contains("/user/login") || uri.contains("/user/register") || uri.contains("/file/upload")){
                    return true;
                }
                if(uri.startsWith("/uploads/")){
                    return true;
                }
                if(token == null || !jwtUtil.verifyToken(token)){
                    response.setStatus(401);
                    response.getWriter().write("{\"code\":401,\"msg\":\"登录失效，请重新登录\"}");
                    return false;
                }
                return true;
            }
        }).addPathPatterns("/**");
    }
}
