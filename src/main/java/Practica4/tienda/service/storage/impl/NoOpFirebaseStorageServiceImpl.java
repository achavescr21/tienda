package Practica4.tienda.service.storage.impl;

import Practica4.tienda.service.storage.FirebaseStorageService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
@Service
@Primary
@ConditionalOnProperty(name = "app.firebase.enable", havingValue = "false", matchIfMissing = true)
public class NoOpFirebaseStorageServiceImpl implements FirebaseStorageService {
    @Override
    public String cargaImagen(MultipartFile archivo, String carpeta, String nombre) throws Exception {
        return null;
    }
}
