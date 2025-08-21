package fr.iamdamba.admin4stream;

import fr.iamdamba.admin4stream.services.MeiliSearchService;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

@TestConfiguration
public class TestConfig {
    @Bean
    @Primary
    public MeiliSearchService meiliSearchServiceMock() {
        return Mockito.mock(MeiliSearchService.class);
    }
}
