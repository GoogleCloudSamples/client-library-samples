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

// [START backupdr_v1beta_backupdr_autoprotectionpolicy_get]
import com.google.cloud.backupdr.v1beta.AutoProtectionPolicy;
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.cloud.backupdr.v1beta.GetAutoProtectionPolicyRequest;
import java.io.IOException;

public class GetAutoProtectionPolicy {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String autoProtectionPolicyId = "example-auto-protection-policy-id";
    getAutoProtectionPolicy(projectId, locationId, autoProtectionPolicyId);
  }

  public static void getAutoProtectionPolicy(
      String projectId, String locationId, String autoProtectionPolicyId) throws IOException {
    // Initialize client that will be closed when the block finishes
    try (BackupDRClient client = BackupDRClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/autoProtectionPolicies/%s",
              projectId, locationId, autoProtectionPolicyId);

      GetAutoProtectionPolicyRequest request =
          GetAutoProtectionPolicyRequest.newBuilder().setName(name).build();

      AutoProtectionPolicy response = client.getAutoProtectionPolicy(request);
      System.out.println("Retrieved AutoProtectionPolicy: " + response.getName());
    }
  }
}
// [END backupdr_v1beta_backupdr_autoprotectionpolicy_get]