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

// [START sqladmin_v1_sqlsslcertsservice_get]
import com.google.cloud.sql.v1.SqlSslCertsGetRequest;
import com.google.cloud.sql.v1.SqlSslCertsServiceClient;
import com.google.cloud.sql.v1.SqlSslCertsServiceSettings;
import com.google.cloud.sql.v1.SslCert;
import java.io.IOException;

public class Get {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String sha1Fingerprint = "example-sha1-fingerprint";
    get(projectId, instanceId, sha1Fingerprint);
  }

  // Retrieves details of an SSL certificate for a Cloud SQL instance.
  public static void get(String projectId, String instanceId, String sha1Fingerprint)
      throws IOException {
    SqlSslCertsServiceSettings settings = SqlSslCertsServiceSettings.newHttpJsonBuilder().build();
    try (SqlSslCertsServiceClient client = SqlSslCertsServiceClient.create(settings)) {
      SqlSslCertsGetRequest request =
          SqlSslCertsGetRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setSha1Fingerprint(sha1Fingerprint)
              .build();

      SslCert response = client.get(request);

      System.out.println("Retrieved SSL certificate details:");
      System.out.println("Common Name: " + response.getCommonName());
      System.out.println("SHA-1 Fingerprint: " + response.getSha1Fingerprint());
      System.out.println("Expiration Time: " + response.getExpirationTime());
    }
  }
}
// [END sqladmin_v1_sqlsslcertsservice_get]