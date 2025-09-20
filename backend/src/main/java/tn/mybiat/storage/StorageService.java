package tn.mybiat.storage;

import io.minio.*;
import io.minio.errors.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;

import io.minio.http.Method;
import org.springframework.web.multipart.MultipartFile;
import tn.mybiat.security.ClamAVService;

@Service
public class StorageService {
  private final MinioClient client;
  private final ClamAVService clam;
  @Value("${s3.bucket}") String bucket;

  public StorageService(
      @Value("${mybiat.s3.endpoint}") String endpoint,
      @Value("${mybiat.s3.accessKey}") String accessKey,
      @Value("${mybiat.s3.secretKey}") String secretKey,
      ClamAVService bucket,
      @Value("${mybiat.s3.pathStyle}") boolean pathStyle
  ) {
    this.client = MinioClient.builder()
      .endpoint(endpoint)
      .credentials(accessKey, secretKey)
      .build();
    this.clam = bucket;
  }

  public void put(String objectKey, MultipartFile file) throws Exception {
    try (InputStream in = file.getInputStream()) {
      if (!clam.isClean(in)) {
        throw new IllegalStateException("Fichier infecté détecté par ClamAV");
      }
    }
    try (InputStream in2 = file.getInputStream()) {
      client.putObject(PutObjectArgs.builder()
              .bucket(bucket)
              .object(objectKey)
              .stream(in2, file.getSize(), -1)
              .contentType(file.getContentType())
              .build());
    }
  }

  public String presignGet(String objectKey, int minutes) throws Exception {
    return client.getPresignedObjectUrl(GetPresignedObjectUrlArgs.builder()
            .bucket(bucket).object(objectKey)
            .method(Method.GET)
            .expiry(minutes, TimeUnit.MINUTES)
            .build());
  }

  public String presignPut(String objectKey, int minutes) throws Exception {
    return client.getPresignedObjectUrl(GetPresignedObjectUrlArgs.builder()
            .bucket(bucket).object(objectKey)
            .method(Method.PUT)
            .expiry(minutes, TimeUnit.MINUTES)
            .build());
  }
}
