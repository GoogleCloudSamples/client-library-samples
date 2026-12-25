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

package com.google.cloud.eventarc.v1;

// [START eventarc_v1_eventarc_pipeline_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.eventarc.v1.EventarcClient;
import com.google.cloud.eventarc.v1.EventarcSettings;
import com.google.cloud.eventarc.v1.LocationName;
import com.google.cloud.eventarc.v1.Pipeline;
import java.io.IOException;
import java.time.Duration;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

public class CreatePipeline {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String pipelineId =
        args.length > 0
            ? args[0]
            : "example-pipeline-" + UUID.randomUUID().toString().substring(0, 8);
    String projectId =
        args.length > 1
            ? args[1]
            : System.getenv().getOrDefault(
                "GOOGLE_CLOUD_PROJECT",
                System.getenv().getOrDefault("PROJECT_ID", "example-project-id"));
    String locationId =
        args.length > 2
            ? args[2]
            : System.getenv().getOrDefault(
                "GOOGLE_CLOUD_REGION",
                System.getenv().getOrDefault("LOCATION_ID", "us-central1"));
    createPipeline(pipelineId, projectId, locationId);
  }

  public static void createPipeline(String pipelineId, String projectId, String locationId)
      throws IOException, ExecutionException, InterruptedException {
    EventarcSettings.Builder settingsBuilder = EventarcSettings.newBuilder();
    settingsBuilder
        .createPipelineOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setTotalTimeoutDuration(Duration.ofMinutes(15))
                    .build()));

    try (EventarcClient client = EventarcClient.create(settingsBuilder.build())) {
      String parent = LocationName.of(projectId, locationId).toString();

      Pipeline.Destination.HttpEndpoint httpEndpoint =
          Pipeline.Destination.HttpEndpoint.newBuilder()
              .setUri("https://example.com")
              .build();
      Pipeline.Destination destination =
          Pipeline.Destination.newBuilder()
              .setHttpEndpoint(httpEndpoint)
              .build();
      Pipeline pipeline =
          Pipeline.newBuilder()
              .addDestinations(destination)
              .build();

      Pipeline response = client.createPipelineAsync(parent, pipeline, pipelineId).get();
      System.out.println("Created pipeline: " + response.getName());
    }
  }
}
// [END eventarc_v1_eventarc_pipeline_create]