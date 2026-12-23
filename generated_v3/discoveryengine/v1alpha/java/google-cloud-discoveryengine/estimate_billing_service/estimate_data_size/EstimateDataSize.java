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

package com.google.cloud.discoveryengine.v1alpha;

// [START discoveryengine_v1alpha_estimatebillingservice_estimate_data_size]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.api.gax.retrying.TimedRetryAlgorithm;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.discoveryengine.v1alpha.EstimateBillingServiceClient;
import com.google.cloud.discoveryengine.v1alpha.EstimateBillingServiceSettings;
import com.google.cloud.discoveryengine.v1alpha.EstimateDataSizeRequest;
import com.google.cloud.discoveryengine.v1alpha.EstimateDataSizeResponse;
import java.io.IOException;
import java.time.Duration;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

public class EstimateDataSize {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    estimateDataSize(projectId, locationId);
  }

  public static void estimateDataSize(String projectId, String locationId) throws Exception {
    EstimateBillingServiceSettings.Builder settingsBuilder =
        EstimateBillingServiceSettings.newBuilder();

    if (!"global".equalsIgnoreCase(locationId)) {
      settingsBuilder.setEndpoint(locationId + "-discoveryengine.googleapis.com:443");
    }

    // Configure polling algorithm timeout to allow the long-running operation to complete
    TimedRetryAlgorithm timedRetryAlgorithm =
        OperationTimedPollAlgorithm.create(
            RetrySettings.newBuilder()
                .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                .setRetryDelayMultiplier(1.5)
                .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                .setTotalTimeoutDuration(Duration.ofMinutes(15))
                .build());

    settingsBuilder
        .estimateDataSizeOperationSettings()
        .setPollingAlgorithm(timedRetryAlgorithm);

    try (EstimateBillingServiceClient client =
        EstimateBillingServiceClient.create(settingsBuilder.build())) {
      String location = String.format("projects/%s/locations/%s", projectId, locationId);

      EstimateDataSizeRequest.WebsiteDataSource.EstimatorUriPattern uriPattern =
          EstimateDataSizeRequest.WebsiteDataSource.EstimatorUriPattern.newBuilder()
              .setProvidedUriPattern("example.com/*")
              .build();

      EstimateDataSizeRequest.WebsiteDataSource websiteDataSource =
          EstimateDataSizeRequest.WebsiteDataSource.newBuilder()
              .addEstimatorUriPatterns(uriPattern)
              .build();

      EstimateDataSizeRequest request =
          EstimateDataSizeRequest.newBuilder()
              .setLocation(location)
              .setWebsiteDataSource(websiteDataSource)
              .build();

      // EstimateDataSize is a long-running operation; wait for it to complete
      EstimateDataSizeResponse response = client.estimateDataSizeAsync(request).get();

      System.out.println("Data size (bytes): " + response.getDataSizeBytes());
      System.out.println("Document count: " + response.getDocumentCount());
    } catch (ApiException e) {
      System.err.println(
          "Error: EstimateDataSize request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: EstimateDataSize operation failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (CancellationException e) {
      System.err.println(
          "Error: EstimateDataSize operation was cancelled for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: EstimateDataSize operation interrupted for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize EstimateBillingServiceClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END discoveryengine_v1alpha_estimatebillingservice_estimate_data_size]