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

// [START managedkafka_v1_managedkafkaconnect_stop_connector]
import com.google.cloud.managedkafka.v1.ConnectorName;
import com.google.cloud.managedkafka.v1.ManagedKafkaConnectClient;
import com.google.cloud.managedkafka.v1.StopConnectorRequest;
import com.google.cloud.managedkafka.v1.StopConnectorResponse;

public class StopConnector {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String connectClusterId = "example-connect-cluster-id";
    String connectorId = "example-connector-id";
    stopConnector(projectId, locationId, connectClusterId, connectorId);
  }

  public static void stopConnector(
      String projectId, String locationId, String connectClusterId, String connectorId)
      throws Exception {
    try (ManagedKafkaConnectClient client = ManagedKafkaConnectClient.create()) {
      String name =
          ConnectorName.of(projectId, locationId, connectClusterId, connectorId).toString();
      StopConnectorRequest request = StopConnectorRequest.newBuilder().setName(name).build();
      StopConnectorResponse response = client.stopConnector(request);
      System.out.println("Stopped connector: " + name);
    }
  }
}
// [END managedkafka_v1_managedkafkaconnect_stop_connector]