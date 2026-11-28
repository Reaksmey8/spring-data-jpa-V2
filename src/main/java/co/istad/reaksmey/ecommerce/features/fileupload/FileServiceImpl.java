package co.istad.reaksmey.ecommerce.features.fileupload;

import co.istad.reaksmey.ecommerce.features.fileupload.dto.FileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileServiceImpl implements FileService {

    private final FileRepository fileRepository;
    private final FileUploadMapper fileUploadMapper;

    // ១. ទាញយក Path ពី application.yaml
    @Value("${file-upload.server-path}")
    private String serverPath;

    @Override
    public void deleteByName(String name) {
        FileUpload fileUpload = fileRepository.findByName(name)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "File name not found"));
        fileRepository.delete(fileUpload);
    }

    ; @Override
    public Page<FileResponse> findAllFiles(int pageNumber, int pageSize) {
        Sort sortById = Sort.by(Sort.Direction.DESC, "id");
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sortById);

        Page<FileUpload> fileUploadPage = fileRepository.findAll(pageable);
        return fileUploadPage.map(fileUploadMapper::mapFileUploadToFileResponse);
    }

    @Override
    public FileResponse findByName(String name) {
        return fileRepository.findByName(name)
                .map(fileUploadMapper::mapFileUploadToFileResponse)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "File with name: " + name + "not found"));
    }

    @Override
    public FileResponse upload(MultipartFile file) {

        // ២. បង្កើតឈ្មោះ File ថ្មីដោយប្រើ UUID ដើម្បីកុំឱ្យជាន់ឈ្មោះគ្នា
        // ឧទាហរណ៍៖ "aa788a33-7b23-419c-9357-e9522ac9a921"
        String fileName = UUID.randomUUID().toString();

        // ៣. កាត់យក Extension (កន្ទុយ) របស់ File ចាស់ (ដូចជា jpg, png)
        // file.getOriginalFilename() -> "my-photo.jpg"
        // រកកន្លែងសញ្ញា "." រួចកាត់យកអក្សរបន្ទាប់សញ្ញាចុច -> ទទួលបាន "jpg"
        String originalName = file.getOriginalFilename();
        String fileExt = originalName.substring(originalName.lastIndexOf(".") + 1);

        // ៤. បង្កើត Path ពេញលេញសម្រាប់ Save file
        // លទ្ធផល: "C:/Users/.../fileupload/aa788a33-xxxx.jpg"
        Path path = Paths.get(String.format("%s%s.%s", serverPath, fileName, fileExt));

        // ៥. ចម្លង (Save) File ពី Client ចូលទៅក្នុង Path លើកុំព្យូទ័រ
        try {
            Files.copy(file.getInputStream(), path);
        } catch (IOException e) {
            throw new RuntimeException("មិនអាចរក្សាទុក File បានទេ: " + e.getMessage());
        }

        FileUpload fileUpload = new FileUpload();
        fileUpload.setName(fileName);
        fileUpload.setExtension(fileExt);
        fileUpload.setMediaType(file.getContentType());
        fileUpload.setSize(file.getSize());

        fileRepository.save(fileUpload);

        return fileUploadMapper.mapFileUploadToFileResponse(fileUpload);
    }

    @Override
    public List<FileResponse> uploadMultiple(List<MultipartFile> files) {
        List<FileResponse> fileResponses = new ArrayList<>();
        for (MultipartFile file : files) {
            fileResponses.add(upload(file));
        }
        return fileResponses;
    }
}