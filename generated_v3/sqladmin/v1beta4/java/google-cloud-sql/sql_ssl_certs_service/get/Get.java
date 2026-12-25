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

// [START sqladmin_v1beta4_sqlsslcertsservice_get]
import com.google.cloud.sql.v1beta4.SqlSslCertsGetRequest;
import com.google.cloud.sql.v1beta4.SqlSslCertsServiceClient;
import com.google.cloud.sql.v1beta4.SqlSslCertsServiceSettings;
import com.google.cloud.sql.v1beta4.SslCert;

public class Get {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String sslCertId = "example-ssl-cert-id";
    get(projectId, instanceId, sslCertId);
  }

  public static void get(String projectId, String instanceId, String sslCertId) throws Exception {
    try (SqlSslCertsServiceClient client =
        SqlSslCertsServiceClient.create(
            SqlSslCertsServiceSettings.newHttpJsonBuilder().build())) {
      SqlSslCertsGetRequest request =
          SqlSslCertsGetRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setSha1Fingerprint(sslCertId)
              .build();

      SslCert response = client.get(request);
      System.out.println("Common name: " + response.getCommonName());
      System.out.println("SHA-1 fingerprint: " + response.getSha1Fingerprint());
    }
  }
}
// [END sqladmin_v1beta4_sqlsslcertsservice_get]