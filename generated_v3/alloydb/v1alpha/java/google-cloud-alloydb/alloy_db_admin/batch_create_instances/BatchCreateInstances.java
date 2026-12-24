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

package com.google.cloud.alloydb.v1alpha;

// [START alloydb_v1alpha_alloydbadmin_instances_batchcreate]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1alpha.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1alpha.BatchCreateInstancesRequest;
import com.google.cloud.alloydb.v1alpha.BatchCreateInstancesResponse;
import com.google.cloud.alloydb.v1alpha.ClusterName;
import com.google.cloud.alloydb.v1alpha.CreateInstanceRequest;
import com.google.cloud.alloydb.v1alpha.CreateInstanceRequests;
import com.google.cloud.alloydb.v1alpha.Instance;
import java.time.Duration;

public class BatchCreateInstances {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    batchCreateInstances(projectId, locationId, clusterId);
  }

  public static void batchCreateInstances(String projectId, String locationId, String clusterId)
      throws Exception {
    AlloyDBAdminSettings.Builder settingsBuilder = AlloyDBAdminSettings.newBuilder();
    settingsBuilder
        .batchCreateInstancesOperationSettings()
        .setPollingAlgorithm(
            OperationTimedPollAlgorithm.create(
                RetrySettings.newBuilder()
                    .setInitialRetryDelayDuration(Duration.ofSeconds(10))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelayDuration(Duration.ofSeconds(45))
                    .setInitialRpcTimeoutDuration(Duration.ZERO)
                    .setRpcTimeoutMultiplier(1.0)
                    .setMaxRpcTimeoutDuration(Duration.ZERO)
                    .setTotalTimeoutDuration(Duration.ofMinutes(20))
                    .build()));

    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settingsBuilder.build())) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();

      Instance.ReadPoolConfig readPoolConfig =
          Instance.ReadPoolConfig.newBuilder().setNodeCount(1).build();

      Instance instance =
          Instance.newBuilder()
              .setInstanceType(Instance.InstanceType.READ_POOL)
              .setReadPoolConfig(readPoolConfig)
              .build();

      CreateInstanceRequest createInstanceRequest =
          CreateInstanceRequest.newBuilder()
              .setParent(parent)
              .setInstanceId("example-instance-id")
              .setInstance(instance)
              .build();

      CreateInstanceRequests requests =
          CreateInstanceRequests.newBuilder()
              .addCreateInstanceRequests(createInstanceRequest)
              .build();

      BatchCreateInstancesRequest request =
          BatchCreateInstancesRequest.newBuilder()
              .setParent(parent)
              .setRequests(requests)
              .build();

      BatchCreateInstancesResponse response = client.batchCreateInstancesAsync(request).get();

      for (Instance createdInstance : response.getInstancesList()) {
        System.out.println("Created instance: " + createdInstance.getName());
      }
    }
  }
}
// [END alloydb_v1alpha_alloydbadmin_instances_batchcreate]