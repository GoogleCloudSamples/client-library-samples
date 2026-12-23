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

// [START sqladmin_v1beta4_sqlinstancesservice_perform_disk_shrink]
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.PerformDiskShrinkContext;
import com.google.cloud.sql.v1beta4.SqlInstancesPerformDiskShrinkRequest;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import java.io.IOException;

public class PerformDiskShrink {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    performDiskShrink(projectId, instanceId);
  }

  public static void performDiskShrink(String projectId, String instanceId) throws IOException {
    SqlInstancesServiceSettings settings =
        SqlInstancesServiceSettings.newHttpJsonBuilder().build();
    try (SqlInstancesServiceClient client = SqlInstancesServiceClient.create(settings)) {
      // Target disk size must be greater than or equal to the minimal allowed target size
      // retrieved via getDiskShrinkConfig.
      PerformDiskShrinkContext body =
          PerformDiskShrinkContext.newBuilder()
              .setTargetSizeGb(100)
              .build();

      SqlInstancesPerformDiskShrinkRequest request =
          SqlInstancesPerformDiskShrinkRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      Operation response = client.performDiskShrink(request);
      System.out.printf("Disk shrink operation initiated: %s%n", response.getName());
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_perform_disk_shrink]