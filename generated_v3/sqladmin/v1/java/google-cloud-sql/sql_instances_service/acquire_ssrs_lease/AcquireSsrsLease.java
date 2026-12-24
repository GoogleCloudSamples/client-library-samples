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

// [START sqladmin_v1_sqlinstancesservice_acquire_ssrs_lease]
import com.google.cloud.sql.v1.AcquireSsrsLeaseContext;
import com.google.cloud.sql.v1.InstancesAcquireSsrsLeaseRequest;
import com.google.cloud.sql.v1.SqlInstancesAcquireSsrsLeaseRequest;
import com.google.cloud.sql.v1.SqlInstancesAcquireSsrsLeaseResponse;
import com.google.cloud.sql.v1.SqlInstancesServiceClient;
import com.google.cloud.sql.v1.SqlInstancesServiceSettings;
import com.google.protobuf.Duration;
import java.io.IOException;

public class AcquireSsrsLease {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    acquireSsrsLease(projectId, instanceId);
  }

  // Acquires an SSRS lease for a Cloud SQL for SQL Server instance.
  public static void acquireSsrsLease(String projectId, String instanceId) throws IOException {
    try (SqlInstancesServiceClient client =
        SqlInstancesServiceClient.create(
            SqlInstancesServiceSettings.newHttpJsonBuilder().build())) {
      AcquireSsrsLeaseContext context =
          AcquireSsrsLeaseContext.newBuilder()
              .setSetupLogin("ssrs_setup")
              .setServiceLogin("ssrs_service")
              .setReportDatabase("ReportServer")
              .setDuration(Duration.newBuilder().setSeconds(3600).build())
              .build();

      InstancesAcquireSsrsLeaseRequest body =
          InstancesAcquireSsrsLeaseRequest.newBuilder()
              .setAcquireSsrsLeaseContext(context)
              .build();

      SqlInstancesAcquireSsrsLeaseRequest request =
          SqlInstancesAcquireSsrsLeaseRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      SqlInstancesAcquireSsrsLeaseResponse response = client.acquireSsrsLease(request);
      System.out.printf("SSRS lease acquisition operation ID: %s%n", response.getOperationId());
    }
  }
}
// [END sqladmin_v1_sqlinstancesservice_acquire_ssrs_lease]