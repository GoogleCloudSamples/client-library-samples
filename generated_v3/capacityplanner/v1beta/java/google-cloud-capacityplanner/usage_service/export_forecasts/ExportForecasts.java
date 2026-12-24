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

package com.google.cloud.capacityplanner.v1beta;

// [START capacityplanner_v1beta_usageservice_export_forecasts]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.capacityplanner.v1beta.ExportForecastsRequest;
import com.google.cloud.capacityplanner.v1beta.ExportForecastsResponse;
import com.google.cloud.capacityplanner.v1beta.GcsDestination;
import com.google.cloud.capacityplanner.v1beta.OutputConfig;
import com.google.cloud.capacityplanner.v1beta.UsageServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ExportForecasts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String bucketId = "example-bucket-id";
    exportForecasts(projectId, locationId, bucketId);
  }

  public static void exportForecasts(String projectId, String locationId, String bucketId)
      throws Exception {
    try (UsageServiceClient client = UsageServiceClient.create()) {
      GcsDestination gcsDestination =
          GcsDestination.newBuilder()
              .setBucket(bucketId)
              .setObject("forecast_export.json")
              .build();
      OutputConfig outputConfig =
          OutputConfig.newBuilder()
              .setGcsDestination(gcsDestination)
              .build();
      String resourceType = "gce-vcpus";
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ExportForecastsRequest request =
          ExportForecastsRequest.newBuilder()
              .setParent(parent)
              .setOutputConfig(outputConfig)
              .setResourceType(resourceType)
              .build();

      // Trigger the export long-running operation and wait for completion.
      ExportForecastsResponse response =
          client.exportForecastsAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Exported forecasts successfully: " + response);
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ExportForecasts request failed for project %s in location %s: %s",
              projectId, locationId, e.getMessage()));
    } catch (ExecutionException e) {
      if (e.getCause() instanceof ApiException) {
        ApiException apiException = (ApiException) e.getCause();
        System.err.println(
            String.format(
                "Error: ExportForecasts request failed for project %s in location %s: %s",
                projectId, locationId, apiException.getMessage()));
      } else {
        System.err.println(
            String.format(
                "Error: ExportForecasts operation failed for project %s in location %s: %s",
                projectId, locationId, e.getMessage()));
      }
    } catch (InterruptedException | TimeoutException e) {
      System.err.println(
          String.format(
              "Error: ExportForecasts operation interrupted or timed out for project %s in location %s: %s",
              projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create UsageServiceClient for project %s in location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END capacityplanner_v1beta_usageservice_export_forecasts]