package co.istad.reaksmey.ecommerce.features.fileupload;

import co.istad.reaksmey.ecommerce.features.fileupload.dto.FileResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FileUploadMapper {

    @Value("${file-upload.base-uri}")
    private String baseUri;

    public FileResponse mapFileUploadToFileResponse(FileUpload fileUpload){
        return FileResponse.builder()
                .name(fileUpload.getName())
                .extension(fileUpload.getExtension())
                .mediaType(fileUpload.getMediaType()) // e.g. "image/jpeg"
                .size(fileUpload.getSize())             // ទំហំជា byte
                .uri(baseUri + "/" + fileUpload.getName() + "." + fileUpload.getExtension())
                .build();
    }
}
