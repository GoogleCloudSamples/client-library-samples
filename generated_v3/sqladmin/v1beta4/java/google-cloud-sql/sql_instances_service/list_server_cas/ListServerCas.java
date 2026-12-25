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

// [START sqladmin_v1beta4_sqlinstancesservice_servercas_list]
import com.google.cloud.sql.v1beta4.InstancesListServerCasResponse;
import com.google.cloud.sql.v1beta4.SqlInstancesListServerCasRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1beta4.SslCert;
import java.io.IOException;

public class ListServerCas {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    listServerCas(projectId, instanceId);
  }

  // Retrieve server Certificate Authorities to inspect SSL/TLS certificates.
  public static void listServerCas(String projectId, String instanceId) throws IOException {
    SqlInstancesServiceSettings settings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesListServerCasRequest request =
          SqlInstancesListServerCasRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      InstancesListServerCasResponse response = client.listServerCas(request);
      System.out.printf("Active CA Version: %s%n", response.getActiveVersion());
      for (SslCert cert : response.getCertsList()) {
        System.out.printf("Common Name: %s%n", cert.getCommonName());
        System.out.printf("SHA-1 Fingerprint: %s%n", cert.getSha1Fingerprint());
        System.out.printf("Expiration Time: %s%n", cert.getExpirationTime());
      }
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_servercas_list]