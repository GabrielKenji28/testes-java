package br.com.alura.adopet.api.service;

import br.com.alura.adopet.api.dto.SolicitacaoAdocaoDto;
import br.com.alura.adopet.api.model.Abrigo;
import br.com.alura.adopet.api.model.Adocao;
import br.com.alura.adopet.api.model.Pet;
import br.com.alura.adopet.api.model.Tutor;
import br.com.alura.adopet.api.repository.AdocaoRepository;
import br.com.alura.adopet.api.repository.PetRepository;
import br.com.alura.adopet.api.repository.TutorRepository;
import br.com.alura.adopet.api.validacoes.ValidacaoSolicitacaoAdocao;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.junit.jupiter.api.BeforeEach;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AdocaoServiceTest {
    @InjectMocks
    private AdocaoService service;

    @Mock
    private AdocaoRepository repository;

    @Mock
    private PetRepository petRepository;

    @Mock
    private TutorRepository tutorRepository;

    @Mock
    private EmailService emailService;

    @Captor
    private ArgumentCaptor<Adocao> adocaoCaptor;

    @BeforeEach
    void setup() {
        ReflectionTestUtils.setField(service, "validacoes", new ArrayList<>());
    }

    @Test
    void shouldSaveAdoptionOnRequested(){
        //Arrange
        SolicitacaoAdocaoDto dto = new SolicitacaoAdocaoDto(1L, 1L, "Motivo da adoção");

        Abrigo abrigo = new Abrigo();
        ReflectionTestUtils.setField(abrigo, "nome", "Abrigo Legal");
        ReflectionTestUtils.setField(abrigo, "email", "abrigo@example.com");

        Pet pet = new Pet();
        ReflectionTestUtils.setField(pet, "nome", "Fluffy");
        ReflectionTestUtils.setField(pet, "abrigo", abrigo);

        Tutor tutor = new Tutor();

        when(petRepository.getReferenceById(anyLong())).thenReturn(pet);
        when(tutorRepository.getReferenceById(anyLong())).thenReturn(tutor);

        //Act
        service.solicitar(dto);

        //Assert
        then(repository).should().save(adocaoCaptor.capture());
        var adocaoSalva = adocaoCaptor.getValue();

        Assertions.assertEquals(pet, adocaoSalva.getPet());
        Assertions.assertEquals(tutor, adocaoSalva.getTutor());
        Assertions.assertEquals("Motivo da adoção", adocaoSalva.getMotivo());
    }
}