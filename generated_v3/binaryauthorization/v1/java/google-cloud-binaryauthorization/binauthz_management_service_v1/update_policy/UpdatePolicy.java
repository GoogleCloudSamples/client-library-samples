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

package com.google.protos.google.cloud.binaryauthorization.v1;

// [START binaryauthorization_v1_binauthzmanagementservicev1_policy_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.protos.google.cloud.binaryauthorization.v1.BinauthzManagementServiceV1Client;
import com.google.protos.google.cloud.binaryauthorization.v1.Resources.Policy;
import java.io.IOException;

public class UpdatePolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    updatePolicy(projectId);
  }

  public static void updatePolicy(String projectId) throws Exception {
    try (BinauthzManagementServiceV1Client client = BinauthzManagementServiceV1Client.create()) {
      String policyName = "projects/" + projectId + "/policy";

      // Retrieve existing policy to preserve configuration and etag during full replacement.
      Policy existingPolicy = client.getPolicy(policyName);

      Policy policy =
          existingPolicy.toBuilder()
              .setName(policyName)
              .setDescription("Updated Binary Authorization policy")
              .build();

      Policy response = client.updatePolicy(policy);
      System.out.println("Updated policy: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdatePolicy request failed for policy in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize client for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END binaryauthorization_v1_binauthzmanagementservicev1_policy_update]