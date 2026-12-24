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

package com.google.cloud.binaryauthorization.v1;

// [START binaryauthorization_v1_binauthzmanagementservicev1_policy_get]
import com.google.protos.google.cloud.binaryauthorization.v1.BinauthzManagementServiceV1Client;
import com.google.protos.google.cloud.binaryauthorization.v1.PolicyName;
import com.google.protos.google.cloud.binaryauthorization.v1.Resources.Policy;
import java.io.IOException;

public class GetPolicy {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    getPolicy(projectId);
  }

  public static void getPolicy(String projectId) throws IOException {
    String name = PolicyName.of(projectId).toString();

    // Initialize client that sends requests. The client can be reused for multiple requests.
    try (BinauthzManagementServiceV1Client client = BinauthzManagementServiceV1Client.create()) {
      Policy policy = client.getPolicy(name);
      System.out.println("Policy retrieved successfully: " + policy.getName());
    }
  }
}
// [END binaryauthorization_v1_binauthzmanagementservicev1_policy_get]