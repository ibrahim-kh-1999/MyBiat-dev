package tn.mybiat.storage;

import io.minio.*;
import io.minio.errors.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.io.InputStream;
import io.minio.http.Method;

@Service
public class StorageService {
  private final MinioClient client;
  private final String bucket;

  public StorageService(
      @Value("${mybiat.s3.endpoint}") String endpoint,
      @Value("${mybiat.s3.accessKey}") String accessKey,
      @Value("${mybiat.s3.secretKey}") String secretKey,
      @Value("${mybiat.s3.bucket}") String bucket,
      @Value("${mybiat.s3.pathStyle}") boolean pathStyle
  ) {
    this.client = MinioClient.builder()
      .endpoint(endpoint)
      .credentials(accessKey, secretKey)
      .build();
    this.bucket = bucket;
  }

  public void put(String objectKey, InputStream stream, long size, String contentType) throws Exception {
    ensureBucket();
    client.putObject(
      PutObjectArgs.builder()
        .bucket(bucket)
        .object(objectKey)
        .stream(stream, size, -1)
        .contentType(contentType)
        .build());
  }

  public String presignedGet(String objectKey) throws Exception {
    return client.getPresignedObjectUrl(
      GetPresignedObjectUrlArgs.builder().method(Method.GET).bucket(bucket).object(objectKey).build()
    );
  }

  private void ensureBucket() throws Exception {
    boolean exists = client.bucketExists(BucketExistsArgs.builder().bucket(bucket).build());
    if (!exists) client.makeBucket(MakeBucketArgs.builder().bucket(bucket).build());
  }
}
