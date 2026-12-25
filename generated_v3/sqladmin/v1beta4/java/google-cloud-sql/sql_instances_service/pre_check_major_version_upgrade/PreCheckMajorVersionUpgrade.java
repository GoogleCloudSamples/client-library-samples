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

// [START sqladmin_v1beta4_sqlinstancesservice_pre_check_major_version_upgrade]
import com.google.cloud.sql.v1beta4.InstancesPreCheckMajorVersionUpgradeRequest;
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.PreCheckMajorVersionUpgradeContext;
import com.google.cloud.sql.v1beta4.SqlDatabaseVersion;
import com.google.cloud.sql.v1beta4.SqlInstancesPreCheckMajorVersionUpgradeRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1beta4.SqlOperationsGetRequest;
import com.google.cloud.sql.v1beta4.SqlOperationsServiceClient;
import com.google.cloud.sql.v1beta4.SqlOperationsServiceSettings;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class PreCheckMajorVersionUpgrade {

  public static void main(String[] args) throws IOException, InterruptedException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    preCheckMajorVersionUpgrade(projectId, instanceId);
  }

  /** Performs a major version upgrade pre-check on a Cloud SQL instance. */
  public static void preCheckMajorVersionUpgrade(String projectId, String instanceId)
      throws IOException, InterruptedException {
    try (SqlInstancesServiceClient client =
            SqlInstancesServiceClient.create(
                SqlInstancesServiceSettings.newHttpJsonBuilder().build());
        SqlOperationsServiceClient operationsClient =
            SqlOperationsServiceClient.create(
                SqlOperationsServiceSettings.newHttpJsonBuilder().build())) {
      // Define the target database version for the upgrade pre-check
      InstancesPreCheckMajorVersionUpgradeRequest body =
          InstancesPreCheckMajorVersionUpgradeRequest.newBuilder()
              .setPreCheckMajorVersionUpgradeContext(
                  PreCheckMajorVersionUpgradeContext.newBuilder()
                      .setTargetDatabaseVersion(SqlDatabaseVersion.POSTGRES_15)
                      .build())
              .build();

      SqlInstancesPreCheckMajorVersionUpgradeRequest request =
          SqlInstancesPreCheckMajorVersionUpgradeRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      Operation operation = client.preCheckMajorVersionUpgrade(request);

      // Poll until the major version upgrade pre-check operation completes
      while (operation.getStatus() != Operation.SqlOperationStatus.DONE) {
        TimeUnit.SECONDS.sleep(5);
        SqlOperationsGetRequest getRequest =
            SqlOperationsGetRequest.newBuilder()
                .setProject(projectId)
                .setOperation(operation.getName())
                .build();
        operation = operationsClient.get(getRequest);
      }

      if (operation.hasError() && operation.getError().getErrorsCount() > 0) {
        String errorMessage = operation.getError().getErrors(0).getMessage();
        System.err.println(
            "error: Pre-check failed for project="
                + projectId
                + " instance="
                + instanceId
                + ": "
                + errorMessage);
        throw new IOException("Major version upgrade pre-check failed: " + errorMessage);
      }

      System.out.println("Operation name: " + operation.getName());
      System.out.println("Operation status: " + operation.getStatus());
      System.out.println("Target ID: " + operation.getTargetId());
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_pre_check_major_version_upgrade]