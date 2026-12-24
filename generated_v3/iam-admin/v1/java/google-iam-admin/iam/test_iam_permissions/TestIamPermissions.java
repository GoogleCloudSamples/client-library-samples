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

// [START iam_admin_v1_iam_test_iam_permissions]
package com.google.cloud.iam.admin.v1;

import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.v1.TestIamPermissionsResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class TestIamPermissions {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String serviceAccountId = "example-service-account-id";
    testIamPermissions(projectId, serviceAccountId);
  }

  public static void testIamPermissions(String projectId, String serviceAccountId)
      throws IOException {
    try (IAMClient client = IAMClient.create()) {
      List<String> permissions = Arrays.asList("iam.serviceAccounts.get");
      String resource =
          String.format("projects/%s/serviceAccounts/%s", projectId, serviceAccountId);

      TestIamPermissionsResponse response = client.testIamPermissions(resource, permissions);
      System.out.println("Allowed permissions: " + response.getPermissionsList());
    }
  }
}
// [END iam_admin_v1_iam_test_iam_permissions]