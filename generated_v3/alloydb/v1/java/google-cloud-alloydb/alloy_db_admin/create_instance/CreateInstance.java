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

package com.google.cloud.alloydb.v1;

// [START alloydb_v1_alloydbadmin_instance_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1.ClusterName;
import com.google.cloud.alloydb.v1.Instance;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class CreateInstance {

  public static void main(String[] args) throws Exception {
    String instanceId = "example-instance_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    createInstance(instanceId, projectId, locationId, clusterId);
  }

  public static void createInstance(
      String instanceId, String projectId, String locationId, String clusterId) throws Exception {
    OperationTimedPollAlgorithm pollAlgorithm =
        OperationTimedPollAlgorithm.create(
            RetrySettings.newBuilder()
                .setInitialRetryDelayDuration(Duration.ofSeconds(5))
                .setRetryDelayMultiplier(1.5)
                .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                .setInitialRpcTimeoutDuration(Duration.ofSeconds(30))
                .setRpcTimeoutMultiplier(1.0)
                .setMaxRpcTimeoutDuration(Duration.ofSeconds(30))
                .setTotalTimeoutDuration(Duration.ofMinutes(20))
                .build());

    AlloyDBAdminSettings.Builder settingsBuilder = AlloyDBAdminSettings.newBuilder();
    settingsBuilder.createInstanceOperationSettings().setPollingAlgorithm(pollAlgorithm);

    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settingsBuilder.build())) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();
      Instance instance =
          Instance.newBuilder()
              .setInstanceType(Instance.InstanceType.PRIMARY)
              .setMachineConfig(Instance.MachineConfig.newBuilder().setCpuCount(2).build())
              .build();

      // CreateInstance is a long-running operation; block until provisioning finishes.
      Instance response =
          client.createInstanceAsync(parent, instance, instanceId).get(20, TimeUnit.MINUTES);
      System.out.println("Created instance: " + response.getName());
    }
  }
}
// [END alloydb_v1_alloydbadmin_instance_create]