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

// [START sqladmin_v1_sqloperationsservice_list]
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.OperationsListResponse;
import com.google.cloud.sql.v1.SqlOperationsListRequest;
import com.google.cloud.sql.v1.SqlOperationsServiceClient;
import com.google.cloud.sql.v1.SqlOperationsServiceSettings;
import java.io.IOException;

public class List {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    list(projectId, instanceId);
  }

  // Lists operations performed on a specified Cloud SQL instance.
  public static void list(String projectId, String instanceId) throws IOException {
    SqlOperationsServiceSettings settings =
        SqlOperationsServiceSettings.newHttpJsonBuilder().build();
    try (SqlOperationsServiceClient client = SqlOperationsServiceClient.create(settings)) {
      SqlOperationsListRequest request =
          SqlOperationsListRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      OperationsListResponse response = client.list(request);
      for (Operation operation : response.getItemsList()) {
        System.out.printf("Operation: %s, Status: %s%n", operation.getName(), operation.getStatus());
      }
    }
  }
}
// [END sqladmin_v1_sqloperationsservice_list]