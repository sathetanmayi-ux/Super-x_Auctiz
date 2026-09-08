package com.core2web.controller;

import java.io.File;
import java.util.Map;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.core2web.config.CloudinaryConfig;

public class ImageUploadController {
    public String imageUpload(File file){
        
        Cloudinary cloudinary = CloudinaryConfig.getCloudinary();
        try{
            Map<String, Object> result = cloudinary.uploader().upload(file, ObjectUtils.asMap("resource_type","image"));
            String url = String.valueOf(result.get("secure_url"));
            return url;
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return null;
    }
     public String documentUpload(File file) {

        if (file == null || !file.exists()) {
            return null;
        }

        Cloudinary cloudinary =
                CloudinaryConfig.getCloudinary();

        try {

            Map<String, Object> result =
                    cloudinary.uploader().upload(
                            file,
                            ObjectUtils.asMap(
                                    "resource_type", "auto",
                                    "folder", "auctiz/dealer-documents"
                            )
                    );

            return String.valueOf(
                    result.get("secure_url")
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}
    

