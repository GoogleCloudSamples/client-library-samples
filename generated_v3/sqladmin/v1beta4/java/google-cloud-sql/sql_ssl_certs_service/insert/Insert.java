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

// [START sqladmin_v1beta4_sqlsslcertsservice_insert]
import com.google.cloud.sql.v1beta4.SslCertsInsertRequest;
import com.google.cloud.sql.v1beta4.SslCertsInsertResponse;
import com.google.cloud.sql.v1beta4.SqlSslCertsInsertRequest;
import com.google.cloud.sql.v1beta4.SqlSslCertsServiceClient;
import com.google.cloud.sql.v1beta4.SqlSslCertsServiceSettings;
import java.io.IOException;

public class Insert {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    insert(projectId, instanceId);
  }

  public static void insert(String projectId, String instanceId) throws IOException {
    try (SqlSslCertsServiceClient client =
        SqlSslCertsServiceClient.create(
            SqlSslCertsServiceSettings.newHttpJsonBuilder().build())) {
      SslCertsInsertRequest body =
          SslCertsInsertRequest.newBuilder()
              .setCommonName("example-client-cert")
              .build();

      SqlSslCertsInsertRequest request =
          SqlSslCertsInsertRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      // Retain the private key upon creation because Cloud SQL cannot retrieve it again.
      SslCertsInsertResponse response = client.insert(request);

      System.out.println(
          "Created SSL certificate: " + response.getClientCert().getCertInfo().getCommonName());
      System.out.println(
          "Certificate SHA1 fingerprint: "
              + response.getClientCert().getCertInfo().getSha1Fingerprint());
    }
  }
}
// [END sqladmin_v1beta4_sqlsslcertsservice_insert]