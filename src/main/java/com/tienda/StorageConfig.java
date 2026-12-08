package com.tienda;
import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.storage.Storage;
import com.google.cloud.storage.StorageOptions;
import java.io.FileInputStream;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
@ConditionalOnProperty(name="firebase.enabled", havingValue="true")
public class StorageConfig {
    @Bean
    public Storage storage(@Value("${firebase.credentials.file}") String ruta) throws IOException {
        if (ruta == null || ruta.isBlank()) throw new IOException("Configure FIREBASE_CREDENTIALS_FILE con una ruta externa al proyecto");
        try (FileInputStream in = new FileInputStream(ruta)) {
            GoogleCredentials credenciales = GoogleCredentials.fromStream(in);
            return StorageOptions.newBuilder().setCredentials(credenciales).build().getService();
        }
    }
}