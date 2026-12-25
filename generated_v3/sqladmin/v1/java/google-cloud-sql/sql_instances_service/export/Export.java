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

// [START sqladmin_v1_sqlinstancesservice_export]
import com.google.cloud.sql.v1.ExportContext;
import com.google.cloud.sql.v1.InstancesExportRequest;
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlFileType;
import com.google.cloud.sql.v1.SqlInstancesExportRequest;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import java.io.IOException;

public class Export {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String bucketName = "example-bucket";
    export(projectId, instanceId, bucketName);
  }

  // Exports data from a Cloud SQL instance to a Cloud Storage bucket as a SQL dump.
  public static void export(String projectId, String instanceId, String bucketName)
      throws IOException {
    SqlInstancesServiceSettings settings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      ExportContext exportContext =
          ExportContext.newBuilder()
              .setUri("gs://" + bucketName + "/sqldump.sql")
              .setFileType(SqlFileType.SQL)
              .build();

      InstancesExportRequest body =
          InstancesExportRequest.newBuilder()
              .setExportContext(exportContext)
              .build();

      SqlInstancesExportRequest request =
          SqlInstancesExportRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      Operation response = client.export(request);
      System.out.println("Export operation initiated: " + response.getName());
      System.out.println("Operation status: " + response.getStatus());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_export]