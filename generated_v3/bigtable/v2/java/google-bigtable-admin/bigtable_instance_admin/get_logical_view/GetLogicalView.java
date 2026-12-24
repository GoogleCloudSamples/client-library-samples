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

// [START bigtable_v2_bigtableinstanceadmin_logicalview_get]
import com.google.bigtable.admin.v2.GetLogicalViewRequest;
import com.google.bigtable.admin.v2.LogicalView;
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;

public class GetLogicalView {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String logicalViewId = "example-logical-view-id";
    getLogicalView(projectId, instanceId, logicalViewId);
  }

  /**
   * Retrieves a Bigtable logical view.
   *
   * @param projectId the Google Cloud project ID
   * @param instanceId the Bigtable instance ID
   * @param logicalViewId the logical view ID
   */
  public static void getLogicalView(String projectId, String instanceId, String logicalViewId)
      throws Exception {
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = adminClient.getBaseClient();
      String name =
          String.format(
              "projects/%s/instances/%s/logicalViews/%s", projectId, instanceId, logicalViewId);
      GetLogicalViewRequest request = GetLogicalViewRequest.newBuilder().setName(name).build();
      LogicalView response = client.getLogicalView(request);
      System.out.println("Retrieved logical view: " + response.getName());
      System.out.println("Query: " + response.getQuery());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_logicalview_get]