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

package com.google.cloud.datafusion.v1beta1;

// [START datafusion_v1beta1_datafusion_instance_update]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.datafusion.v1beta1.DataFusionClient;
import com.google.cloud.datafusion.v1beta1.DataFusionSettings;
import com.google.cloud.datafusion.v1beta1.Instance;
import com.google.cloud.datafusion.v1beta1.InstanceName;
import com.google.cloud.datafusion.v1beta1.UpdateInstanceRequest;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class UpdateInstance {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String instanceId = "example-instance_id";
    updateInstance(projectId, locationId, instanceId);
  }

  public static void updateInstance(String projectId, String locationId, String instanceId)
      throws Exception {
    // Configure a longer LRO polling timeout for Data Fusion instance updates
    DataFusionSettings.Builder settingsBuilder = DataFusionSettings.newBuilder();
    settingsBuilder
        .updateInstanceOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setTotalTimeoutDuration(Duration.ofMinutes(30))
                    .build()));

    // Initialize the client that manages Cloud Data Fusion instances
    try (DataFusionClient client = DataFusionClient.create(settingsBuilder.build())) {
      String instanceName = InstanceName.of(projectId, locationId, instanceId).toString();

      Instance instance =
          Instance.newBuilder()
              .setName(instanceName)
              .putLabels("env", "prod")
              .build();

      UpdateInstanceRequest request =
          UpdateInstanceRequest.newBuilder().setInstance(instance).build();

      // Wait for the long-running operation to complete
      Instance response =
          client.updateInstanceAsync(request).get(60, TimeUnit.MINUTES);

      System.out.println("Updated Data Fusion instance: " + response.getName());
    }
  }
}
// [END datafusion_v1beta1_datafusion_instance_update]