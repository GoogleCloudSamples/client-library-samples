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

// [START managedkafka_v1_managedkafkaconnect_pause_connector]
import com.google.cloud.managedkafka.v1.ConnectorName;
import com.google.cloud.managedkafka.v1.ManagedKafkaConnectClient;
import com.google.cloud.managedkafka.v1.PauseConnectorResponse;
import java.io.IOException;

public class PauseConnector {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String connectClusterId = "example-connect_cluster_id";
    String connectorId = "example-connector_id";
    pauseConnector(projectId, locationId, connectClusterId, connectorId);
  }

  /** Pauses a Managed Service for Apache Kafka Connect connector and its tasks. */
  public static void pauseConnector(
      String projectId, String locationId, String connectClusterId, String connectorId)
      throws IOException {
    try (ManagedKafkaConnectClient client = ManagedKafkaConnectClient.create()) {
      String name =
          ConnectorName.of(projectId, locationId, connectClusterId, connectorId).toString();
      PauseConnectorResponse response = client.pauseConnector(name);
      System.out.println("Paused connector: " + name);
    }
  }
}
// [END managedkafka_v1_managedkafkaconnect_pause_connector]