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

package com.google.cloud.securesourcemanager.v1;

// [START securesourcemanager_v1_securesourcemanager_branchrules_list]
import com.google.cloud.securesourcemanager.v1.BranchRule;
import com.google.cloud.securesourcemanager.v1.ListBranchRulesRequest;
import com.google.cloud.securesourcemanager.v1.RepositoryName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;

public class ListBranchRules {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    listBranchRules(projectId, locationId, repositoryId);
  }

  /** Lists branch rules in a Secure Source Manager repository. */
  public static void listBranchRules(String projectId, String locationId, String repositoryId)
      throws Exception {
    SecureSourceManagerSettings settings = SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String parent = RepositoryName.of(projectId, locationId, repositoryId).toString();

      ListBranchRulesRequest request =
          ListBranchRulesRequest.newBuilder().setParent(parent).build();

      for (BranchRule branchRule : client.listBranchRules(request).iterateAll()) {
        System.out.println("Branch rule: " + branchRule.getName());
        System.out.println("  Create Time: " + branchRule.getCreateTime());
        System.out.println("  Disabled: " + branchRule.getDisabled());
        System.out.println("  Include Pattern: " + branchRule.getIncludePattern());
      }
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_branchrules_list]