package co.istad.reaksmey.ecommerce.features.fileupload;

import co.istad.reaksmey.ecommerce.features.fileupload.dto.FileResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @DeleteMapping("{name}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteByName(@PathVariable String name){
        fileService.deleteByName(name);
    }

    @GetMapping
    public Page<FileResponse> findAllFiles(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "25") int pageSize)
    {
        return fileService.findAllFiles(pageNumber, pageSize);
    }

    @GetMapping("{name}")
    public FileResponse findByName(@PathVariable String name){
        return fileService.findByName(name);
    }

    @PostMapping
    public FileResponse upload(
            @RequestPart MultipartFile file){
        return fileService.upload(file);
    }

    @PostMapping("/multiple")
    public List<FileResponse> uploadMultiple(
            @RequestParam(value = "files", required = false) List<MultipartFile> files,
            @RequestParam(value = "file", required = false) List<MultipartFile> file
    ) {
        List<MultipartFile> targetFiles = (files != null && !files.isEmpty()) ? files : file;
        if (targetFiles == null || targetFiles.isEmpty()) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST, "Please provide files with key 'file' or 'files'");
        }
        return fileService.uploadMultiple(targetFiles);
    }

}
