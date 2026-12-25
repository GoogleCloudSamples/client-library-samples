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

// [START sqladmin_v1_sqlinstancesservice_import]
import com.google.cloud.sql.v1.ImportContext;
import com.google.cloud.sql.v1.InstancesImportRequest;
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlFileType;
import com.google.cloud.sql.v1.SqlInstancesImportRequest;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import java.io.IOException;

public class Import {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String gcsUri = "gs://example-bucket/sqldump.sql.gz";
    import_(projectId, instanceId, gcsUri);
  }

  // Imports data into a Cloud SQL instance from a SQL dump file in Cloud Storage.
  public static void import_(String projectId, String instanceId, String gcsUri)
      throws IOException {
    try (SqlInstancesServiceClient client =
        SqlInstancesServiceClient.create(
            SqlInstancesServiceSettings.newHttpJsonBuilder().build())) {
      // Configure the import context with the Cloud Storage URI and target database.
      ImportContext importContext =
          ImportContext.newBuilder()
              .setFileType(SqlFileType.SQL)
              .setUri(gcsUri)
              .setDatabase("example-database")
              .build();

      InstancesImportRequest instancesImportRequest =
          InstancesImportRequest.newBuilder()
              .setImportContext(importContext)
              .build();

      SqlInstancesImportRequest request =
          SqlInstancesImportRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(instancesImportRequest)
              .build();

      Operation response = client.import_(request);

      System.out.printf("Operation name: %s%n", response.getName());
      System.out.printf("Operation status: %s%n", response.getStatus());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_import]