package com.core2web.config;

import java.util.HashMap;
import java.util.Map;

import com.cloudinary.Cloudinary;

public class CloudinaryConfig {
    public static Cloudinary cloudinary;
    public static Cloudinary getCloudinary(){
        if(cloudinary==null){
            Map<String,Object> config = new HashMap<>();
            config.put("cloud_name", "jvnxii5w");
            config.put("api_key","284857578499794");
            config.put("api_secret","QMggm4Tl432MxKty5N46UU3CfdE");
            config.put("secure", true);
            cloudinary = new Cloudinary(config);
        }
        return cloudinary;
    }
}
