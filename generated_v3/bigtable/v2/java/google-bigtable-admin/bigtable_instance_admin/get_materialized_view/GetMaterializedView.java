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

// [START bigtable_v2_bigtableinstanceadmin_materializedview_get]
import com.google.bigtable.admin.v2.MaterializedView;
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import java.io.IOException;

public class GetMaterializedView {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String materializedViewId = "example-materialized-view-id";
    getMaterializedView(projectId, instanceId, materializedViewId);
  }

  public static void getMaterializedView(
      String projectId, String instanceId, String materializedViewId) throws IOException {
    try (BigtableInstanceAdminClient instanceAdminClient =
        BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = instanceAdminClient.getBaseClient();
      String name =
          String.format(
              "projects/%s/instances/%s/materializedViews/%s",
              projectId, instanceId, materializedViewId);

      MaterializedView response = client.getMaterializedView(name);
      System.out.println("Retrieved materialized view: " + response.getName());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_materializedview_get]