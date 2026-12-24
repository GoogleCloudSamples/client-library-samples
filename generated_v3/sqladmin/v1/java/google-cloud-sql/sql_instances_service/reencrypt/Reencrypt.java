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

// [START sqladmin_v1_sqlinstancesservice_reencrypt]
import com.google.cloud.sql.v1.Operation;
import com.google.cloud.sql.v1.SqlInstancesReencryptRequest;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1.SqlOperationsGetRequest;
import com.google.cloud.sql.v1.SqlOperationsServiceClient;
import com.google.cloud.sql.v1.SqlOperationsServiceSettings;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Reencrypt {

  public static void main(String[] args)
      throws IOException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    reencrypt(projectId, instanceId);
  }

  public static void reencrypt(String projectId, String instanceId)
      throws IOException, InterruptedException, TimeoutException {
    try (SqlInstancesServiceClient client =
            SqlInstancesServiceClient.create(
                SqlInstancesServiceSettings.newHttpJsonBuilder().build());
        SqlOperationsServiceClient operationsClient =
            SqlOperationsServiceClient.create(
                SqlOperationsServiceSettings.newHttpJsonBuilder().build())) {
      SqlInstancesReencryptRequest request =
          SqlInstancesReencryptRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      // Cloud KMS key re-encryption is a long-running operation.
      Operation operation = client.reencrypt(request);
      long deadlineNanos = System.nanoTime() + TimeUnit.MINUTES.toNanos(10);
      while (operation.getStatus() != Operation.SqlOperationStatus.DONE) {
        if (System.nanoTime() > deadlineNanos) {
          throw new TimeoutException(
              "Timed out waiting for reencrypt operation: " + operation.getName());
        }
        TimeUnit.SECONDS.sleep(5);
        operation =
            operationsClient.get(
                SqlOperationsGetRequest.newBuilder()
                    .setProject(projectId)
                    .setOperation(operation.getName())
                    .build());
      }

      System.out.printf("Re-encryption completed for instance: %s%n", instanceId);
      System.out.printf("Operation name: %s%n", operation.getName());
      System.out.printf("Operation status: %s%n", operation.getStatus());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_reencrypt]