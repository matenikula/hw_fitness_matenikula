package hu.nitrowise.hwfitness;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import hu.nitrowise.hwfitness.dto.DailyActivityDto;
import hu.nitrowise.hwfitness.dto.LastWeekSummaryDto;
import hu.nitrowise.hwfitness.dto.SummaryDto;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class DailyActivityControllerSmokeTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void contextLoads() {
        // Basic check that Spring context starts
        assertThat(restTemplate).isNotNull();
    }

    @Test
    void generateEndpointReturnsList() {
        ResponseEntity<DailyActivityDto[]> response = restTemplate.postForEntity("/api/daily-activities/generate?days=10", null, DailyActivityDto[].class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
    }

    @Test
    void summaryEndpointReturnsDto() {
        ResponseEntity<SummaryDto> response = restTemplate.getForEntity("/api/daily-activities/summary", SummaryDto.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
    }

    @Test
    void lastWeekEndpointReturnsDto() {
        ResponseEntity<LastWeekSummaryDto> response = restTemplate.getForEntity("/api/daily-activities/last-week", LastWeekSummaryDto.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotNull();
    }
}
