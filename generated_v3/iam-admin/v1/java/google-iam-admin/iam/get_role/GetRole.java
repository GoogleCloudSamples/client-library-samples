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

// [START iam-admin_v1_iam_role_get]
package com.google.cloud.iam.admin.v1;

import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.GetRoleRequest;
import com.google.iam.admin.v1.Role;
import java.io.IOException;

public class GetRole {

  public static void main(String[] args) throws IOException {
    String roleId = "example-role-id";
    getRole(roleId);
  }

  public static void getRole(String roleId) throws IOException {
    try (IAMClient iamClient = IAMClient.create()) {
      String name = String.format("roles/%s", roleId);
      GetRoleRequest request = GetRoleRequest.newBuilder().setName(name).build();

      Role response = iamClient.getRole(request);
      System.out.println("Role retrieved successfully: " + response.getName());
      System.out.println("Title: " + response.getTitle());
      System.out.println("Description: " + response.getDescription());
    }
  }
}
// [END iam-admin_v1_iam_role_get]