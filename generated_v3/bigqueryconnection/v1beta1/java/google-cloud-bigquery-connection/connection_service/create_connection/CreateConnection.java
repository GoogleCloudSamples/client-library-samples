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

package com.google.cloud.bigquery.connection.v1beta1;

// [START bigqueryconnection_v1beta1_connectionservice_connection_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.bigquery.connection.v1beta1.ConnectionProto.CloudSqlCredential;
import com.google.cloud.bigquery.connection.v1beta1.ConnectionProto.CloudSqlProperties;
import com.google.cloud.bigquery.connection.v1beta1.ConnectionProto.Connection;
import com.google.cloud.bigquery.connection.v1beta1.ConnectionServiceClient;
import java.io.IOException;

public class CreateConnection {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String connectionId = "example-connection-id";
    createConnection(projectId, locationId, connectionId);
  }

  public static void createConnection(String projectId, String locationId, String connectionId)
      throws Exception {
    try (ConnectionServiceClient client = ConnectionServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      CloudSqlCredential credential =
          CloudSqlCredential.newBuilder()
              .setUsername("example-username")
              .setPassword("example-password")
              .build();

      CloudSqlProperties cloudSql =
          CloudSqlProperties.newBuilder()
              .setInstanceId(String.format("%s:%s:example-instance", projectId, locationId))
              .setDatabase("example-database")
              .setType(CloudSqlProperties.DatabaseType.POSTGRES)
              .setCredential(credential)
              .build();

      Connection connection =
          Connection.newBuilder()
              .setFriendlyName("Example Connection")
              .setDescription("Example connection description")
              .setCloudSql(cloudSql)
              .build();

      Connection response = client.createConnection(parent, connection, connectionId);
      System.out.println("Connection created successfully: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Verify that the connection ID is unique: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateConnection request failed for connection "
              + connectionId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize ConnectionServiceClient: " + e.getMessage());
    }
  }
}
// [END bigqueryconnection_v1beta1_connectionservice_connection_create]