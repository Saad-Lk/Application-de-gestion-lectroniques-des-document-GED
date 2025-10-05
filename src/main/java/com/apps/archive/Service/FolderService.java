package com.apps.archive.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.apps.archive.model.Folder;
import com.apps.archive.repository.FolderRepository;

@Service
public class FolderService {
    @Autowired 
    FolderRepository folderRepository;
    @Autowired
    documentService documentService;
    public void AjouterFolder(Long id , String name ){
        Folder folder = new Folder();
        folder.setIdfolder(id);
        folder.setName(name);
        folderRepository.save(folder);
    }
    public void deletefolder(Long id){
        folderRepository.deleteById(id);
    }
    public void updateFolder(String name , Long id ){
        Folder folder = new Folder();
       folder =  folderRepository.findById(id).get();
       folder.setName(name);
       folderRepository.save(folder);
}
       public List<Folder> getAllFolders(){
       return folderRepository.findAll();
   }
    public Folder getFolder(Long id){
        return folderRepository.findById(id).get();
    }
    public boolean exist(Long id){
       return folderRepository.existsById(id);
    }
    public void deletAll(){
        folderRepository.deleteAll();

    }

}
