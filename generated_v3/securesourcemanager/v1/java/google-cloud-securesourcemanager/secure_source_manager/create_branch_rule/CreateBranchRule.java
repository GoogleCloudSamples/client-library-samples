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

// [START securesourcemanager_v1_securesourcemanager_branchrule_create]
import com.google.cloud.securesourcemanager.v1.BranchRule;
import com.google.cloud.securesourcemanager.v1.RepositoryName;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerClient;
import com.google.cloud.securesourcemanager.v1.SecureSourceManagerSettings;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateBranchRule {

  public static void main(String[] args) throws Exception {
    String branchRuleId = "example-branch_rule_id";
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    createBranchRule(branchRuleId, projectId, locationId, repositoryId);
  }

  /** Creates a branch rule for a Secure Source Manager repository. */
  public static void createBranchRule(
      String branchRuleId, String projectId, String locationId, String repositoryId)
      throws Exception {
    SecureSourceManagerSettings settings =
        SecureSourceManagerSettings.newHttpJsonBuilder().build();
    try (SecureSourceManagerClient client = SecureSourceManagerClient.create(settings)) {
      String parent = RepositoryName.of(projectId, locationId, repositoryId).toString();
      BranchRule branchRule =
          BranchRule.newBuilder()
              .setIncludePattern("main")
              .setRequirePullRequest(true)
              .build();

      BranchRule response =
          client.createBranchRuleAsync(parent, branchRule, branchRuleId).get(5, TimeUnit.MINUTES);

      System.out.println("Created branch rule: " + response.getName());
      System.out.println("Include pattern: " + response.getIncludePattern());
      System.out.println("Require pull request: " + response.getRequirePullRequest());
      System.out.println("UID: " + response.getUid());
    }
  }
}
// [END securesourcemanager_v1_securesourcemanager_branchrule_create]