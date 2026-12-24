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

// [START sqladmin_v1beta4_sqloperationsservice_list]
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.SqlOperationsListRequest;
import com.google.cloud.sql.v1beta4.SqlOperationsServiceClient;
import com.google.cloud.sql.v1beta4.SqlOperationsServiceSettings;
import java.io.IOException;

public class List {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    list(projectId, instanceId);
  }

  // Lists operations for a Cloud SQL instance in the specified project.
  public static void list(String projectId, String instanceId) throws IOException {
    try (SqlOperationsServiceClient client =
        SqlOperationsServiceClient.create(
            SqlOperationsServiceSettings.newHttpJsonBuilder().build())) {
      SqlOperationsListRequest.Builder requestBuilder =
          SqlOperationsListRequest.newBuilder().setProject(projectId);

      if (instanceId != null && !instanceId.isEmpty()) {
        requestBuilder.setInstance(instanceId);
      }

      SqlOperationsListRequest request = requestBuilder.build();

      for (Operation operation : client.list(request).getItemsList()) {
        System.out.printf("Operation Name: %s%n", operation.getName());
        System.out.printf("Status: %s%n", operation.getStatus());
        System.out.printf("Type: %s%n", operation.getOperationType());
      }
    }
  }
}
// [END sqladmin_v1beta4_sqloperationsservice_list]