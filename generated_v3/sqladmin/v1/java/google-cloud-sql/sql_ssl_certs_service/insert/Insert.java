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

// [START sqladmin_v1_sqlsslcertsservice_insert]
import com.google.cloud.sql.v1.SqlSslCertsInsertRequest;
import com.google.cloud.sql.v1.SqlSslCertsServiceClient;
import com.google.cloud.sql.v1.SqlSslCertsServiceSettings;
import com.google.cloud.sql.v1.SslCertsInsertRequest;
import com.google.cloud.sql.v1.SslCertsInsertResponse;
import java.io.IOException;

public class Insert {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    insert(projectId, instanceId);
  }

  /** Creates a client SSL certificate for a Cloud SQL instance. */
  public static void insert(String projectId, String instanceId) throws IOException {
    SqlSslCertsServiceSettings settings = SqlSslCertsServiceSettings.newHttpJsonBuilder().build();
    try (SqlSslCertsServiceClient client = SqlSslCertsServiceClient.create(settings)) {
      // The newly created certificate is not usable until the instance is restarted.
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

      SslCertsInsertResponse response = client.insert(request);

      System.out.printf("Operation: %s%n", response.getOperation().getName());
      if (response.hasClientCert() && response.getClientCert().hasCertInfo()) {
        System.out.printf(
            "Certificate common name: %s%n",
            response.getClientCert().getCertInfo().getCommonName());
      }
    }
  }
}
// [END sqladmin_v1_sqlsslcertsservice_insert]