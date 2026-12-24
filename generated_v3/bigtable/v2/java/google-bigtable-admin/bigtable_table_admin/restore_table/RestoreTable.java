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

// [START bigtable_v2_bigtabletableadmin_restore_table]
import com.google.bigtable.admin.v2.RestoreTableRequest;
import com.google.bigtable.admin.v2.Table;
import com.google.cloud.bigtable.admin.v2.BaseBigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class RestoreTable {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    String clusterId = "example-cluster-id";
    String backupId = "example-backup-id";
    restoreTable(projectId, instanceId, tableId, clusterId, backupId);
  }

  public static void restoreTable(
      String projectId, String instanceId, String tableId, String clusterId, String backupId)
      throws IOException, ExecutionException, InterruptedException {
    String parent = String.format("projects/%s/instances/%s", projectId, instanceId);
    String backup =
        String.format(
            "projects/%s/instances/%s/clusters/%s/backups/%s",
            projectId, instanceId, clusterId, backupId);

    try (BigtableTableAdminClient adminClient =
        BigtableTableAdminClient.create(projectId, instanceId)) {
      BaseBigtableTableAdminClient client = adminClient.getBaseClient();
      RestoreTableRequest request =
          RestoreTableRequest.newBuilder()
              .setParent(parent)
              .setTableId(tableId)
              .setBackup(backup)
              .build();

      Table response = client.restoreTableAsync(request).get();
      System.out.println("Restored table: " + response.getName());
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_restore_table]