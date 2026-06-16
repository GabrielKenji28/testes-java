package br.com.alura.adopet.api.service;

import br.com.alura.adopet.api.dto.CadastroAbrigoDto;
import br.com.alura.adopet.api.dto.CadastroPetDto;
import br.com.alura.adopet.api.model.Abrigo;
import br.com.alura.adopet.api.model.Pet;
import br.com.alura.adopet.api.model.ProbabilidadeAdocao;
import br.com.alura.adopet.api.model.TipoPet;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CalculadoraProbabilidadeAdocaoTest {

    @Test
    void returnHighProbabilityForOldAndFatPets(){
        //Idade 4 anos e 4Kg - ALTA

        //Assert
        Abrigo abrigo = new Abrigo(new CadastroAbrigoDto(
                "Abrigo feliz",
                "9499999",
                "gabriel.feafc@email.com"
        ) );
        Pet pet = new Pet(new CadastroPetDto(TipoPet.GATO,
                "Miau",
                "Siames",
                4,
                "Cinza",
                4.0f),abrigo);
        CalculadoraProbabilidadeAdocao calculadora = new CalculadoraProbabilidadeAdocao();
        //Action
        var probabilidadeAdocao =  calculadora.calcular(pet);

        //Assert
        Assertions.assertEquals(ProbabilidadeAdocao.ALTA, probabilidadeAdocao);

    }
    @Test
    void ReturnMediumProbabilityToOldAndThinPet() {
        //idade 15 anos e 4kg - MEDIA


        //Arrange
        Abrigo abrigo = new Abrigo(new CadastroAbrigoDto(
                "Abrigo feliz",
                "94999999999",
                "abrigofeliz@email.com.br"
        ));
        Pet pet = new Pet(new CadastroPetDto(
                TipoPet.GATO,
                "Miau",
                "Siames",
                15,
                "Cinza",
                4.0f
        ), abrigo);

        CalculadoraProbabilidadeAdocao calculadora = new CalculadoraProbabilidadeAdocao();
        //Action
        ProbabilidadeAdocao probabilidade = calculadora.calcular(pet);

        //Assert
        Assertions.assertEquals(ProbabilidadeAdocao.MEDIA, probabilidade);
    }

    
}