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

package com.google.cloud.alloydb.v1beta;

// [START alloydb_v1beta_alloydbadmin_instance_create]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1beta.ClusterName;
import com.google.cloud.alloydb.v1beta.Instance;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.threeten.bp.Duration;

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
    AlloyDBAdminSettings.Builder settingsBuilder = AlloyDBAdminSettings.newBuilder();
    settingsBuilder
        .createInstanceOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelay(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelay(Duration.ofSeconds(45))
                    .setInitialRpcTimeout(Duration.ZERO)
                    .setRpcTimeoutMultiplier(1.0)
                    .setMaxRpcTimeout(Duration.ZERO)
                    .setTotalTimeout(Duration.ofMinutes(20))
                    .build()));

    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settingsBuilder.build())) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();
      Instance instance =
          Instance.newBuilder()
              .setInstanceType(Instance.InstanceType.PRIMARY)
              .setAvailabilityType(Instance.AvailabilityType.ZONAL)
              .setMachineConfig(Instance.MachineConfig.newBuilder().setCpuCount(2).build())
              .build();

      // Wait for the instance creation long-running operation to complete.
      Instance response = client.createInstanceAsync(parent, instance, instanceId).get();
      System.out.println("Created instance: " + response.getName());
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_instance_create]