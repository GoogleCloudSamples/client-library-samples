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

package com.google.cloud.sql.v1;

// [START sqladmin_v1_sqlinstancesservice_add_server_certificate]
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlInstancesAddServerCertificateRequest;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import java.io.IOException;

public class AddServerCertificate {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    addServerCertificate(projectId, instanceId);
  }

  // Prepares the Cloud SQL instance for certificate rotation by adding a new server certificate.
  public static void addServerCertificate(String projectId, String instanceId) throws IOException {
    // Initialize the client with HTTP/JSON transport; reuse it for subsequent requests.
    SqlInstancesServiceSettings settings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesAddServerCertificateRequest request =
          SqlInstancesAddServerCertificateRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      Operation response = client.addServerCertificate(request);
      System.out.printf("Operation name: %s%n", response.getName());
      System.out.printf("Operation status: %s%n", response.getStatus());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_add_server_certificate]