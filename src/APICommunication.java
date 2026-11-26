import com.sun.net.httpserver.HttpServer;
import handlers.VacaHandler;

import java.io.IOException;
import java.net.InetSocketAddress;

public class APICommunication {
    protected HttpServer httpServer;

    public APICommunication() throws IOException {
        this.httpServer = HttpServer.create(new InetSocketAddress(8000), 0);

        this.httpServer.createContext("/api/vacas", new VacaHandler());
    }

    public void iniciar() {
        this.httpServer.start();
    }
}
