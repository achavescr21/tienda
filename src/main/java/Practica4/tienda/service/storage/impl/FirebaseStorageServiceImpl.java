package Practica4.tienda.service.storage.impl;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.StorageClient;
import Practica4.tienda.service.storage.FirebaseStorageService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import java.io.InputStream;
import java.util.UUID;
@Service
@ConditionalOnProperty(name = "app.firebase.enable", havingValue = "true", matchIfMissing = false)
public class FirebaseStorageServiceImpl implements FirebaseStorageService {
    @Value("${app.firebase.credentials}")
    private String credPath;
    @Value("${app.firebase.bucket}")
    private String bucketName;
    private boolean initialized = false;
    @PostConstruct
    public void init() {
        try {
            if (!initialized) {
                if (credPath == null || credPath.isBlank()) {
                    throw new IllegalStateException("Propiedad app.firebase.credentials vacía");
                }
                if (bucketName == null || bucketName.isBlank()) {
                    throw new IllegalStateException("Propiedad app.firebase.bucket vacía");
                }
                InputStream serviceAccount = getClass().getResourceAsStream(credPath);
                if (serviceAccount == null) {
                    throw new IllegalStateException("No se encontró el archivo de credenciales en " + credPath);
                }
                FirebaseOptions options = FirebaseOptions.builder()
                        .setCredentials(GoogleCredentials.fromStream(serviceAccount))
                        .setStorageBucket(bucketName)
                        .build();
                FirebaseApp.initializeApp(options);
                initialized = true;
            }
        } catch (Exception e) {
            throw new RuntimeException("Error iniciando Firebase: " + e.getMessage(), e);
        }
    }
    @Override
    public String cargaImagen(MultipartFile archivo, String carpeta, String nombre) throws Exception {
        String ext = StringUtils.getFilenameExtension(archivo.getOriginalFilename());
        String fileName = (nombre != null ? nombre : UUID.randomUUID().toString()) + (ext != null ? "." + ext : "");
        String path = (carpeta != null && !carpeta.isBlank()) ? carpeta + "/" + fileName : fileName;
        StorageClient.getInstance()
                .bucket()
                .create(path, archivo.getBytes(), archivo.getContentType());
        return "https://storage.googleapis.com/" + bucketName + "/" + path;
    }
}
