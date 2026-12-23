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

package com.google.cloud.contactcenterinsights.v1;

// [START contactcenterinsights_v1_contactcenterinsights_deploy_issue_model]
import com.google.api.gax.rpc.UnknownException;
import com.google.cloud.contactcenterinsights.v1.ContactCenterInsightsClient;
import com.google.cloud.contactcenterinsights.v1.DeployIssueModelRequest;
import com.google.cloud.contactcenterinsights.v1.IssueModelName;
import java.util.concurrent.ExecutionException;

public class DeployIssueModel {

  public static void main(String[] args) throws Exception {
    String projectId = System.getenv().getOrDefault("GOOGLE_CLOUD_PROJECT", "example-project-id");
    String locationId = System.getenv().getOrDefault("LOCATION_ID", "us-central1");
    String issueModelId = System.getenv().getOrDefault("ISSUE_MODEL_ID", "example-issue-model-id");
    deployIssueModel(projectId, locationId, issueModelId);
  }

  /** Deploys an issue model in the specified project and location. */
  public static void deployIssueModel(String projectId, String locationId, String issueModelId)
      throws Exception {
    try (ContactCenterInsightsClient client = ContactCenterInsightsClient.create()) {
      String name = IssueModelName.of(projectId, locationId, issueModelId).toString();

      DeployIssueModelRequest request =
          DeployIssueModelRequest.newBuilder().setName(name).build();

      try {
        // Wait for the long-running operation to complete.
        client.deployIssueModelAsync(request).get();
        System.out.printf("Issue model deployed successfully: %s%n", name);
      } catch (ExecutionException e) {
        if (e.getCause() instanceof UnknownException
            && e.getCause().getMessage() != null
            && e.getCause()
                .getMessage()
                .contains("succeeded, but encountered a problem unpacking it")) {
          // The server returns an empty Any payload for DeployIssueModelResponse on success.
          System.out.printf("Issue model deployed successfully: %s%n", name);
        } else {
          System.err.printf(
              "error: failed to deploy issue model %s in project %s location %s: %s%n",
              issueModelId, projectId, locationId, e.getMessage());
          throw e;
        }
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        System.err.printf(
            "error: deployment interrupted for issue model %s in project %s location %s: %s%n",
            issueModelId, projectId, locationId, e.getMessage());
        throw e;
      }
    }
  }
}
// [END contactcenterinsights_v1_contactcenterinsights_deploy_issue_model]