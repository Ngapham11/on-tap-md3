package com.ra.ontap3.service.Imp;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.ra.ontap3.service.UploadFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;
@Service
public class UploadFileService implements UploadFile {
    @Autowired
    private Cloudinary cloudinary;
    @Override
    public String uploadFile(MultipartFile file) {
       String originalFileName= file.getOriginalFilename();
   if (originalFileName==null||originalFileName.isEmpty()){
       return null;
   }
       if(originalFileName.contains(".")){
           originalFileName=originalFileName.substring(0,originalFileName.lastIndexOf("."));
       }
        Map cloudinaryParam= ObjectUtils.asMap("public_id",originalFileName);
       Map cloudinaryResult=null;
       try {
           cloudinaryResult=cloudinary.uploader().upload(file.getBytes(),cloudinaryParam);
       }catch (Exception e){
           return null;
       }
        return cloudinaryResult.get("url").toString();
    }
}
