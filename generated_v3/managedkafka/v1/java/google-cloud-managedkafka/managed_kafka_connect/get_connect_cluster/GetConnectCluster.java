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

// [START managedkafka_v1_managedkafkaconnect_connectcluster_get]
import com.google.cloud.managedkafka.v1.ConnectCluster;
import com.google.cloud.managedkafka.v1.ConnectClusterName;
import com.google.cloud.managedkafka.v1.GetConnectClusterRequest;
import com.google.cloud.managedkafka.v1.ManagedKafkaConnectClient;

public class GetConnectCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String connectClusterId = "example-connect_cluster_id";
    getConnectCluster(projectId, locationId, connectClusterId);
  }

  /** Retrieves the properties of a Kafka Connect cluster. */
  public static void getConnectCluster(
      String projectId, String locationId, String connectClusterId) throws Exception {
    // Initialize client that will be used to send requests.
    try (ManagedKafkaConnectClient client = ManagedKafkaConnectClient.create()) {
      String name = ConnectClusterName.of(projectId, locationId, connectClusterId).toString();
      GetConnectClusterRequest request =
          GetConnectClusterRequest.newBuilder().setName(name).build();

      ConnectCluster response = client.getConnectCluster(request);
      System.out.println("Retrieved Connect cluster: " + response.getName());
      System.out.println("Creation time (epoch seconds): " + response.getCreateTime().getSeconds());
      System.out.println("Kafka cluster: " + response.getKafkaCluster());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END managedkafka_v1_managedkafkaconnect_connectcluster_get]