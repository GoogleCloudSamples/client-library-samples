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

// [START bigtable_v2_bigtabletableadmin_undelete_table]
import com.google.bigtable.admin.v2.Table;
import com.google.bigtable.admin.v2.TableName;
import com.google.cloud.bigtable.admin.v2.BaseBigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import java.util.concurrent.TimeUnit;

public class UndeleteTable {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    undeleteTable(projectId, instanceId, tableId);
  }

  public static void undeleteTable(String projectId, String instanceId, String tableId)
      throws Exception {
    try (BigtableTableAdminClient adminClient =
        BigtableTableAdminClient.create(projectId, instanceId)) {
      BaseBigtableTableAdminClient client = adminClient.getBaseClient();
      String name = TableName.of(projectId, instanceId, tableId).toString();

      // UndeleteTable is a long-running operation; wait for it to complete.
      Table table = client.undeleteTableAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Undeleted table: " + table.getName());
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_undelete_table]