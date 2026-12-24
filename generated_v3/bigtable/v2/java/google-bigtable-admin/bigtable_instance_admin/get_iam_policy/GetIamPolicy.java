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

package com.google.cloud.bigtable.v2;

// [START bigtable_v2_bigtableinstanceadmin_iampolicy_get]
import com.google.cloud.bigtable.admin.v2.BaseBigtableInstanceAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableInstanceAdminClient;
import com.google.iam.v1.Binding;
import com.google.iam.v1.GetIamPolicyRequest;
import com.google.iam.v1.Policy;
import java.io.IOException;

public class GetIamPolicy {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    getIamPolicy(projectId, instanceId);
  }

  public static void getIamPolicy(String projectId, String instanceId) throws IOException {
    // Initialize the client with Application Default Credentials
    try (BigtableInstanceAdminClient adminClient = BigtableInstanceAdminClient.create(projectId)) {
      BaseBigtableInstanceAdminClient client = adminClient.getBaseClient();
      String resource = String.format("projects/%s/instances/%s", projectId, instanceId);
      GetIamPolicyRequest request = GetIamPolicyRequest.newBuilder().setResource(resource).build();

      Policy policy = client.getIamPolicy(request);

      System.out.printf("Retrieved IAM policy for instance: %s%n", instanceId);
      System.out.printf("Policy version: %d%n", policy.getVersion());
      for (Binding binding : policy.getBindingsList()) {
        System.out.printf("Role: %s, Members: %s%n", binding.getRole(), binding.getMembersList());
      }
    }
  }
}
// [END bigtable_v2_bigtableinstanceadmin_iampolicy_get]