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

package com.google.cloud.iam.admin.v1;

// [START iam_admin_v1_iam_query_testable_permissions]
import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.Permission;
import com.google.iam.admin.v1.QueryTestablePermissionsRequest;
import java.io.IOException;

public class QueryTestablePermissions {

  public static void main(String[] args) throws IOException {
    String fullResourceName = "//cloudresourcemanager.googleapis.com/projects/example-project-id";
    queryTestablePermissions(fullResourceName);
  }

  public static void queryTestablePermissions(String fullResourceName) throws IOException {
    try (IAMClient client = IAMClient.create()) {
      QueryTestablePermissionsRequest request =
          QueryTestablePermissionsRequest.newBuilder()
              .setFullResourceName(fullResourceName)
              .build();

      for (Permission permission : client.queryTestablePermissions(request).iterateAll()) {
        System.out.println("Permission: " + permission.getName());
      }
    }
  }
}
// [END iam_admin_v1_iam_query_testable_permissions]