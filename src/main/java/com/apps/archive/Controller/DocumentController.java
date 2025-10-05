package com.apps.archive.Controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.FileCopyUtils;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.apps.archive.Service.documentService;
import com.apps.archive.model.document;
import com.apps.archive.repository.DocumentRepository;

@Controller
@RequestMapping("/archive/document")
@Transactional
public class DocumentController {

       @Autowired
       documentService documentService;
       @Autowired
       DocumentRepository documentRepository;
    @GetMapping("")
    public String document(Model model ){
        List<document> docs ;
        docs = documentRepository.findByFolderIsNull();
        model.addAttribute("docs", docs);
      return "archive/document.html";
    }

    @PostMapping("/ajouterdocument")
    public String add_docment(@RequestParam("file") MultipartFile file ,
                              @RequestParam("des") String description,
                              @RequestParam("idoc") Long iddoc,
                              @RequestParam("date") Date date,HttpSession session ) throws IOException{
    if(documentRepository.existsById(iddoc)){
      session.setAttribute("er1", "Document Deja exist avec Id donné");
      return "redirect:"; 
   }else{
        documentService.AjouterDocument(file, description, date, iddoc);
         return "redirect:";     
      }
            
    }
    @GetMapping("/deletedocument/{id}")
     public String deletedocument(@PathVariable("id") Long id){
        documentService.deletocument(id);
        return "redirect:/archive/document";      
     }
     @PostMapping("/updatedocument/{id}")
     public String updatedocument(@RequestParam("desc") String description , @RequestParam("date") Date date , @PathVariable("id") Long id ){
        documentService.updatedocument(description, date,id);
        System.out.println(id);
        return "redirect:/archive/document";
     }
     @GetMapping("/updatedocument/{id}")
     public String upd(@PathVariable("id") Long id, Model model){
      document doc = documentRepository.findById(id).get();
      model.addAttribute("doc", doc);
      return "archive/update.html";
     }
     @GetMapping("/download/{id}")
     public ResponseEntity<byte[]>  downlaod(@PathVariable("id") Long id ,Model model, HttpServletResponse response) throws IOException{
      /*response.setContentType("application/octet-stream");
      ServletOutputStream outputStream = response.getOutputStream();
      outputStream.write(documentService.download_document(id));
      outputStream.close();*/
      //document doc = new document();
      Optional<document>  doc= documentRepository.findById(id);
       if (doc.isPresent()) {
         document document  = doc.get();
         return ResponseEntity.ok()
                 .contentType(MediaType.parseMediaType(document.getType()))
                 .body(documentService.download_document(id));
     } else {
         return ResponseEntity.notFound().build();
     }
    
     }
     @GetMapping("/downloadDoc/{id}")
     public void downloaddoc(@PathVariable("id") Long id , HttpServletResponse response ) throws IOException{
      Optional<document> doc = documentRepository.findById(id);
      if(doc.isPresent()){
         document document = doc.get();
         response.setContentType(document.getType());
         response.setContentLength(documentService.download_document(id).length);
         response.setHeader("Content-Disposition", "attachment; filename=\"" + document.getName() + "\"");
         FileCopyUtils.copy(documentService.download_document(id), response.getOutputStream());
      }else{
         response.setStatus(HttpStatus.NOT_FOUND.value());
      }

     }
     @GetMapping("/deletAll")  
       public String deletAll(){
         documentRepository.deleteByFolderIsNull();
         return  "redirect:/archive/document";
       }





    
}
