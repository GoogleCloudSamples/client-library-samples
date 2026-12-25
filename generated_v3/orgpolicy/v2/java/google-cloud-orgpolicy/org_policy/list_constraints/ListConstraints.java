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

package com.google.cloud.orgpolicy.v2;

// [START orgpolicy_v2_orgpolicy_constraints_list]
import com.google.api.gax.rpc.ApiException;
import java.io.IOException;

public class ListConstraints {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    if (args.length > 0) {
      projectId = args[0];
    }
    listConstraints(projectId);
  }

  public static void listConstraints(String projectId) throws IOException {
    try (OrgPolicyClient client = OrgPolicyClient.create()) {
      String parent = "projects/" + projectId;

      ListConstraintsRequest request =
          ListConstraintsRequest.newBuilder().setParent(parent).build();

      for (Constraint constraint : client.listConstraints(request).iterateAll()) {
        System.out.println("Constraint name: " + constraint.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListConstraints request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END orgpolicy_v2_orgpolicy_constraints_list]