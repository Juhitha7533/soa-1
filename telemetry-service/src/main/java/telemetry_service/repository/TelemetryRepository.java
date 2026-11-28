
package telemetry_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import telemetry_service.TelemetryData;

public interface TelemetryRepository
        extends JpaRepository<TelemetryData, Long> {
}
