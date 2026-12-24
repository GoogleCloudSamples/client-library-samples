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

// [START managedkafka_v1_managedkafka_clusters_list]
import com.google.cloud.managedkafka.v1.Cluster;
import com.google.cloud.managedkafka.v1.LocationName;
import com.google.cloud.managedkafka.v1.ManagedKafkaClient;
import java.io.IOException;

public class ListClusters {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    listClusters(projectId, locationId);
  }

  public static void listClusters(String projectId, String locationId) throws Exception {
    try (ManagedKafkaClient client = ManagedKafkaClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();
      for (Cluster cluster : client.listClusters(parent).iterateAll()) {
        System.out.println("Cluster name: " + cluster.getName());
      }
    }
  }
}
// [END managedkafka_v1_managedkafka_clusters_list]