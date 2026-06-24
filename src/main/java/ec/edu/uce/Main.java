package ec.edu.uce;

import ec.edu.uce.application.service.CuentaBancariaService;
import ec.edu.uce.application.service.TransferenciaService;
import ec.edu.uce.domain.model.CuentaBancaria;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private CuentaBancariaService cuentaService;

        @Inject
        private TransferenciaService transferenciaService;

        @Override
        public int run(String... args) {
            System.out.println("----Iniciando Sistema Bancario----");

            CuentaBancaria cuenta1 = new CuentaBancaria();
            cuenta1.setNumeroCuenta("111111");
            cuenta1.setSaldo(500.0);
            this.cuentaService.crearCuenta(cuenta1);

            CuentaBancaria cuenta2 = new CuentaBancaria();
            cuenta2.setNumeroCuenta("222222");
            cuenta2.setSaldo(100.0);
            this.cuentaService.crearCuenta(cuenta2);

            this.transferenciaService.realizarTransferencia(cuenta1.getNumeroCuenta(), cuenta2.getNumeroCuenta(),  150.0); 

            System.out.println("Saldo cuenta 1: " + cuenta1.getSaldo()); 
            System.out.println("Saldo cuenta 2: " + cuenta2.getSaldo()); 

            return 0;
        }
    }
}
