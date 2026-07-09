package ec.edu.uce.interceptores;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Archivo
@Interceptor
public class ArchivoInterceptor {

    @AroundInvoke
    public Object interceptar(InvocationContext context) throws Exception {

        Object resultado = context.proceed();

        try (
                FileWriter fw = new FileWriter("auditoria.txt", true);
                PrintWriter pw = new PrintWriter(fw)) {

            pw.println("=================================");
            pw.println("Fecha: " + LocalDateTime.now());
            pw.println("Metodo: " + context.getMethod().getName());
            pw.println("Argumentos:");

            Object[] argumentos = context.getParameters();

            for (Object arg : argumentos) {
                pw.println(arg);
            }

            pw.println("=================================");
            pw.println();

        } catch (IOException e) {
            e.printStackTrace();
        }

        return resultado;
    }
}
