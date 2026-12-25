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

// [START iam-admin_v1_iam_lint_policy]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.LintPolicyRequest;
import com.google.iam.admin.v1.LintPolicyResponse;
import com.google.iam.admin.v1.LintResult;
import com.google.type.Expr;
import java.io.IOException;

public class LintPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    lintPolicy(projectId);
  }

  public static void lintPolicy(String projectId) throws Exception {
    try (IAMClient client = IAMClient.create()) {
      String fullResourceName =
          String.format("//cloudresourcemanager.googleapis.com/projects/%s", projectId);
      Expr condition =
          Expr.newBuilder()
              .setExpression("request.time < timestamp(\"2026-01-01T00:00:00Z\")")
              .setTitle("expiring_access")
              .build();

      LintPolicyRequest request =
          LintPolicyRequest.newBuilder()
              .setFullResourceName(fullResourceName)
              .setCondition(condition)
              .build();

      LintPolicyResponse response = client.lintPolicy(request);
      System.out.println("Lint policy completed successfully.");
      for (LintResult result : response.getLintResultsList()) {
        System.out.printf(
            "Validation unit: %s, Severity: %s, Message: %s%n",
            result.getValidationUnitName(), result.getSeverity(), result.getDebugMessage());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: LintPolicy request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END iam-admin_v1_iam_lint_policy]