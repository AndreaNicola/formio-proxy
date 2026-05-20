package it.andreanicola.formioproxy.controller;

import it.andreanicola.formioproxy.model.UploadResponse;
import it.andreanicola.formioproxy.service.MyStorage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
public class MyController {


    private final MyStorage myStorage;
    @Value("${formio.proxy.host}")
    private String myHost;

    @CrossOrigin(origins = "*")
    @RequestMapping(value = "upload", consumes = "multipart/form-data")
    public UploadResponse handleFileUpload(@RequestParam("file") MultipartFile file) {

        byte[] bytes;

        try {
            bytes = file.getBytes();
        } catch (Exception e) {
            throw new IllegalArgumentException("File could not be read: " + e.getMessage());
        }

        String fileName = file.getOriginalFilename();


        if (fileName == null || fileName.isEmpty()) {
            throw new IllegalArgumentException("File name is empty");
        }


        myStorage.save(fileName, bytes);

        var ur = new UploadResponse();
        ur.setName(fileName);
        ur.setSize(file.getSize());
        ur.setUrl(myHost + "/download/" + fileName);

        return ur;

    }

    @CrossOrigin(origins = "*")
    @GetMapping("/download/{filename:.+}")
    public ResponseEntity<Resource> serveFile(@PathVariable String filename) {

        var data = myStorage.get(filename);
        if (data == null) {
            throw new IllegalArgumentException("File not found: " + filename);
        }

        return ResponseEntity
                .ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .body(new ByteArrayResource(data));


    }

}
