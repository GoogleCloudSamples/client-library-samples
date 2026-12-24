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

// [START sqladmin_v1beta4_sqloperationsservice_cancel]
import com.google.cloud.sql.v1beta4.SqlOperationsCancelRequest;
import com.google.cloud.sql.v1beta4.SqlOperationsServiceClient;
import com.google.cloud.sql.v1beta4.SqlOperationsServiceSettings;
import java.io.IOException;

public class Cancel {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String operationId = "example-operation-id";
    cancel(projectId, operationId);
  }

  // Cancels an active Cloud SQL operation.
  public static void cancel(String projectId, String operationId) throws IOException {
    SqlOperationsServiceSettings settings =
        SqlOperationsServiceSettings.newHttpJsonBuilder().build();
    try (SqlOperationsServiceClient client = SqlOperationsServiceClient.create(settings)) {
      SqlOperationsCancelRequest request =
          SqlOperationsCancelRequest.newBuilder()
              .setProject(projectId)
              .setOperation(operationId)
              .build();

      client.cancel(request);
      System.out.printf("Operation cancellation requested for: %s%n", operationId);
    }
  }
}
// [END sqladmin_v1beta4_sqloperationsservice_cancel]