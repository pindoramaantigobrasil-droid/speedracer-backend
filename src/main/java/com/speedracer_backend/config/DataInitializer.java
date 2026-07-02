package com.speedracer_backend.config;

import com.speedracer_backend.model.Usuario;
import com.speedracer_backend.model.Veiculo;
import com.speedracer_backend.repository.UsuarioRepository;
import com.speedracer_backend.repository.VeiculoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(
            VeiculoRepository repository,
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {

            if (!usuarioRepository.existsByEmail("jean@speedracer.com")) {

    Usuario admin = Usuario.builder()
            .nome("Jean Speed Racer")
            .email("jean@speedracer.com")
            .senha(passwordEncoder.encode("1234"))
            .telefone("(11) 99999-9999")
            .role("ADMIN")
            .build();

    usuarioRepository.save(admin);

    System.out.println("====================================");
    System.out.println("Administrador criado com sucesso.");
    System.out.println("Email: jean@speedracer.com");
    System.out.println("Senha: 1234");
    System.out.println("====================================");
}

            if (repository.count() == 0) {

                Veiculo v1 = new Veiculo();
                v1.setMarca("BMW");
                v1.setModelo("320i");
                v1.setAno(2025);
                v1.setCor("Preto");
                v1.setCombustivel("Gasolina");
                v1.setPreco(349900.00);
                v1.setQuilometragem(0);
                v1.setImagem("https://images.unsplash.com/photo-1621007947382-bb3c3994e3fb");
                v1.setDisponivel(true);
                v1.setCambio("Automático");
                v1.setPortas(4);
                v1.setCategoria("Sedan");
                repository.save(v1);

                Veiculo v2 = new Veiculo();
                v2.setMarca("BMW");
                v2.setModelo("330e");
                v2.setAno(2024);
                v2.setCor("Branco");
                v2.setCombustivel("Híbrido");
                v2.setPreco(389900.00);
                v2.setQuilometragem(0);
                v2.setImagem("https://images.unsplash.com/photo-1494976388531-d1058494cdd8");
                v2.setDisponivel(true);
                v2.setCambio("Automático");
                v2.setPortas(4);
                v2.setCategoria("Sedan");
                repository.save(v2);

                Veiculo v3 = new Veiculo();
                v3.setMarca("BMW");
                v3.setModelo("X1");
                v3.setAno(2025);
                v3.setCor("Cinza");
                v3.setCombustivel("Flex");
                v3.setPreco(329900.00);
                v3.setQuilometragem(0);
                v3.setImagem("https://images.unsplash.com/photo-1503376780353-7e6692767b70");
                v3.setDisponivel(true);
                v3.setCambio("Automático");
                v3.setPortas(4);
                v3.setCategoria("SUV");
                repository.save(v3);

                Veiculo v4 = new Veiculo();
                v4.setMarca("BMW");
                v4.setModelo("X5");
                v4.setAno(2024);
                v4.setCor("Azul");
                v4.setCombustivel("Diesel");
                v4.setPreco(689900.00);
                v4.setQuilometragem(0);
                v4.setImagem("https://images.unsplash.com/photo-1511919884226-fd3cad34687c");
                v4.setDisponivel(true);
                v4.setCambio("Automático");
                v4.setPortas(4);
                v4.setCategoria("SUV");
                repository.save(v4);

                Veiculo v5 = new Veiculo();
                v5.setMarca("Audi");
                v5.setModelo("A3 Sedan");
                v5.setAno(2025);
                v5.setCor("Prata");
                v5.setCombustivel("Gasolina");
                v5.setPreco(309900.00);
                v5.setQuilometragem(0);
                v5.setImagem("https://images.unsplash.com/photo-1553440569-bcc63803a83d");
                v5.setDisponivel(true);
                v5.setCambio("Automático");
                v5.setPortas(4);
                v5.setCategoria("Sedan");
                repository.save(v5);

                Veiculo v6 = new Veiculo();
                v6.setMarca("Audi");
                v6.setModelo("A4");
                v6.setAno(2024);
                v6.setCor("Preto");
                v6.setCombustivel("Gasolina");
                v6.setPreco(369900.00);
                v6.setQuilometragem(0);
                v6.setImagem("https://images.unsplash.com/photo-1621007947382-bb3c3994e3fb");
                v6.setDisponivel(true);
                v6.setCambio("Automático");
                v6.setPortas(4);
                v6.setCategoria("Sedan");
                repository.save(v6);

                Veiculo v7 = new Veiculo();
                v7.setMarca("Audi");
                v7.setModelo("Q3");
                v7.setAno(2025);
                v7.setCor("Branco");
                v7.setCombustivel("Flex");
                v7.setPreco(359900.00);
                v7.setQuilometragem(0);
                v7.setImagem("https://images.unsplash.com/photo-1494976388531-d1058494cdd8");
                v7.setDisponivel(true);
                v7.setCambio("Automático");
                v7.setPortas(4);
                v7.setCategoria("SUV");
                repository.save(v7);

                Veiculo v8 = new Veiculo();
                v8.setMarca("Audi");
                v8.setModelo("Q5");
                v8.setAno(2024);
                v8.setCor("Cinza");
                v8.setCombustivel("Gasolina");
                v8.setPreco(449900.00);
                v8.setQuilometragem(0);
                v8.setImagem("https://images.unsplash.com/photo-1503376780353-7e6692767b70");
                v8.setDisponivel(true);
                v8.setCambio("Automático");
                v8.setPortas(4);
                v8.setCategoria("SUV");
                repository.save(v8);

                Veiculo v9 = new Veiculo();
                v9.setMarca("Toyota");
                v9.setModelo("Corolla");
                v9.setAno(2025);
                v9.setCor("Prata");
                v9.setCombustivel("Flex");
                v9.setPreco(164900.00);
                v9.setQuilometragem(0);
                v9.setImagem("https://images.unsplash.com/photo-1511919884226-fd3cad34687c");
                v9.setDisponivel(true);
                v9.setCambio("Automático");
                v9.setPortas(4);
                v9.setCategoria("Sedan");
                repository.save(v9);

                Veiculo v10 = new Veiculo();
                v10.setMarca("Toyota");
                v10.setModelo("Corolla Cross");
                v10.setAno(2025);
                v10.setCor("Branco");
                v10.setCombustivel("Flex");
                v10.setPreco(199900.00);
                v10.setQuilometragem(0);
                v10.setImagem("https://images.unsplash.com/photo-1553440569-bcc63803a83d");
                v10.setDisponivel(true);
                v10.setCambio("Automático");
                v10.setPortas(4);
                v10.setCategoria("SUV");
                repository.save(v10);

                Veiculo v11 = new Veiculo();
                v11.setMarca("Toyota");
                v11.setModelo("Hilux");
                v11.setAno(2025);
                v11.setCor("Preto");
                v11.setCombustivel("Diesel");
                v11.setPreco(329900.00);
                v11.setQuilometragem(0);
                v11.setImagem("https://images.unsplash.com/photo-1621007947382-bb3c3994e3fb");
                v11.setDisponivel(true);
                v11.setCambio("Automático");
                v11.setPortas(4);
                v11.setCategoria("Picape");
                repository.save(v11);

                Veiculo v12 = new Veiculo();
                v12.setMarca("Honda");
                v12.setModelo("Civic");
                v12.setAno(2025);
                v12.setCor("Cinza");
                v12.setCombustivel("Híbrido");
                v12.setPreco(265900.00);
                v12.setQuilometragem(0);
                v12.setImagem("https://images.unsplash.com/photo-1494976388531-d1058494cdd8");
                v12.setDisponivel(true);
                v12.setCambio("Automático");
                v12.setPortas(4);
                v12.setCategoria("Sedan");
                repository.save(v12);

                Veiculo v13 = new Veiculo();
                v13.setMarca("Honda");
                v13.setModelo("City");
                v13.setAno(2025);
                v13.setCor("Branco");
                v13.setCombustivel("Flex");
                v13.setPreco(129900.00);
                v13.setQuilometragem(0);
                v13.setImagem("https://images.unsplash.com/photo-1503376780353-7e6692767b70");
                v13.setDisponivel(true);
                v13.setCambio("Automático");
                v13.setPortas(4);
                v13.setCategoria("Sedan");
                repository.save(v13);

                Veiculo v14 = new Veiculo();
                v14.setMarca("Honda");
                v14.setModelo("HR-V");
                v14.setAno(2025);
                v14.setCor("Azul");
                v14.setCombustivel("Flex");
                v14.setPreco(189900.00);
                v14.setQuilometragem(0);
                v14.setImagem("https://images.unsplash.com/photo-1511919884226-fd3cad34687c");
                v14.setDisponivel(true);
                v14.setCambio("Automático");
                v14.setPortas(4);
                v14.setCategoria("SUV");
                repository.save(v14);

                Veiculo v15 = new Veiculo();
                v15.setMarca("Jeep");
                v15.setModelo("Renegade");
                v15.setAno(2025);
                v15.setCor("Vermelho");
                v15.setCombustivel("Flex");
                v15.setPreco(149900.00);
                v15.setQuilometragem(0);
                v15.setImagem("https://images.unsplash.com/photo-1553440569-bcc63803a83d");
                v15.setDisponivel(true);
                v15.setCambio("Automático");
                v15.setPortas(4);
                v15.setCategoria("SUV");
                repository.save(v15);

                Veiculo v16 = new Veiculo();
                v16.setMarca("Jeep");
                v16.setModelo("Compass");
                v16.setAno(2025);
                v16.setCor("Cinza");
                v16.setCombustivel("Flex");
                v16.setPreco(229900.00);
                v16.setQuilometragem(0);
                v16.setImagem("https://images.unsplash.com/photo-1621007947382-bb3c3994e3fb");
                v16.setDisponivel(true);
                v16.setCambio("Automático");
                v16.setPortas(4);
                v16.setCategoria("SUV");
                repository.save(v16);

                Veiculo v17 = new Veiculo();
                v17.setMarca("Jeep");
                v17.setModelo("Commander");
                v17.setAno(2025);
                v17.setCor("Preto");
                v17.setCombustivel("Diesel");
                v17.setPreco(319900.00);
                v17.setQuilometragem(0);
                v17.setImagem("https://images.unsplash.com/photo-1494976388531-d1058494cdd8");
                v17.setDisponivel(true);
                v17.setCambio("Automático");
                v17.setPortas(4);
                v17.setCategoria("SUV");
                repository.save(v17);

                Veiculo v18 = new Veiculo();
                v18.setMarca("Porsche");
                v18.setModelo("911 Carrera");
                v18.setAno(2024);
                v18.setCor("Amarelo");
                v18.setCombustivel("Gasolina");
                v18.setPreco(980000.00);
                v18.setQuilometragem(0);
                v18.setImagem("https://images.unsplash.com/photo-1503376780353-7e6692767b70");
                v18.setDisponivel(true);
                v18.setCambio("Automático");
                v18.setPortas(2);
                v18.setCategoria("Esportivo");
                repository.save(v18);

                Veiculo v19 = new Veiculo();
                v19.setMarca("Porsche");
                v19.setModelo("Macan");
                v19.setAno(2025);
                v19.setCor("Cinza");
                v19.setCombustivel("Gasolina");
                v19.setPreco(589900.00);
                v19.setQuilometragem(0);
                v19.setImagem("https://images.unsplash.com/photo-1511919884226-fd3cad34687c");
                v19.setDisponivel(true);
                v19.setCambio("Automático");
                v19.setPortas(4);
                v19.setCategoria("SUV");
                repository.save(v19);

                Veiculo v20 = new Veiculo();
                v20.setMarca("Porsche");
                v20.setModelo("Cayenne");
                v20.setAno(2025);
                v20.setCor("Branco");
                v20.setCombustivel("Híbrido");
                v20.setPreco(890000.00);
                v20.setQuilometragem(0);
                v20.setImagem("https://images.unsplash.com/photo-1553440569-bcc63803a83d");
                v20.setDisponivel(true);
                v20.setCambio("Automático");
                v20.setPortas(4);
                v20.setCategoria("SUV");
                repository.save(v20);


            }

        };
    }
}
