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

package com.google.cloud.memorystore.v1;

// [START memorystore_v1_memorystore_instance_delete]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.memorystore.v1.InstanceName;
import com.google.cloud.memorystore.v1.MemorystoreClient;
import com.google.cloud.memorystore.v1.MemorystoreSettings;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class DeleteInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    deleteInstance(projectId, locationId, instanceId);
  }

  public static void deleteInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    MemorystoreSettings.Builder settingsBuilder = MemorystoreSettings.newBuilder();
    settingsBuilder
        .deleteInstanceOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setTotalTimeoutDuration(Duration.ofMinutes(15))
                    .build()));
    try (MemorystoreClient client = MemorystoreClient.create(settingsBuilder.build())) {
      String name = InstanceName.of(projectId, locationId, instanceId).toString();

      // Deleting an instance is a long-running operation; wait for it to complete.
      client.deleteInstanceAsync(name).get(15, TimeUnit.MINUTES);
      System.out.println("Instance deleted successfully: " + name);
    }
  }
}
// [END memorystore_v1_memorystore_instance_delete]