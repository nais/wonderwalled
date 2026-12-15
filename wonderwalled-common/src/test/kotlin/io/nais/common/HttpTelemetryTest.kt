package io.nais.common

import io.opentelemetry.api.GlobalOpenTelemetry
import io.opentelemetry.sdk.autoconfigure.AutoConfiguredOpenTelemetrySdk
import kotlin.test.Test

class HttpTelemetryTest {
    @Test
    fun `default HTTP client initializes with the autoconfigured telemetry SDK`() {
        val sdk =
            AutoConfiguredOpenTelemetrySdk
                .builder()
                .addPropertiesCustomizer {
                    mapOf(
                        "otel.traces.exporter" to "none",
                        "otel.metrics.exporter" to "none",
                        "otel.logs.exporter" to "none",
                    )
                }.build()
                .openTelemetrySdk

        sdk.use {
            GlobalOpenTelemetry.set(sdk)
            try {
                defaultHttpClient().close()
            } finally {
                GlobalOpenTelemetry.resetForTest()
            }
        }
    }
}
