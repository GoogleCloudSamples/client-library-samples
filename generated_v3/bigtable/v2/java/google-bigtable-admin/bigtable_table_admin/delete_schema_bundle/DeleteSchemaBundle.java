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

// [START bigtable_v2_bigtabletableadmin_schemabundle_delete]
import com.google.cloud.bigtable.admin.v2.BaseBigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import java.io.IOException;

public class DeleteSchemaBundle {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    String schemaBundleId = "example-schema-bundle-id";
    deleteSchemaBundle(projectId, instanceId, tableId, schemaBundleId);
  }

  public static void deleteSchemaBundle(
      String projectId, String instanceId, String tableId, String schemaBundleId)
      throws IOException {
    try (BigtableTableAdminClient tableAdminClient =
        BigtableTableAdminClient.create(projectId, instanceId)) {
      BaseBigtableTableAdminClient client = tableAdminClient.getBaseClient();
      String name =
          String.format(
              "projects/%s/instances/%s/tables/%s/schemaBundles/%s",
              projectId, instanceId, tableId, schemaBundleId);
      client.deleteSchemaBundle(name);
      System.out.printf("Deleted schema bundle: %s%n", name);
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_schemabundle_delete]