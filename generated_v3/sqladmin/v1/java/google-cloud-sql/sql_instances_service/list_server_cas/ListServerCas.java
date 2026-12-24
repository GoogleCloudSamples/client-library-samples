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

// [START sqladmin_v1_sqlinstancesservice_servercas_list]
import com.google.cloud.sql.v1.InstancesListServerCasResponse;
import com.google.cloud.sql.v1.SqlInstancesListServerCasRequest;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1.SslCert;
import java.io.IOException;

public class ListServerCas {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    listServerCas(projectId, instanceId);
  }

  // Lists all trusted Certificate Authorities (CAs) for the specified Cloud SQL instance.
  public static void listServerCas(String projectId, String instanceId) throws IOException {
    // Initialize the client with HTTP/JSON transport. The client uses
    // Application Default Credentials (ADC) by default.
    SqlInstancesServiceSettings settings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesListServerCasRequest request =
          SqlInstancesListServerCasRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      InstancesListServerCasResponse response = client.listServerCas(request);

      System.out.println("Active CA Version: " + response.getActiveVersion());
      for (SslCert cert : response.getCertsList()) {
        System.out.printf(
            "CA Common Name: %s, SHA1 Fingerprint: %s%n",
            cert.getCommonName(), cert.getSha1Fingerprint());
      }
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_servercas_list]