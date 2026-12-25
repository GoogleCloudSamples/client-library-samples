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

// [START bigtable_v2_bigtableinstanceadmin_logicalview_update]
import com.google.bigtable.admin.v2.LogicalView;
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateLogicalView {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String logicalViewId = "example-logical-view-id";
    updateLogicalView(projectId, instanceId, logicalViewId);
  }

  /** Updates deletion protection for a Cloud Bigtable logical view. */
  public static void updateLogicalView(String projectId, String instanceId, String logicalViewId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = adminClient.getBaseClient();
      LogicalView logicalView =
          LogicalView.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/instances/%s/logicalViews/%s",
                      projectId, instanceId, logicalViewId))
              .setDeletionProtection(true)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("deletion_protection").build();

      LogicalView response =
          client.updateLogicalViewAsync(logicalView, updateMask).get(5, TimeUnit.MINUTES);
      System.out.println("Updated logical view: " + response.getName());
      System.out.println("Deletion protection: " + response.getDeletionProtection());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_logicalview_update]