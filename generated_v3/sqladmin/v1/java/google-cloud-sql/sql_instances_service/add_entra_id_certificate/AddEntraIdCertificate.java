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

package com.google.cloud.sqladmin.v1;

// [START sqladmin_v1_sqlinstancesservice_add_entra_id_certificate]
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlInstancesAddEntraIdCertificateRequest;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import java.io.IOException;

public class AddEntraIdCertificate {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    addEntraIdCertificate(projectId, instanceId);
  }

  // Adds a new Microsoft Entra ID certificate to a Cloud SQL instance.
  public static void addEntraIdCertificate(String projectId, String instanceId) throws IOException {
    // Initialize HTTP/JSON client using Application Default Credentials
    SqlInstancesServiceSettings settings = SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesAddEntraIdCertificateRequest request =
          SqlInstancesAddEntraIdCertificateRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      Operation response = client.addEntraIdCertificate(request);
      System.out.println("Operation name: " + response.getName());
      System.out.println("Operation status: " + response.getStatus());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_add_entra_id_certificate]