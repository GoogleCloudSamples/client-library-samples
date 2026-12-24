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

// [START bigtable_v2_bigtableinstanceadmin_materializedview_update]
import com.google.bigtable.admin.v2.MaterializedView;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import com.google.protobuf.FieldMask;
import java.util.concurrent.TimeUnit;

public class UpdateMaterializedView {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String materializedViewId = "example-materialized-view-id";
    updateMaterializedView(projectId, instanceId, materializedViewId);
  }

  public static void updateMaterializedView(
      String projectId, String instanceId, String materializedViewId) throws Exception {
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      MaterializedView materializedView =
          MaterializedView.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/instances/%s/materializedViews/%s",
                      projectId, instanceId, materializedViewId))
              .setDeletionProtection(true)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("deletion_protection").build();

      // UpdateMaterializedView is a long-running operation; wait for it to complete.
      MaterializedView response =
          adminClient
              .getBaseClient()
              .updateMaterializedViewAsync(materializedView, updateMask)
              .get(5, TimeUnit.MINUTES);

      System.out.println("Updated materialized view: " + response.getName());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_materializedview_update]