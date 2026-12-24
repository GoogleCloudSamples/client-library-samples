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

// [START iam-admin_v1_iam_query_grantable_roles]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.QueryGrantableRolesRequest;
import com.google.iam.admin.v1.Role;
import java.io.IOException;

public class QueryGrantableRoles {

  public static void main(String[] args) throws IOException {
    // For example: "//cloudresourcemanager.googleapis.com/projects/example-project-id"
    String projectId = System.getenv("GOOGLE_CLOUD_PROJECT");
    if (projectId == null || projectId.isEmpty()) {
      projectId = System.getenv("GCP_PROJECT");
    }
    if (projectId == null || projectId.isEmpty()) {
      projectId = "example-project-id";
    }

    String fullResourceName = "//cloudresourcemanager.googleapis.com/projects/" + projectId;
    if (args.length > 0) {
      fullResourceName = args[0];
      if (!fullResourceName.startsWith("//")) {
        fullResourceName = "//cloudresourcemanager.googleapis.com/projects/" + fullResourceName;
      }
    }

    queryGrantableRoles(fullResourceName);
  }

  public static void queryGrantableRoles(String fullResourceName) throws IOException {
    try (IAMClient client = IAMClient.create()) {
      QueryGrantableRolesRequest request =
          QueryGrantableRolesRequest.newBuilder()
              .setFullResourceName(fullResourceName)
              .build();

      for (Role role : client.queryGrantableRoles(request).iterateAll()) {
        System.out.println(role.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: QueryGrantableRoles request failed for resource "
              + fullResourceName
              + ": "
              + e.getMessage());
    }
  }
}
// [END iam-admin_v1_iam_query_grantable_roles]