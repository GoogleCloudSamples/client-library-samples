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

// [START managedkafka_v1_managedkafkaconnect_connector_update]
import com.google.cloud.managedkafka.v1.Connector;
import com.google.cloud.managedkafka.v1.ConnectorName;
import com.google.cloud.managedkafka.v1.ManagedKafkaConnectClient;
import com.google.cloud.managedkafka.v1.ManagedKafkaConnectSettings;
import com.google.cloud.managedkafka.v1.TaskRetryPolicy;
import com.google.cloud.managedkafka.v1.UpdateConnectorRequest;
import com.google.protobuf.Duration;
import com.google.protobuf.FieldMask;

public class UpdateConnector {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String connectClusterId = "example-connect-cluster-id";
    String connectorId = "example-connector-id";
    updateConnector(projectId, locationId, connectClusterId, connectorId);
  }

  /** Updates the task restart policy of an existing Managed Kafka Connect connector. */
  public static void updateConnector(
      String projectId, String locationId, String connectClusterId, String connectorId)
      throws Exception {
    // Initialize the client inside try-with-resources for automatic resource cleanup.
    try (ManagedKafkaConnectClient client =
        ManagedKafkaConnectClient.create(
            ManagedKafkaConnectSettings.newHttpJsonBuilder().build())) {
      String connectorName =
          ConnectorName.of(projectId, locationId, connectClusterId, connectorId).toString();
      Connector existing = client.getConnector(connectorName);
      FieldMask updateMask =
          FieldMask.newBuilder().addPaths("configs").addPaths("task_restart_policy").build();
      Connector connector =
          Connector.newBuilder()
              .setName(connectorName)
              .putAllConfigs(existing.getConfigsMap())
              .setTaskRestartPolicy(
                  TaskRetryPolicy.newBuilder()
                      .setMinimumBackoff(Duration.newBuilder().setSeconds(60).build())
                      .setMaximumBackoff(Duration.newBuilder().setSeconds(1800).build())
                      .build())
              .build();

      UpdateConnectorRequest request =
          UpdateConnectorRequest.newBuilder()
              .setConnector(connector)
              .setUpdateMask(updateMask)
              .build();

      Connector response = client.updateConnector(request);
      System.out.println("Updated connector: " + response.getName());
      System.out.println("State: " + response.getState());
    }
  }
}
// [END managedkafka_v1_managedkafkaconnect_connector_update]