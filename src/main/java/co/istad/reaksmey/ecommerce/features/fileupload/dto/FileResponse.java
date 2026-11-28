package co.istad.reaksmey.ecommerce.features.fileupload.dto;

import lombok.Builder;

@Builder
public record FileResponse(

        String name,
        Long size,
        String extension,
        String mediaType,
        String uri

) {
}
