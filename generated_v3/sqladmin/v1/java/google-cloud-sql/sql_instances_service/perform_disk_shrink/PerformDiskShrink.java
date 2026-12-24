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

// [START sqladmin_v1_sqlinstancesservice_perform_disk_shrink]
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.PerformDiskShrinkContext;
import com.google.cloud.sql.v1.SqlInstancesPerformDiskShrinkRequest;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1.SqlOperationsGetRequest;
import com.google.cloud.sql.v1.SqlOperationsServiceClient;
import com.google.cloud.sql.v1.SqlOperationsServiceSettings;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class PerformDiskShrink {

  public static void main(String[] args)
      throws IOException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    performDiskShrink(projectId, instanceId);
  }

  // Performs a disk shrink operation on a Cloud SQL instance.
  public static void performDiskShrink(String projectId, String instanceId)
      throws IOException, InterruptedException, TimeoutException {
    SqlInstancesServiceSettings instancesSettings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    SqlOperationsServiceSettings operationsSettings =
        SqlOperationsServiceSettings.newHttpJsonBuilder().build();

    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(instancesSettings);
        SqlOperationsServiceClient operationsClient =
            SqlOperationsServiceClient.create(operationsSettings)) {
      // Target size must be greater than or equal to the minimal target size supported by the
      // instance.
      PerformDiskShrinkContext body =
          PerformDiskShrinkContext.newBuilder().setTargetSizeGb(100L).build();
      SqlInstancesPerformDiskShrinkRequest request =
          SqlInstancesPerformDiskShrinkRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      Operation operation = client.performDiskShrink(request);

      long deadlineNanos = System.nanoTime() + TimeUnit.MINUTES.toNanos(10);
      while (operation.getStatus() != Operation.SqlOperationStatus.DONE) {
        if (System.nanoTime() > deadlineNanos) {
          throw new TimeoutException(
              "Timed out waiting for disk shrink operation: " + operation.getName());
        }
        Thread.sleep(5000L);
        operation =
            operationsClient.get(
                SqlOperationsGetRequest.newBuilder()
                    .setProject(projectId)
                    .setOperation(operation.getName())
                    .build());
      }

      if (operation.hasError() && operation.getError().getErrorsCount() > 0) {
        throw new IOException(
            "Disk shrink operation failed: " + operation.getError().getErrors(0).getMessage());
      }

      System.out.printf("Operation name: %s%n", operation.getName());
      System.out.printf("Operation status: %s%n", operation.getStatus());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_perform_disk_shrink]
