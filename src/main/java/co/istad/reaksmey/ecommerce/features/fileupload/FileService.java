package co.istad.reaksmey.ecommerce.features.fileupload;

import co.istad.reaksmey.ecommerce.features.fileupload.dto.FileResponse;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileService {

    Page<FileResponse> findAllFiles(int pageNumber, int pageSize);

    FileResponse findByName(String name);

    FileResponse upload(MultipartFile file);

    List<FileResponse> uploadMultiple(List<MultipartFile> files);

    void deleteByName(String name);

}
