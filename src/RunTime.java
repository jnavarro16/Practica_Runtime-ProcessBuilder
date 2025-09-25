import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class RunTime
{
    public static void main(String[] args)
    {
        // Try-catch para capturar si falla algun proceso
        try
        {
            // Instanciamos Runtime
            Runtime runtime = Runtime.getRuntime();

            // Variables y condicion para saber que S.O es
            String SO = System.getProperty("os.name").toLowerCase();
            String comando;
            if (SO.contains("win")) // si es windows
            {
                comando = "cmd /c dir";
            } else {
                comando = "ls -la";
            }

            // obtenemos la salida del proceso Runtime
            Process proceso = runtime.exec("ls");
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(proceso.getInputStream()));
            String linea;
            while ((linea = reader.readLine()) != null)
            {
                System.out.print(linea);
            }

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}