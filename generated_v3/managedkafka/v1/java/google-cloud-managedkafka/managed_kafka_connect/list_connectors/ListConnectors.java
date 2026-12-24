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

// [START managedkafka_v1_managedkafkaconnect_connectors_list]
import com.google.cloud.managedkafka.v1.ConnectClusterName;
import com.google.cloud.managedkafka.v1.Connector;
import com.google.cloud.managedkafka.v1.ManagedKafkaConnectClient;
import java.io.IOException;

public class ListConnectors {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String connectClusterId = "example-connect-cluster-id";
    listConnectors(projectId, locationId, connectClusterId);
  }

  public static void listConnectors(String projectId, String locationId, String connectClusterId)
      throws IOException {
    try (ManagedKafkaConnectClient client = ManagedKafkaConnectClient.create()) {
      String parent = ConnectClusterName.of(projectId, locationId, connectClusterId).toString();
      for (Connector connector : client.listConnectors(parent).iterateAll()) {
        System.out.println("Connector name: " + connector.getName());
      }
    }
  }
}
// [END managedkafka_v1_managedkafkaconnect_connectors_list]