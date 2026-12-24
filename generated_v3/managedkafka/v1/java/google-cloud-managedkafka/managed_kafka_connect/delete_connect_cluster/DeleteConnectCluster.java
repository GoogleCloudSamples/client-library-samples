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

// [START managedkafka_v1_managedkafkaconnect_connectcluster_delete]
import com.google.cloud.managedkafka.v1.ConnectClusterName;
import com.google.cloud.managedkafka.v1.ManagedKafkaConnectClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteConnectCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String connectClusterId = "example-connect_cluster_id";
    deleteConnectCluster(projectId, locationId, connectClusterId);
  }

  /** Deletes an existing Managed Service for Apache Kafka Connect cluster. */
  public static void deleteConnectCluster(
      String projectId, String locationId, String connectClusterId) throws Exception {
    try (ManagedKafkaConnectClient client = ManagedKafkaConnectClient.create()) {
      String name = ConnectClusterName.of(projectId, locationId, connectClusterId).toString();
      // DeleteConnectCluster is a long-running operation; wait for it to complete.
      client.deleteConnectClusterAsync(name).get();
      System.out.printf("Deleted Connect cluster: %s%n", name);
    }
  }
}
// [END managedkafka_v1_managedkafkaconnect_connectcluster_delete]