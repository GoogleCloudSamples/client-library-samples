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

package com.google.cloud.bigqueryconnection.v1;

// [START bigqueryconnection_v1_connectionservice_connections_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.connection.v1.Connection;
import com.google.cloud.bigquery.connection.v1.ListConnectionsRequest;
import com.google.cloud.bigqueryconnection.v1.ConnectionServiceClient;
import java.io.IOException;

public class ListConnections {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listConnections(projectId, locationId);
  }

  public static void listConnections(String projectId, String locationId) throws IOException {
    try (ConnectionServiceClient client = ConnectionServiceClient.create()) {
      int pageSize = 10;
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ListConnectionsRequest request =
          ListConnectionsRequest.newBuilder()
              .setParent(parent)
              .setPageSize(pageSize)
              .build();

      for (Connection connection : client.listConnections(request).iterateAll()) {
        System.out.println("Connection name: " + connection.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListConnections request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END bigqueryconnection_v1_connectionservice_connections_list]