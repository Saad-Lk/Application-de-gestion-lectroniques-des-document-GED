package com.apps.archive.Service;

import java.io.IOException;
import java.sql.Date;
import java.util.Optional;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.apps.archive.model.Folder;
import com.apps.archive.model.document;
import com.apps.archive.repository.DocumentRepository;
import com.apps.archive.repository.FolderRepository;
import com.apps.archive.util.DocumentUtil;

@Service
public class documentService {

    @Autowired
    DocumentRepository documentRepository;
    @Autowired
    FolderRepository folderRepository;


    public  void AjouterDocument(MultipartFile file , String description , Date date, Long iddoc   ) throws IOException{
        document document =new document();
        document.setName(file.getOriginalFilename());
        document.setDescription(description);
        document.setDate(date);
        document.setIddoc(iddoc);
        document.setDocumentdata(DocumentUtil.compressImage(file.getBytes()));
        document.setType(file.getContentType());
        documentRepository.save(document);
    }
    public void deletocument(Long id){
       documentRepository.deleteById(id);
    }

    public void updatedocument(String description , Date date  , Long id){

      document doc = new document();
    doc = documentRepository.findById(id).get();
    doc.setDate(date);
    doc.setDescription(description);
    documentRepository.save(doc);

    }
      public List<document> getAlldocument(){
        List<document> docs = new ArrayList<>();
        docs = documentRepository.findAll();
        return docs;
      }

     public byte[] download_document( Long id ){
       Optional<document> doc = documentRepository.findById(id);
       byte[] documents=DocumentUtil.decompressImage(doc.get().getDocumentdata());
       return documents;

     }
     public void addDocumentTofolder(MultipartFile file , String description , Date date, Long iddoc, Long idfolder ) throws IOException{
          Folder folder = folderRepository.findById(idfolder).get();
          document document =new document();
          document.setName(file.getOriginalFilename());
          document.setDescription(description);
          document.setDate(date);
          document.setIddoc(iddoc);
          document.setDocumentdata(DocumentUtil.compressImage(file.getBytes()));
          document.setType(file.getContentType());
          document.setFolder(folder);
          documentRepository.save(document);
     }
       public List<document> getdocumentFolder(Long id){
           List<document> documents = new ArrayList<>();
           documents = documentRepository.findByFolderIdfolder(id);
           return documents;
       }
       
    
}
