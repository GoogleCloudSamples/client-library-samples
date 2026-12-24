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

package com.google.cloud.managedkafka.v1;

// [START managedkafka_v1_managedkafka_cluster_update]
import com.google.cloud.managedkafka.v1.Cluster;
import com.google.cloud.managedkafka.v1.ClusterName;
import com.google.cloud.managedkafka.v1.ManagedKafkaClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String clusterId = "example-cluster_id";
    updateCluster(projectId, locationId, clusterId);
  }

  public static void updateCluster(String projectId, String locationId, String clusterId)
      throws Exception {
    try (ManagedKafkaClient client = ManagedKafkaClient.create()) {
      Cluster cluster =
          Cluster.newBuilder()
              .setName(ClusterName.of(projectId, locationId, clusterId).toString())
              .putLabels("env", "test")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();

      // Cluster updates are long-running operations.
      Cluster response = client.updateClusterAsync(cluster, updateMask).get(10, TimeUnit.MINUTES);
      System.out.println("Updated cluster: " + response.getName());
    }
  }
}
// [END managedkafka_v1_managedkafka_cluster_update]