package br.com.kael.screenmatch;

import br.com.kael.screenmatch.model.DadosSerie;
import br.com.kael.screenmatch.service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import br.com.kael.screenmatch.service.ConsumoApi;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

    private final ConsumoApi consumoApi;

    public ScreenmatchApplication(ConsumoApi consumoApi) {
        this.consumoApi = consumoApi;
    }

    public static void main(String[] args) {
        SpringApplication.run(ScreenmatchApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        String json = consumoApi.obterDados("http://www.omdbapi.com/?t=gilmore+girls&apikey=c08c1d7d");
        System.out.println(json);
        ConverteDados conversor = new ConverteDados();
        DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
        System.out.println(dados);

    }
}
