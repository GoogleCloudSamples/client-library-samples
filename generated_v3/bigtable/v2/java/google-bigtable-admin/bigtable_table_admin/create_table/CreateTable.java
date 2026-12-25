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

// [START bigtable_v2_bigtabletableadmin_table_create]
import com.google.bigtable.admin.v2.ColumnFamily;
import com.google.bigtable.admin.v2.GcRule;
import com.google.bigtable.admin.v2.Table;
import com.google.cloud.bigtable.admin.v2.BaseBigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import java.io.IOException;

public class CreateTable {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    createTable(projectId, instanceId, tableId);
  }

  public static void createTable(String projectId, String instanceId, String tableId)
      throws IOException {
    try (BigtableTableAdminClient adminClient =
        BigtableTableAdminClient.create(projectId, instanceId)) {
      BaseBigtableTableAdminClient client = adminClient.getBaseClient();
      String parent = String.format("projects/%s/instances/%s", projectId, instanceId);

      // Define a garbage collection rule to retain up to one version per cell.
      GcRule gcRule = GcRule.newBuilder().setMaxNumVersions(1).build();
      Table table =
          Table.newBuilder()
              .putColumnFamilies("cf1", ColumnFamily.newBuilder().setGcRule(gcRule).build())
              .setGranularity(Table.TimestampGranularity.MILLIS)
              .build();

      Table createdTable = client.createTable(parent, tableId, table);
      System.out.println("Created table: " + createdTable.getName());
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_table_create]