package ec.udla.superstore;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.time.Duration;

@SpringBootApplication
@EnableCaching
public class SuperstoreApplication {
    public static void main(String[] args) {
        SpringApplication.run(SuperstoreApplication.class, args);
    }

    // CORS para desarrollo
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**")
                        .allowedOrigins("http://localhost:5173","http://127.0.0.1:5500","http://localhost:5500")
                        .allowedMethods("GET","POST","PUT","DELETE","OPTIONS");
            }
        };
    }

    // CacheManager explícito (a prueba de balas)
    @Bean
    public CacheManager cacheManager() {
        CaffeineCacheManager cm = new CaffeineCacheManager("products","jokes");
        cm.setCaffeine(Caffeine.newBuilder()
                .maximumSize(1000)
                .expireAfterWrite(Duration.ofSeconds(60))
                .expireAfterAccess(Duration.ofSeconds(30)));
        return cm;
    }
}
