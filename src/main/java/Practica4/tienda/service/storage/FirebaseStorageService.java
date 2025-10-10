package Practica4.tienda.service.storage;

import org.springframework.web.multipart.MultipartFile;

public interface FirebaseStorageService {
    String cargaImagen(MultipartFile archivo, String carpeta, String nombre) throws Exception;
}
