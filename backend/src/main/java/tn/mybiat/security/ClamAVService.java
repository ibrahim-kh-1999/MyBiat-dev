package tn.mybiat.security;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ClamAVService {
  @Value("${clamav.host:localhost}")
  private final String host;

  @Value("${clamav.port:3310}")
  private final int port;

  public ClamAVService(@Value("${mybiat.clamav.host}") String host, @Value("${mybiat.clamav.port}") int port) {
    this.host = host;
    this.port = port;
  }

  // protocole INSTREAM (chunked)
  public boolean isClean(InputStream data) throws Exception {
    try (Socket socket = new Socket(host, port)) {
      socket.setSoTimeout(120_000);
      OutputStream os = socket.getOutputStream();
      os.write("zINSTREAM\0".getBytes());  // 'z' pour disable scan size limit (si activé)
      os.flush();

      byte[] buf = new byte[8192];
      int read;
      while ((read = data.read(buf)) >= 0) {
        byte[] size = new byte[] {
                (byte)(read >> 24), (byte)(read >> 16), (byte)(read >> 8), (byte)read
        };
        os.write(size);
        os.write(buf, 0, read);
      }
      os.write(new byte[]{0,0,0,0});
      os.flush();

      StringBuilder resp = new StringBuilder();
      int ch;
      InputStream is = socket.getInputStream();
      while ((ch = is.read()) != -1) resp.append((char) ch);

      String s = resp.toString();
      return s.contains("OK");
    }
  }


}
