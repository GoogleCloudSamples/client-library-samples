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

// [START bigtable_v2_bigtabletableadmin_modify_column_families]
import com.google.bigtable.admin.v2.ColumnFamily;
import com.google.bigtable.admin.v2.GcRule;
import com.google.bigtable.admin.v2.ModifyColumnFamiliesRequest;
import com.google.bigtable.admin.v2.Table;
import com.google.bigtable.admin.v2.TableName;
import com.google.cloud.bigtable.admin.v2.BaseBigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class ModifyColumnFamilies {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    modifyColumnFamilies(projectId, instanceId, tableId);
  }

  public static void modifyColumnFamilies(String projectId, String instanceId, String tableId)
      throws IOException {
    try (BigtableTableAdminClient adminClient =
        BigtableTableAdminClient.create(projectId, instanceId)) {
      BaseBigtableTableAdminClient client = adminClient.getBaseClient();
      String name = TableName.of(projectId, instanceId, tableId).toString();
      List<ModifyColumnFamiliesRequest.Modification> modifications =
          Collections.singletonList(
              ModifyColumnFamiliesRequest.Modification.newBuilder()
                  .setId("cf1")
                  .setCreate(
                      ColumnFamily.newBuilder()
                          .setGcRule(GcRule.newBuilder().setMaxNumVersions(1).build())
                          .build())
                  .build());

      Table table = client.modifyColumnFamilies(name, modifications);
      System.out.println("Modified column families for table: " + table.getName());
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_modify_column_families]