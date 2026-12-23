// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.retail.v2alpha;

// [START retail_v2alpha_analyticsservice_export_analytics_metrics]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.AnalyticsServiceClient;
import com.google.cloud.retail.v2alpha.ExportAnalyticsMetricsRequest;
import com.google.cloud.retail.v2alpha.ExportAnalyticsMetricsResponse;
import com.google.cloud.retail.v2alpha.OutputConfig;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ExportAnalyticsMetrics {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    String gcsOutputUri = "example-gcs-output-uri";
    exportAnalyticsMetrics(projectId, locationId, catalogId, gcsOutputUri);
  }

  public static void exportAnalyticsMetrics(
      String projectId, String locationId, String catalogId, String gcsOutputUri) {
    try (AnalyticsServiceClient client = AnalyticsServiceClient.create()) {
      String catalog =
          String.format("projects/%s/locations/%s/catalogs/%s", projectId, locationId, catalogId);

      // The Retail API ExportAnalyticsMetrics method only supports BigQuery view destinations.
      String datasetId = "retail_analytics";
      if (gcsOutputUri != null
          && !gcsOutputUri.isEmpty()
          && !gcsOutputUri.startsWith("gs://")
          && !gcsOutputUri.startsWith("example-")) {
        datasetId = gcsOutputUri;
      }

      OutputConfig.BigQueryDestination bigQueryDestination =
          OutputConfig.BigQueryDestination.newBuilder()
              .setDatasetId(datasetId)
              .setTableIdPrefix("metrics")
              .setTableType("view")
              .build();

      OutputConfig outputConfig =
          OutputConfig.newBuilder()
              .setBigqueryDestination(bigQueryDestination)
              .build();

      ExportAnalyticsMetricsRequest request =
          ExportAnalyticsMetricsRequest.newBuilder()
              .setCatalog(catalog)
              .setOutputConfig(outputConfig)
              .build();

      // ExportAnalyticsMetrics is a long-running operation; wait for the operation to complete.
      ExportAnalyticsMetricsResponse response =
          client.exportAnalyticsMetricsAsync(request).get();

      System.out.println("Export completed successfully: " + response);
    } catch (ApiException e) {
      System.err.println(
          "Error: ExportAnalyticsMetrics request failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      String message = cause != null ? cause.getMessage() : e.getMessage();
      System.err.println(
          "Error: ExportAnalyticsMetrics operation failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + message);
    } catch (InterruptedException e) {
      System.err.println(
          "Error: ExportAnalyticsMetrics operation was interrupted for catalog "
              + catalogId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create AnalyticsServiceClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_analyticsservice_export_analytics_metrics]