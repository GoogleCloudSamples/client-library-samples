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

// [START alloydb_v1beta_alloydbadmin_instances_batchcreate]
import com.google.api.gax.longrunning.OperationTimedPollAlgorithm;
import com.google.api.gax.retrying.RetrySettings;
import com.google.cloud.alloydb.v1beta.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1beta.AlloyDBAdminSettings;
import com.google.cloud.alloydb.v1beta.BatchCreateInstancesRequest;
import com.google.cloud.alloydb.v1beta.BatchCreateInstancesResponse;
import com.google.cloud.alloydb.v1beta.ClusterName;
import com.google.cloud.alloydb.v1beta.CreateInstanceRequest;
import com.google.cloud.alloydb.v1beta.CreateInstanceRequests;
import com.google.cloud.alloydb.v1beta.Instance;
import org.threeten.bp.Duration;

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
                    .setInitialRetryDelay(Duration.ofSeconds(5))
                    .setRetryDelayMultiplier(1.5)
                    .setMaxRetryDelay(Duration.ofSeconds(45))
                    .setInitialRpcTimeout(Duration.ofSeconds(60))
                    .setRpcTimeoutMultiplier(1.0)
                    .setMaxRpcTimeout(Duration.ofSeconds(60))
                    .setTotalTimeout(Duration.ofMinutes(20))
                    .build()));

    try (AlloyDBAdminClient client = AlloyDBAdminClient.create(settingsBuilder.build())) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();
      CreateInstanceRequests requests =
          CreateInstanceRequests.newBuilder()
              .addCreateInstanceRequests(
                  CreateInstanceRequest.newBuilder()
                      .setParent(parent)
                      .setInstanceId("example-instance-id")
                      .setInstance(
                          Instance.newBuilder()
                              .setInstanceType(Instance.InstanceType.PRIMARY)
                              .setAvailabilityType(Instance.AvailabilityType.ZONAL)
                              .setMachineConfig(
                                  Instance.MachineConfig.newBuilder().setCpuCount(2).build())
                              .build())
                      .build())
              .build();

      BatchCreateInstancesRequest batchCreateInstancesRequest =
          BatchCreateInstancesRequest.newBuilder()
              .setParent(parent)
              .setRequests(requests)
              .build();

      // BatchCreateInstances is a long-running operation. Blocks until creation finishes.
      BatchCreateInstancesResponse response =
          client.batchCreateInstancesAsync(batchCreateInstancesRequest).get();

      for (Instance instance : response.getInstancesList()) {
        System.out.println("Created instance: " + instance.getName());
      }
    }
  }
}
// [END alloydb_v1beta_alloydbadmin_instances_batchcreate]