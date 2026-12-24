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

// [START alloydb_v1_alloydbadmin_instances_batchcreate]
import com.google.cloud.alloydb.v1.AlloyDBAdminClient;
import com.google.cloud.alloydb.v1.BatchCreateInstancesRequest;
import com.google.cloud.alloydb.v1.BatchCreateInstancesResponse;
import com.google.cloud.alloydb.v1.ClusterName;
import com.google.cloud.alloydb.v1.CreateInstanceRequest;
import com.google.cloud.alloydb.v1.CreateInstanceRequests;
import com.google.cloud.alloydb.v1.Instance;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class BatchCreateInstances {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String clusterId = "example-cluster-id";
    batchCreateInstances(projectId, locationId, clusterId);
  }

  public static void batchCreateInstances(String projectId, String locationId, String clusterId)
      throws Exception {
    try (AlloyDBAdminClient client = AlloyDBAdminClient.create()) {
      String parent = ClusterName.of(projectId, locationId, clusterId).toString();

      Instance readPoolInstance =
          Instance.newBuilder()
              .setInstanceType(Instance.InstanceType.READ_POOL)
              .setReadPoolConfig(Instance.ReadPoolConfig.newBuilder().setNodeCount(1).build())
              .build();

      CreateInstanceRequest createInstanceRequest =
          CreateInstanceRequest.newBuilder()
              .setParent(parent)
              .setInstanceId("example-read-pool-instance")
              .setInstance(readPoolInstance)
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

      // Wait for the long-running operation to complete.
      BatchCreateInstancesResponse response =
          client.batchCreateInstancesAsync(request).get(15, TimeUnit.MINUTES);

      for (Instance instance : response.getInstancesList()) {
        System.out.println("Created instance: " + instance.getName());
      }
    }
  }
}
// [END alloydb_v1_alloydbadmin_instances_batchcreate]