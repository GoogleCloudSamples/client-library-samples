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

package com.google.cloud.securesourcemanager.v1;

// [START securesourcemanager_v1_securesourcemanager_instance_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.securesourcemanager.v1.Instance;
import com.google.cloud.securesourcemanager.v1.LocationName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import org.threeten.bp.Duration;

public class CreateInstance {

  public static void main(String[] args) throws Exception {
    String instanceId = "example-instance_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    createInstance(instanceId, projectId, locationId);
  }

  public static void createInstance(String instanceId, String projectId, String locationId)
      throws Exception {
    SecureSourceManagerSettings.Builder settingsBuilder =
        SecureSourceManagerSettings.newHttpJsonBuilder();
    settingsBuilder
        .createInstanceOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelay(Duration.ofSeconds(10))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelay(Duration.ofSeconds(60))
                    .setInitialRpcTimeout(Duration.ofSeconds(60))
                    .setRpcTimeoutMultiplier(1.0)
                    .setMaxRpcTimeout(Duration.ofSeconds(60))
                    .setTotalTimeout(Duration.ofMinutes(45))
                    .build()));
    try (SecureSourceManagerClient client =
        SecureSourceManagerClient.create(settingsBuilder.build())) {
      Instance instance = Instance.newBuilder().build();
      String parent = LocationName.of(projectId, locationId).toString();

      // Instance creation is a long-running operation; wait for completion
      Instance response = client.createInstanceAsync(parent, instance, instanceId).get();
      System.out.println("Created instance: " + response.getName());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_instance_create]