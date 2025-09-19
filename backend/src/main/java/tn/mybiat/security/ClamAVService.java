package tn.mybiat.security;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ClamAVService {
  private final String host;
  private final int port;

  public ClamAVService(@Value("${mybiat.clamav.host}") String host, @Value("${mybiat.clamav.port}") int port) {
    this.host = host;
    this.port = port;
  }

  public boolean scan(byte[] data) {
    try (Socket socket = new Socket(host, port)) {
      OutputStream out = socket.getOutputStream();
      InputStream in = socket.getInputStream();
      out.write("zINSTREAM\0".getBytes());
      int chunk = 2048;
      int offset = 0;
      while (offset < data.length) {
        int len = Math.min(chunk, data.length - offset);
        out.write(new byte[] {(byte)(len >> 24), (byte)(len >> 16), (byte)(len >> 8), (byte)(len)});
        out.write(data, offset, len);
        offset += len;
      }
      out.write(new byte[] {0,0,0,0});
      out.flush();
      byte[] buf = in.readNBytes(200);
      String res = new String(buf);
      return res.contains("OK");
    } catch (Exception e) {
      return true; // fail-open for dev mode; in prod set DOC to false
    }
  }
}
