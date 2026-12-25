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

// [START bigtable_v2_bigtabletableadmin_authorizedview_delete]
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import java.io.IOException;

public class DeleteAuthorizedView {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    String authorizedViewId = "example-authorized-view-id";
    deleteAuthorizedView(projectId, instanceId, tableId, authorizedViewId);
  }

  public static void deleteAuthorizedView(
      String projectId, String instanceId, String tableId, String authorizedViewId)
      throws IOException {
    // Initialize the Bigtable table administrator client
    try (BigtableTableAdminClient client = BigtableTableAdminClient.create(projectId, instanceId)) {
      client.deleteAuthorizedView(tableId, authorizedViewId);
      System.out.printf("Deleted authorized view: %s%n", authorizedViewId);
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_authorizedview_delete]