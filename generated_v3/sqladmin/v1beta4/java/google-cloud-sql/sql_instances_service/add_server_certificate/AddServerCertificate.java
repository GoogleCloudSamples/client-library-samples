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

// [START sqladmin_v1beta4_sqlinstancesservice_add_server_certificate]
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.SqlInstancesAddServerCertificateRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import java.io.IOException;

public class AddServerCertificate {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    addServerCertificate(projectId, instanceId);
  }

  /** Adds a new server certificate to a Cloud SQL instance configured with CAS server CA. */
  public static void addServerCertificate(String projectId, String instanceId) throws IOException {
    SqlInstancesServiceSettings settings = SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesAddServerCertificateRequest request =
          SqlInstancesAddServerCertificateRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      Operation operation = client.addServerCertificate(request);

      System.out.printf("Operation name: %s%n", operation.getName());
      System.out.printf("Operation status: %s%n", operation.getStatus());
      System.out.printf("Target ID: %s%n", operation.getTargetId());
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_add_server_certificate]