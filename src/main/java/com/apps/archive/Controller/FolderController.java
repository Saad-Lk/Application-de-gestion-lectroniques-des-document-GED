package com.apps.archive.Controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.apps.archive.Service.FolderService;
import com.apps.archive.Service.documentService;
import com.apps.archive.model.Folder;
import com.apps.archive.model.document;
import com.apps.archive.repository.DocumentRepository;

@Controller
@RequestMapping("/archive/dossier")
public class FolderController {
    @Autowired
    FolderService folderService;
    @Autowired
    documentService documentService;
    @Autowired
    DocumentRepository documentRepository;


    @GetMapping("")
    public String Folders(Model model){
        List<Folder> folders;
        folders = folderService.getAllFolders();
        model.addAttribute("folds", folders);
        return "archive/folderlist.html";
    }


    @PostMapping("/ajouterdossier")
   public String addfolder(@RequestParam("idfolder") long id , @RequestParam("name") String name,HttpSession session){
    if (folderService.exist(id)) {
      session.setAttribute("er2", "Dossier Deja exist avec Id donné");
      return "redirect:";
    } else {
      folderService.AjouterFolder(id, name);
      return "redirect:";

    }
       
   }


   @PostMapping("/addDocumentToFolder")
     public String add(@RequestParam("file") MultipartFile file ,
     @RequestParam("des") String description,
     @RequestParam("idoc") Long iddoc,
     @RequestParam("date") Date date , @RequestParam("idfolder") Long id,HttpSession session) throws IOException{
if (documentRepository.existsById(iddoc)) {
  session.setAttribute("er3", "Document Deja existé avec Id donné");
  return "redirect:/archive/dossier/documentlist/"+id; 
} else {
  documentService.addDocumentTofolder(file, description, date, iddoc, id);
  return "redirect:/archive/dossier/documentlist/"+id;
}
      
     }
     

   @GetMapping("/documentlist/{id}")
   public String folderdocumentlist(@PathVariable("id") long id,Model model){
    List<document> docs  = documentService.getdocumentFolder(id);
    model.addAttribute("docsFolder", docs);
    model.addAttribute("idfolder", id);
    return "archive/documentfolderlist.html";       
   }


    @GetMapping("deletefolder/{id}")
     public String deletefolder(@PathVariable("id") Long id ){
      folderService.deletefolder(id);
      return"redirect:/archive/dossier/";
     }


     @PostMapping("/updatedocument/{id}")
     public String updatedocument(@RequestParam("desc") String description , @RequestParam("date") Date date , @PathVariable("id") Long id,@RequestParam("idf") Long idf ){
        documentService.updatedocument(description, date,id);
        return "redirect:/archive/dossier/documentlist/"+idf;
     }

     @GetMapping("/deletedoc/{id}/of/{idf}")
     public String deletedoc(@PathVariable("id") Long id,@PathVariable("idf") Long idf){
      documentService.deletocument(id);
      return "redirect:/archive/dossier/documentlist/"+idf;
     }



     @GetMapping("/updatedocument/{id}/of/{idf}")
     public String upd(@PathVariable("id") Long id, Model model,@PathVariable("idf") Long idf){
      document docs = documentRepository.findById(id).get();
      model.addAttribute("docs", docs);
      model.addAttribute("idf",idf);
      return "archive/updocdoss.html";
     }

     @GetMapping("/update/{idf}")
     public String updf(@PathVariable("idf") Long idf,Model model){
      Folder fold  = folderService.getFolder(idf);
      model.addAttribute("fold", fold);
      return "archive/updatefolder.html";
     }

    @PostMapping("/updatefolder/")
    public String updateFolder(@RequestParam("name") String name , @RequestParam("id") long id){
      folderService.updateFolder(name, id);
      return "redirect:/archive/dossier/";
    }
    @GetMapping("/deletall")
    public String deletAllFolder(){
      folderService.deletAll();
      return "redirect:/archive/dossier/";
    }


    
}
