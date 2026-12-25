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

package com.google.cloud.bigtable.v2;

// [START bigtable_v2_bigtableinstanceadmin_logicalviews_list]
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminSettings;
import com.google.cloud.bigtable.admin.v2.models.LogicalView;
import java.io.IOException;

public class ListLogicalViews {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    listLogicalViews(projectId, instanceId);
  }

  /** Lists logical views for a Cloud Bigtable instance. */
  public static void listLogicalViews(String projectId, String instanceId) throws IOException {
    BigtableInstanceAdminSettings settings =
        BigtableInstanceAdminSettings.newBuilder().setProjectId(projectId).build();
    try (BigtableInstanceAdminClient client = BigtableInstanceAdminClient.create(settings)) {
      for (LogicalView logicalView : client.listLogicalViews(instanceId)) {
        System.out.println("Logical view ID: " + logicalView.getId());
        System.out.println("Instance ID: " + logicalView.getInstanceId());
        System.out.println("Query: " + logicalView.getQuery());
      }
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_logicalviews_list]