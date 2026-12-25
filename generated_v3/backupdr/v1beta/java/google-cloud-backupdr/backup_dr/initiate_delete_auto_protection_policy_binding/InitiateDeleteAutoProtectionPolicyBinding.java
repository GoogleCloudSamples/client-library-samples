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

package com.google.cloud.backupdr.v1beta;

// [START backupdr_v1beta_backupdr_initiate_delete_auto_protection_policy_binding]
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.InitiateDeleteAutoProtectionPolicyBindingRequest;

public class InitiateDeleteAutoProtectionPolicyBinding {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String autoProtectionPolicyId = "example-auto-protection-policy-id";
    String bindingId = "example-binding-id";
    initiateDeleteAutoProtectionPolicyBinding(
        projectId, locationId, autoProtectionPolicyId, bindingId);
  }

  public static void initiateDeleteAutoProtectionPolicyBinding(
      String projectId, String locationId, String autoProtectionPolicyId, String bindingId)
      throws Exception {
    try (BackupDRClient client = BackupDRClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/autoProtectionPolicies/%s/bindings/%s",
              projectId, locationId, autoProtectionPolicyId, bindingId);

      InitiateDeleteAutoProtectionPolicyBindingRequest request =
          InitiateDeleteAutoProtectionPolicyBindingRequest.newBuilder()
              .setName(name)
              .build();

      // InitiateDeleteAutoProtectionPolicyBinding is a long-running operation; wait for it to complete.
      client.initiateDeleteAutoProtectionPolicyBindingAsync(request).get();
      System.out.printf("Deleted auto protection policy binding: %s%n", name);
    }
  }
}
// [END backupdr_v1beta_backupdr_initiate_delete_auto_protection_policy_binding]