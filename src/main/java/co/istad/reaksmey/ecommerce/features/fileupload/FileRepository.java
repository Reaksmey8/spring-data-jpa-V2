package co.istad.reaksmey.ecommerce.features.fileupload;

import co.istad.reaksmey.ecommerce.features.fileupload.dto.FileResponse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FileRepository extends
        JpaRepository<FileUpload, Integer> {

    Optional<FileUpload> findByName(String name);


}
