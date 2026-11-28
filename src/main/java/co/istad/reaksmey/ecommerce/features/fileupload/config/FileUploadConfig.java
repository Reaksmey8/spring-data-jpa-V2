package co.istad.reaksmey.ecommerce.features.fileupload.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class FileUploadConfig implements WebMvcConfigurer {

    @Value("${file-upload.server-path}")
    private String serverPath;

    @Value("${file-upload.client-path}")
    private String clientPath;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Ensure the path ends with a trailing slash
        String location = serverPath.endsWith("/") ? serverPath : serverPath + "/";

        // Maps /file/** to C:/Users/Reaksmey/Pictures/fileupload/
        registry.addResourceHandler(clientPath + "/**")
                .addResourceLocations("file:" + location);
    }
}
