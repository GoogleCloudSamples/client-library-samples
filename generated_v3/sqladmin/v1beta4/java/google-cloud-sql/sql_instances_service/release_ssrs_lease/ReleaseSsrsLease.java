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

// [START sqladmin_v1beta4_sqlinstancesservice_release_ssrs_lease]
import com.google.cloud.sql.v1beta4.SqlInstancesReleaseSsrsLeaseRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesReleaseSsrsLeaseResponse;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import java.io.IOException;

public class ReleaseSsrsLease {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    releaseSsrsLease(projectId, instanceId);
  }

  /** Releases an SSRS setup lease on a Cloud SQL for SQL Server instance. */
  public static void releaseSsrsLease(String projectId, String instanceId) throws IOException {
    SqlInstancesServiceSettings settings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      SqlInstancesReleaseSsrsLeaseRequest request =
          SqlInstancesReleaseSsrsLeaseRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .build();

      SqlInstancesReleaseSsrsLeaseResponse response = client.releaseSsrsLease(request);
      System.out.println("SSRS lease release operation ID: " + response.getOperationId());
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_release_ssrs_lease]