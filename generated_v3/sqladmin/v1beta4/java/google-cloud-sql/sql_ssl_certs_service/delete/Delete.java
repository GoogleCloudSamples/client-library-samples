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

// [START sqladmin_v1beta4_sqlsslcertsservice_delete]
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.SqlSslCertsDeleteRequest;
import com.google.cloud.sql.v1beta4.SqlSslCertsServiceClient;
import com.google.cloud.sql.v1beta4.SqlSslCertsServiceSettings;
import java.io.IOException;

public class Delete {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String sslCertId = "example-ssl-cert-id";
    delete(projectId, instanceId, sslCertId);
  }

  // Deletes an SSL certificate from a Cloud SQL instance using its SHA-1 fingerprint.
  public static void delete(String projectId, String instanceId, String sslCertId)
      throws IOException {
    // Initialize the client using Application Default Credentials (ADC).
    try (SqlSslCertsServiceClient client =
        SqlSslCertsServiceClient.create(
            SqlSslCertsServiceSettings.newHttpJsonBuilder().build())) {
      SqlSslCertsDeleteRequest request =
          SqlSslCertsDeleteRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setSha1Fingerprint(sslCertId)
              .build();

      Operation response = client.delete(request);
      System.out.println("Operation status: " + response.getStatus());
      System.out.println("Operation name: " + response.getName());
    }
  }
}
// [END sqladmin_v1beta4_sqlsslcertsservice_delete]