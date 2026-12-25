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

// [START managedkafka_v1_managedkafka_cluster_delete]
import com.google.cloud.managedkafka.v1.ClusterName;
import com.google.cloud.managedkafka.v1.ManagedKafkaClient;

public class DeleteCluster {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String clusterId = "example-cluster-id";
    deleteCluster(projectId, locationId, clusterId);
  }

  /** Deletes an Apache Kafka cluster in the specified project and location. */
  public static void deleteCluster(String projectId, String locationId, String clusterId)
      throws Exception {
    try (ManagedKafkaClient client = ManagedKafkaClient.create()) {
      String name = ClusterName.of(projectId, locationId, clusterId).toString();
      String operationName = client.deleteClusterAsync(name).getName();
      System.out.println("Deleted cluster: " + name);
      System.out.println("Operation: " + operationName);
    }
  }
}
// [END managedkafka_v1_managedkafka_cluster_delete]