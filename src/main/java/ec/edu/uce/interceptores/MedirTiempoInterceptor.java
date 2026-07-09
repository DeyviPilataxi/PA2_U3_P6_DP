package ec.edu.uce.interceptores;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

//@MedirTiempo
@Interceptor
public class MedirTiempoInterceptor {

    @AroundInvoke

    public Object medir(InvocationContext context) throws Exception {

        String nombreMetodo = context.getMethod().getName();

        long inicio = System.currentTimeMillis();
        System.out.println("iniciando metodo  " + nombreMetodo);

        Object resultado = context.proceed();

        long fin = System.currentTimeMillis();

        long tiempoTranscurrido = fin - inicio;

        System.out
                .println("tienpo transcurrido :" + tiempoTranscurrido + " ms" + " Nombre del metodo: " + nombreMetodo);

        return resultado;
    }

}
