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

// [START bigtable_v2_bigtableinstanceadmin_test_iam_permissions]
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import com.google.iam.v1.TestIamPermissionsResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class TestIamPermissions {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    testIamPermissions(projectId, instanceId);
  }

  public static void testIamPermissions(String projectId, String instanceId) throws IOException {
    try (BigtableInstanceAdminClient instanceAdminClient =
        BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = instanceAdminClient.getBaseClient();
      String resource = String.format("projects/%s/instances/%s", projectId, instanceId);
      List<String> permissions =
          Arrays.asList("bigtable.instances.get", "bigtable.instances.update");

      TestIamPermissionsResponse response = client.testIamPermissions(resource, permissions);
      System.out.printf("Allowed permissions: %s%n", response.getPermissionsList());
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_test_iam_permissions]