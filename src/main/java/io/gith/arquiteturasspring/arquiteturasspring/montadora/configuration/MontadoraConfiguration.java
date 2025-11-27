package io.gith.arquiteturasspring.arquiteturasspring.montadora.configuration;

import io.gith.arquiteturasspring.arquiteturasspring.montadora.Motor;
import io.gith.arquiteturasspring.arquiteturasspring.montadora.TipoMotor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MontadoraConfiguration {

    @Bean
    public Motor motor(){
        var motor = new Motor();
        motor.setCavalos(120);
        motor.setCilindros(4);
        motor.setModelo("X-PRO-O");
        motor.setLitragem(2.0);
        motor.setTipo(TipoMotor.ASPIRADO);
        return motor;
    }

}
