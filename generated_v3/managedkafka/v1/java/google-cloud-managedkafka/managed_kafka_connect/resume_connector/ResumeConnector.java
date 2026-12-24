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

// [START managedkafka_v1_managedkafkaconnect_resume_connector]
import com.google.cloud.managedkafka.v1.ConnectorName;
import com.google.cloud.managedkafka.v1.ManagedKafkaConnectClient;
import com.google.cloud.managedkafka.v1.ResumeConnectorRequest;
import com.google.cloud.managedkafka.v1.ResumeConnectorResponse;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ResumeConnector {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String connectClusterId = "example-connect_cluster_id";
    String connectorId = "example-connector_id";
    resumeConnector(projectId, locationId, connectClusterId, connectorId);
  }

  /** Resumes a paused Kafka Connect connector and its tasks. */
  public static void resumeConnector(
      String projectId, String locationId, String connectClusterId, String connectorId)
      throws Exception {
    try (ManagedKafkaConnectClient client = ManagedKafkaConnectClient.create()) {
      String name =
          ConnectorName.of(projectId, locationId, connectClusterId, connectorId).toString();
      ResumeConnectorRequest request =
          ResumeConnectorRequest.newBuilder().setName(name).build();
      ResumeConnectorResponse response = client.resumeConnector(request);
      System.out.println("Resumed connector: " + name);
    }
  }
}
// [END managedkafka_v1_managedkafkaconnect_resume_connector]