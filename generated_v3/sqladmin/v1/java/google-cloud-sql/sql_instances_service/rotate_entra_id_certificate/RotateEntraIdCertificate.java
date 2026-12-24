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

// [START sqladmin_v1_sqlinstancesservice_rotate_entra_id_certificate]
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlInstancesRotateEntraIdCertificateRequest;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1.SqlOperationsGetRequest;
import com.google.cloud.sql.v1.SqlOperationsServiceClient;
import com.google.cloud.sql.v1.SqlOperationsServiceSettings;
import java.util.concurrent.TimeUnit;

public class RotateEntraIdCertificate {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String instanceId = "example-instance_id";
    rotateEntraIdCertificate(projectId, instanceId);
  }

  /** Rotates the Microsoft Entra ID certificate for a Cloud SQL instance. */
  public static void rotateEntraIdCertificate(String projectId, String instanceId)
      throws Exception {
    try (SqlInstancesServiceClient client =
        SqlInstancesServiceClient.create(
            SqlInstancesServiceSettings.newHttpJsonBuilder().build())) {
      SqlInstancesRotateEntraIdCertificateRequest request =
          SqlInstancesRotateEntraIdCertificateRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      Operation response = client.rotateEntraIdCertificate(request);

      // Certificate rotation is a long-running operation; poll until it completes.
      long deadlineMillis = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(15);
      try (SqlOperationsServiceClient operationsClient =
          SqlOperationsServiceClient.create(
              SqlOperationsServiceSettings.newHttpJsonBuilder().build())) {
        while (!"DONE".equals(response.getStatus().name())) {
          if (System.currentTimeMillis() > deadlineMillis) {
            throw new RuntimeException("Timed out waiting for operation: " + response.getName());
          }
          TimeUnit.SECONDS.sleep(5);
          response =
              operationsClient.get(
                  SqlOperationsGetRequest.newBuilder()
                      .setProject(projectId)
                      .setOperation(response.getName())
                      .build());
        }
      }

      if (response.hasError()) {
        throw new RuntimeException("Operation failed: " + response.getError());
      }

      System.out.println("Rotated Entra ID certificate for instance: " + instanceId);
      System.out.println("Operation status: " + response.getStatus());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_rotate_entra_id_certificate]