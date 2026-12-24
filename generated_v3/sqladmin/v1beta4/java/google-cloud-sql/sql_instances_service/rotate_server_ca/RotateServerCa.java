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

package com.google.cloud.sql.v1beta4;

// [START sqladmin_v1beta4_sqlinstancesservice_rotate_server_ca]
import com.google.cloud.sql.v1beta4.InstancesRotateServerCaRequest;
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.RotateServerCaContext;
import com.google.cloud.sql.v1beta4.SqlInstancesRotateServerCaRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import java.io.IOException;

public class RotateServerCa {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    rotateServerCa(projectId, instanceId);
  }

  // Rotates the server certificate authority (CA) to the most recently added CA version.
  public static void rotateServerCa(String projectId, String instanceId) throws IOException {
    SqlInstancesServiceSettings settings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      // Leave nextVersion unset to rotate to the most recently added CA version.
      InstancesRotateServerCaRequest body =
          InstancesRotateServerCaRequest.newBuilder()
              .setRotateServerCaContext(RotateServerCaContext.newBuilder().build())
              .build();

      SqlInstancesRotateServerCaRequest request =
          SqlInstancesRotateServerCaRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      Operation response = client.rotateServerCa(request);
      System.out.println("Rotated server CA. Operation name: " + response.getName());
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_rotate_server_ca]