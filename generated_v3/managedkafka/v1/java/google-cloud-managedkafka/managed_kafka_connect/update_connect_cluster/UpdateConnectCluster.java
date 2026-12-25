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

// [START managedkafka_v1_managedkafkaconnect_connectcluster_update]
import com.google.cloud.managedkafka.v1.ConnectCluster;
import com.google.cloud.managedkafka.v1.ConnectClusterName;
import com.google.cloud.managedkafka.v1.ManagedKafkaConnectClient;
import com.google.protobuf.FieldMask;

public class UpdateConnectCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String connectClusterId = "example-connect_cluster_id";
    updateConnectCluster(projectId, locationId, connectClusterId);
  }

  public static void updateConnectCluster(
      String projectId, String locationId, String connectClusterId) throws Exception {
    try (ManagedKafkaConnectClient client = ManagedKafkaConnectClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("labels").build();
      ConnectCluster connectCluster =
          ConnectCluster.newBuilder()
              .setName(ConnectClusterName.of(projectId, locationId, connectClusterId).toString())
              .putLabels("env", "test")
              .build();

      ConnectCluster response = client.updateConnectClusterAsync(connectCluster, updateMask).get();
      System.out.println("Updated connect cluster: " + response.getName());
    }
  }
}
// [END managedkafka_v1_managedkafkaconnect_connectcluster_update]