package minio_client;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

import io.minio.DownloadObjectArgs;
import io.minio.GetObjectArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.errors.ErrorResponseException;
import io.minio.errors.InsufficientDataException;
import io.minio.errors.InternalException;
import io.minio.errors.InvalidResponseException;
import io.minio.errors.ServerException;
import io.minio.errors.XmlParserException;

public class Cliente_minio {
    
    public static String  formatos ="formatosdocumento";
    private MinioClient minioClient;
    private String accessKeyID=System.getenv("accessKeyID");
    private String secretAccessKey=System.getenv("secretAccessKey");

    public Cliente_minio (){
       // String endpoint=System.getenv("endpoint");
        this. minioClient =
        MinioClient.builder()
            .endpoint("localhost",9000,false)
            .credentials(accessKeyID, secretAccessKey)
            .build();
    }
    public  byte[] Get_data(String formato  ) throws Exception  {
    try (InputStream stream = minioClient.getObject(
            GetObjectArgs.builder()
            .bucket(Cliente_minio.formatos)
            .object(formato)
            .build())) {
           return stream.readAllBytes();
        }  catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Error en la lectura de archivos");
        } 
       //commons-logging.jar
        
    }
    public  byte[] Get_data_bucket(String formato,String bucket  ) throws Exception  {
        try (InputStream stream = minioClient.getObject(
                GetObjectArgs.builder()
                .bucket( bucket)
                .object(formato)
                .build())) {
               return stream.readAllBytes();
            }  catch (Exception e) {
                e.printStackTrace();
                throw new Exception("Error en la lectura de archivos");
            } 
           //commons-logging.jar
            
        }
   
    public void Put_data(InputStream in, String bucket,String Nombre) throws Exception{
   
     try {
        minioClient.putObject(
            PutObjectArgs.builder().
            bucket(bucket).
            object(Nombre).
            stream( in, -1, 10485760).
            contentType("application/pdf")
                .build());
     } catch (Exception e) {
        // TODO: handle exception
        e.printStackTrace();
         throw new Exception("Error en la subida de archivos");
     }
        
    }

}
   
