package it.andreanicola.formioproxy.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UploadResponse {

    private String url;
    private String name;
    private long size;

}
