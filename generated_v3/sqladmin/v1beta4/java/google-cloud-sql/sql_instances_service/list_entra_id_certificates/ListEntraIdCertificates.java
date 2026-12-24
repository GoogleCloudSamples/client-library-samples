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

// [START sqladmin_v1beta4_sqlinstancesservice_entraidcertificates_list]
import com.google.cloud.sql.v1beta4.InstancesListEntraIdCertificatesResponse;
import com.google.cloud.sql.v1beta4.SqlInstancesListEntraIdCertificatesRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1beta4.SslCert;
import java.io.IOException;

public class ListEntraIdCertificates {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    listEntraIdCertificates(projectId, instanceId);
  }

  public static void listEntraIdCertificates(String projectId, String instanceId)
      throws IOException {
    // Initialize the client to interact with the Cloud SQL Admin API using Application Default Credentials.
    SqlInstancesServiceSettings settings = SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      // Build the request to list Microsoft Entra ID certificates for the specified Cloud SQL instance.
      SqlInstancesListEntraIdCertificatesRequest request =
          SqlInstancesListEntraIdCertificatesRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      InstancesListEntraIdCertificatesResponse response = client.listEntraIdCertificates(request);

      System.out.printf("Found %d Microsoft Entra ID certificate(s).%n", response.getCertsCount());
      for (SslCert cert : response.getCertsList()) {
        System.out.printf("Certificate common name: %s%n", cert.getCommonName());
        System.out.printf("SHA-1 fingerprint: %s%n", cert.getSha1Fingerprint());
      }
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_entraidcertificates_list]