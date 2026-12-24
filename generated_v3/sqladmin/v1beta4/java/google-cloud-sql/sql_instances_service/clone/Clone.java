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

// [START sqladmin_v1beta4_sqlinstancesservice_clone]
import com.google.cloud.sql.v1beta4.CloneContext;
import com.google.cloud.sql.v1beta4.InstancesCloneRequest;
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.SqlInstancesCloneRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1beta4.SqlOperationsGetRequest;
import com.google.cloud.sql.v1beta4.SqlOperationsServiceClient;
import com.google.cloud.sql.v1beta4.SqlOperationsServiceSettings;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Clone {

  public static void main(String[] args)
      throws IOException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    clone(projectId, instanceId);
  }

  // Clones an existing Cloud SQL instance into a new instance.
  public static void clone(String projectId, String instanceId)
      throws IOException, InterruptedException, TimeoutException {
    try (SqlInstancesServiceClient client =
            SqlInstancesServiceClient.create(
                SqlInstancesServiceSettings.newHttpJsonBuilder().build());
        SqlOperationsServiceClient operationsClient =
            SqlOperationsServiceClient.create(
                SqlOperationsServiceSettings.newHttpJsonBuilder().build())) {
      InstancesCloneRequest body =
          InstancesCloneRequest.newBuilder()
              .setCloneContext(
                  CloneContext.newBuilder()
                      .setDestinationInstanceName("example-instance-clone")
                      .build())
              .build();

      SqlInstancesCloneRequest request =
          SqlInstancesCloneRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      Operation operation = client.clone(request);
      System.out.printf("Clone operation started: %s%n", operation.getName());

      SqlOperationsGetRequest getRequest =
          SqlOperationsGetRequest.newBuilder()
              .setProject(projectId)
              .setOperation(operation.getName())
              .build();

      // Poll the operation until completion.
      long timeoutMillis = TimeUnit.MINUTES.toMillis(20);
      long startTime = System.currentTimeMillis();

      while (operation.getStatus() != Operation.SqlOperationStatus.DONE) {
        if (System.currentTimeMillis() - startTime > timeoutMillis) {
          throw new TimeoutException("Operation timed out waiting for clone to complete.");
        }
        TimeUnit.SECONDS.sleep(10);
        operation = operationsClient.get(getRequest);
      }

      if (operation.hasError() && operation.getError().getErrorsCount() > 0) {
        throw new IOException("Clone operation failed: " + operation.getError());
      }

      System.out.printf(
          "Cloned instance successfully: %s%n",
          body.getCloneContext().getDestinationInstanceName());
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_clone]