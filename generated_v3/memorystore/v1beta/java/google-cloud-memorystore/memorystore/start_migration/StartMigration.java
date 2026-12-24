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

package com.google.cloud.memorystore.v1beta;

// [START memorystore_v1beta_memorystore_start_migration]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.memorystore.v1beta.Instance;
import com.google.cloud.memorystore.v1beta.MemorystoreClient;
import com.google.cloud.memorystore.v1beta.MemorystoreSettings;
import com.google.cloud.memorystore.v1beta.SelfManagedSource;
import com.google.cloud.memorystore.v1beta.StartMigrationRequest;
import java.time.Duration;

public class StartMigration {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String instanceId = "example-instance-id";
    String networkAttachmentId = "example-network-attachment-id";
    startMigration(projectId, locationId, instanceId, networkAttachmentId);
  }

  public static void startMigration(
      String projectId, String locationId, String instanceId, String networkAttachmentId)
      throws Exception {
    MemorystoreSettings.Builder settingsBuilder = MemorystoreSettings.newBuilder();
    settingsBuilder
        .startMigrationOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(30))
                    .setInitialRpcTimeoutDuration(Duration.ofSeconds(30))
                    .setRpcTimeoutMultiplier(1.0)
                    .setMaxRpcTimeoutDuration(Duration.ofSeconds(30))
                    .setTotalTimeoutDuration(Duration.ofMinutes(15))
                    .build()));

    try (MemorystoreClient client = MemorystoreClient.create(settingsBuilder.build())) {
      String name =
          String.format(
              "projects/%s/locations/%s/instances/%s", projectId, locationId, instanceId);
      SelfManagedSource selfManagedSource =
          SelfManagedSource.newBuilder()
              .setIpAddress("10.10.0.2")
              .setPort(6379)
              .setNetworkAttachment(
                  String.format(
                      "projects/%s/regions/%s/networkAttachments/%s",
                      projectId, locationId, networkAttachmentId))
              .build();

      StartMigrationRequest request =
          StartMigrationRequest.newBuilder()
              .setName(name)
              .setSelfManagedSource(selfManagedSource)
              .build();

      Instance instance = client.startMigrationAsync(request).get();
      System.out.println("Migration completed for instance: " + instance.getName());
    }
  }
}
// [END memorystore_v1beta_memorystore_start_migration]