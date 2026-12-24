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

package com.google.cloud.secretmanager.v1beta1;

// [START secretmanager_v1beta1_secretmanagerservice_set_iam_policy]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.secretmanager.v1beta1.SecretManagerServiceClient;
import com.google.iam.v1.Binding;
import com.google.iam.v1.GetIamPolicyRequest;
import com.google.iam.v1.Policy;
import com.google.iam.v1.SetIamPolicyRequest;
import java.io.IOException;

public class SetIamPolicy {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String secretId = "example-secret-id";
    String member = "user:example-user@example.com";
    setIamPolicy(projectId, secretId, member);
  }

  public static void setIamPolicy(String projectId, String secretId, String member)
      throws IOException {
    try (SecretManagerServiceClient client = SecretManagerServiceClient.create()) {
      String resource = String.format("projects/%s/secrets/%s", projectId, secretId);

      try {
        // Retrieve the current policy to preserve the etag and existing bindings
        GetIamPolicyRequest getIamPolicyRequest =
            GetIamPolicyRequest.newBuilder().setResource(resource).build();
        Policy existingPolicy = client.getIamPolicy(getIamPolicyRequest);

        Binding binding =
            Binding.newBuilder()
                .setRole("roles/secretmanager.secretAccessor")
                .addMembers(member)
                .build();

        Policy policy = existingPolicy.toBuilder().addBindings(binding).build();

        SetIamPolicyRequest setIamPolicyRequest =
            SetIamPolicyRequest.newBuilder().setResource(resource).setPolicy(policy).build();
        Policy updatedPolicy = client.setIamPolicy(setIamPolicyRequest);
        System.out.println("Updated IAM policy: " + updatedPolicy.getBindingsList());
      } catch (NotFoundException e) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
      } catch (ApiException e) {
        System.err.println(
            "Error: SetIamPolicy request failed for secret "
                + secretId
                + " in project "
                + projectId
                + ": "
                + e.getMessage());
      }
    }
  }
}
// [END secretmanager_v1beta1_secretmanagerservice_set_iam_policy]