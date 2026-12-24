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

package com.google.cloud.sqladmin.v1beta4;

// [START sqladmin_v1beta4_sqlinstancesservice_import]
import com.google.cloud.sql.v1beta4.ImportContext;
import com.google.cloud.sql.v1beta4.InstancesImportRequest;
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.SqlFileType;
import com.google.cloud.sql.v1beta4.SqlInstancesImportRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import java.io.IOException;

public class Import {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String bucketName = "example-bucket";
    import_(projectId, instanceId, bucketName);
  }

  /** Imports data from a Cloud Storage SQL dump file into a Cloud SQL instance. */
  public static void import_(String projectId, String instanceId, String bucketName)
      throws IOException {
    SqlInstancesServiceSettings settings = SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      // The Cloud SQL instance service account requires Storage Object Viewer permissions
      // on the Cloud Storage bucket and object.
      ImportContext importContext =
          ImportContext.newBuilder()
              .setUri("gs://" + bucketName + "/dump.sql")
              .setDatabase("example_db")
              .setFileType(SqlFileType.SQL)
              .build();

      InstancesImportRequest body =
          InstancesImportRequest.newBuilder()
              .setImportContext(importContext)
              .build();

      SqlInstancesImportRequest request =
          SqlInstancesImportRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      Operation response = client.import_(request);
      System.out.println("Operation ID: " + response.getName());
      System.out.println("Operation Type: " + response.getOperationType());
      System.out.println("Status: " + response.getStatus());
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_import]