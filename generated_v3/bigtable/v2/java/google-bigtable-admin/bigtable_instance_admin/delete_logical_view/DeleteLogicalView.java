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

// [START bigtable_v2_bigtableinstanceadmin_logicalview_delete]
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import java.io.IOException;

public class DeleteLogicalView {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String logicalViewId = "example-logical-view-id";
    deleteLogicalView(projectId, instanceId, logicalViewId);
  }

  public static void deleteLogicalView(String projectId, String instanceId, String logicalViewId)
      throws IOException {
    try (BigtableInstanceAdminClient client = BigtableInstanceAdminClient.create(projectId)) {
      String name =
          String.format(
              "projects/%s/instances/%s/logicalViews/%s", projectId, instanceId, logicalViewId);
      client.getBaseClient().deleteLogicalView(name);
      System.out.printf("Deleted logical view: %s%n", name);
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_logicalview_delete]