package com.speedracer_backend.config;

import com.speedracer_backend.model.Veiculo;
import com.speedracer_backend.repository.VeiculoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(VeiculoRepository repository) {

        return args -> {

            if (repository.count() == 0) {

                Veiculo v1 = new Veiculo();
                v1.setMarca("Toyota");
                v1.setModelo("Corolla");
                v1.setAno(2024);
                v1.setCor("Prata");
                v1.setCombustivel("Flex");
                v1.setPreco(145000.00);
                v1.setQuilometragem(0);
                v1.setImagem("https://images.unsplash.com/photo-1621007947382-bb3c3994e3fb");
                v1.setDisponivel(true);
                v1.setCambio("Automático");
                v1.setPortas(4);
                v1.setCategoria("Sedan");

                Veiculo v2 = new Veiculo();
                v2.setMarca("Honda");
                v2.setModelo("Civic");
                v2.setAno(2025);
                v2.setCor("Preto");
                v2.setCombustivel("Flex");
                v2.setPreco(165000.00);
                v2.setQuilometragem(0);
                v2.setImagem("https://images.unsplash.com/photo-1494976388531-d1058494cdd8");
                v2.setDisponivel(true);
                v2.setCambio("Automático");
                v2.setPortas(4);
                v2.setCategoria("Sedan");

                Veiculo v3 = new Veiculo();
                v3.setMarca("Hyundai");
                v3.setModelo("HB20");
                v3.setAno(2024);
                v3.setCor("Branco");
                v3.setCombustivel("Flex");
                v3.setPreco(89000.00);
                v3.setQuilometragem(0);
                v3.setImagem("https://images.unsplash.com/photo-1503376780353-7e6692767b70");
                v3.setDisponivel(true);
                v3.setCambio("Manual");
                v3.setPortas(4);
                v3.setCategoria("Hatch");

                Veiculo v4 = new Veiculo();
                v4.setMarca("Jeep");
                v4.setModelo("Compass");
                v4.setAno(2025);
                v4.setCor("Cinza");
                v4.setCombustivel("Flex");
                v4.setPreco(198000.00);
                v4.setQuilometragem(0);
                v4.setImagem("https://images.unsplash.com/photo-1511919884226-fd3cad34687c");
                v4.setDisponivel(true);
                v4.setCambio("Automático");
                v4.setPortas(4);
                v4.setCategoria("SUV");

                Veiculo v5 = new Veiculo();
                v5.setMarca("Chevrolet");
                v5.setModelo("Onix");
                v5.setAno(2024);
                v5.setCor("Vermelho");
                v5.setCombustivel("Flex");
                v5.setPreco(82000.00);
                v5.setQuilometragem(0);
                v5.setImagem("https://images.unsplash.com/photo-1553440569-bcc63803a83d");
                v5.setDisponivel(true);
                v5.setCambio("Manual");
                v5.setPortas(4);
                v5.setCategoria("Hatch");

                repository.save(v1);
                repository.save(v2);
                repository.save(v3);
                repository.save(v4);
                repository.save(v5);

                System.out.println("=====================================");
                System.out.println("Veículos iniciais cadastrados!");
                System.out.println("=====================================");
            }
        };
    }
}