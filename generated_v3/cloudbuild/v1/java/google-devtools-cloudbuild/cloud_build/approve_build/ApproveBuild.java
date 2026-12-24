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

package com.google.cloud.cloudbuild.v1;

// [START cloudbuild_v1_cloudbuild_approve_build]
import com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient;
import com.google.cloudbuild.v1.ApprovalResult;
import com.google.cloudbuild.v1.Build;
import java.util.concurrent.TimeUnit;

public class ApproveBuild {

  public static void main(String[] args) throws Exception {
    // Set the project ID and build ID before running the sample.
    String projectId = "example-project-id";
    String buildId = "example-build-id";
    approveBuild(projectId, buildId);
  }

  /** Approves a pending Cloud Build. */
  public static void approveBuild(String projectId, String buildId) throws Exception {
    // Initialize client that sends requests. Create the client once and reuse it for multiple requests.
    try (CloudBuildClient client = CloudBuildClient.create()) {
      String name = String.format("projects/%s/builds/%s", projectId, buildId);
      ApprovalResult approvalResult =
          ApprovalResult.newBuilder()
              .setDecision(ApprovalResult.Decision.APPROVED)
              .setComment("Approved via Cloud Build SDK")
              .build();

      Build build = client.approveBuildAsync(name, approvalResult).get(5, TimeUnit.MINUTES);
      System.out.printf("Approved build %s with status: %s%n", build.getId(), build.getStatus());
    }
  }
}
// [END cloudbuild_v1_cloudbuild_approve_build]