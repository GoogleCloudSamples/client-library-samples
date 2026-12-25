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

// [START bigtable_v2_bigtabletableadmin_test_iam_permissions]
import com.google.cloud.bigtable.admin.v2.BaseBigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import com.google.iam.v1.TestIamPermissionsResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class TestIamPermissions {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    testIamPermissions(projectId, instanceId, tableId);
  }

  // Tests IAM permissions on a Cloud Bigtable table.
  public static void testIamPermissions(String projectId, String instanceId, String tableId)
      throws IOException {
    try (BigtableTableAdminClient adminClient =
        BigtableTableAdminClient.create(projectId, instanceId)) {
      BaseBigtableTableAdminClient client = adminClient.getBaseClient();
      List<String> permissions =
          Arrays.asList("bigtable.tables.get", "bigtable.tables.readRows");
      String resource =
          String.format("projects/%s/instances/%s/tables/%s", projectId, instanceId, tableId);

      TestIamPermissionsResponse response = client.testIamPermissions(resource, permissions);
      System.out.println("Granted permissions: " + response.getPermissionsList());
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_test_iam_permissions]