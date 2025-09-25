import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ProcessBuild
{
    public static void main(String[] args)
    {
        // Try-Catch para capturar algun proceso que falle
        try
        {
            // declaramos el ProcessBuilder
            ProcessBuilder builder;

            // Variables y condicion para saber que S.O es
            String SO = System.getProperty("os.name").toLowerCase();
            String comando;
            if (SO.contains("win")) // si es windows
            {
                builder = new ProcessBuilder("cmd", "/c", "dir");
            } else {
                builder = new ProcessBuilder("ls", "-la");
            }

            Process proceso = builder.start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
            String linea;

            while((linea = reader.readLine()) != null)
            {
                System.out.println(linea);
            }

            int codigoSalida = proceso.waitFor();
            System.out.println("El proceso fue ejecutado: " +codigoSalida);
        } catch (IOException ex)
        {
            ex.printStackTrace();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
