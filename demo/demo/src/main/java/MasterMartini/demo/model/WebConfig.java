package MasterMartini.demo.model;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import java.nio.file.Path;
import java.nio.file.Files;



@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        Path carpeta = Path.of("demo/demo/uploads/recetas").toAbsolutePath();
        System.out.println("Ruta de imágenes: " + carpeta);
        System.out.println("Carpeta existe: " + Files.exists(carpeta));

        registry.addResourceHandler("/imagenes/**")
                .addResourceLocations(carpeta.toUri().toString());
    }
}
