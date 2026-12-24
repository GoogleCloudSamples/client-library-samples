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

// [START bigtable_v2_bigtabletableadmin_table_update]
import com.google.bigtable.admin.v2.Table;
import com.google.bigtable.admin.v2.TableName;
import com.google.cloud.bigtable.admin.v2.BaseBigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import com.google.protobuf.FieldMask;
import java.util.concurrent.TimeUnit;

public class UpdateTable {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    updateTable(projectId, instanceId, tableId);
  }

  public static void updateTable(String projectId, String instanceId, String tableId)
      throws Exception {
    try (BigtableTableAdminClient adminClient =
        BigtableTableAdminClient.create(projectId, instanceId)) {
      BaseBigtableTableAdminClient client = adminClient.getBaseClient();
      Table table =
          Table.newBuilder()
              .setName(TableName.of(projectId, instanceId, tableId).toString())
              .setDeletionProtection(true)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("deletion_protection").build();

      // UpdateTable is a long-running operation. Wait for completion.
      Table response = client.updateTableAsync(table, updateMask).get(5, TimeUnit.MINUTES);
      System.out.printf(
          "Updated table: %s with deletion protection: %b%n",
          response.getName(), response.getDeletionProtection());
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_table_update]