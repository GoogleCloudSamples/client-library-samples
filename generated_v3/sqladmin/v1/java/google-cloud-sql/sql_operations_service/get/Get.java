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

// [START sqladmin_v1_sqloperationsservice_get]
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlOperationsGetRequest;
import com.google.cloud.sql.v1.SqlOperationsServiceClient;
import com.google.cloud.sql.v1.SqlOperationsServiceSettings;
import java.io.IOException;

public class Get {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String operationId = "example-operation-id";
    get(projectId, operationId);
  }

  // Retrieves details of a specific Cloud SQL operation.
  public static void get(String projectId, String operationId) throws IOException {
    SqlOperationsServiceSettings settings =
        SqlOperationsServiceSettings.newHttpJsonBuilder().build();
    try (SqlOperationsServiceClient client = SqlOperationsServiceClient.create(settings)) {
      SqlOperationsGetRequest request =
          SqlOperationsGetRequest.newBuilder()
              .setProject(projectId)
              .setOperation(operationId)
              .build();

      Operation operation = client.get(request);

      System.out.println("Operation Name: " + operation.getName());
      System.out.println("Operation Status: " + operation.getStatus());
      System.out.println("Operation Type: " + operation.getOperationType());
    }
  }
}
// [END sqladmin_v1_sqloperationsservice_get]