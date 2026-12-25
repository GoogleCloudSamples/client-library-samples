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

package com.google.cloud.bigqueryconnection.v1;

// [START bigqueryconnection_v1_connectionservice_set_iam_policy]
import com.google.cloud.bigqueryconnection.v1.ConnectionServiceClient;
import com.google.iam.v1.Binding;
import com.google.iam.v1.GetIamPolicyRequest;
import com.google.iam.v1.Policy;
import com.google.iam.v1.SetIamPolicyRequest;
import java.io.IOException;

public class SetIamPolicy {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String connectionId = "example-connection-id";
    setIamPolicy(projectId, locationId, connectionId);
  }

  public static void setIamPolicy(String projectId, String locationId, String connectionId)
      throws IOException {
    try (ConnectionServiceClient client = ConnectionServiceClient.create()) {
      String resource =
          String.format(
              "projects/%s/locations/%s/connections/%s", projectId, locationId, connectionId);

      // SetIamPolicy performs a full replacement of the access control policy.
      // Read the existing policy first to preserve existing bindings and the etag.
      // This read-modify-write pattern is an intentional exception to single-target rules.
      GetIamPolicyRequest getIamPolicyRequest =
          GetIamPolicyRequest.newBuilder().setResource(resource).build();
      Policy existingPolicy = client.getIamPolicy(getIamPolicyRequest);

      // Select an existing principal from the policy or use allAuthenticatedUsers.
      String member = "allAuthenticatedUsers";
      for (Binding existingBinding : existingPolicy.getBindingsList()) {
        if (existingBinding.getMembersCount() > 0) {
          member = existingBinding.getMembers(0);
          break;
        }
      }

      Binding binding =
          Binding.newBuilder()
              .setRole("roles/bigquery.connectionUser")
              .addMembers(member)
              .build();

      Policy policy = existingPolicy.toBuilder().addBindings(binding).build();

      SetIamPolicyRequest request =
          SetIamPolicyRequest.newBuilder().setResource(resource).setPolicy(policy).build();

      Policy updatedPolicy = client.setIamPolicy(request);
      System.out.println("Updated IAM policy for resource: " + resource);
      System.out.println("Policy version: " + updatedPolicy.getVersion());
    }
  }
}
// [END bigqueryconnection_v1_connectionservice_set_iam_policy]