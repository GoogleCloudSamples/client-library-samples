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

// [START backupdr_v1beta_backupdr_autoprotectionpolicybindings_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.backupdr.v1beta.AutoProtectionPolicyBinding;
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import java.io.IOException;

public class ListAutoProtectionPolicyBindings {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String autoProtectionPolicyId = "example-auto_protection_policy_id";
    listAutoProtectionPolicyBindings(projectId, locationId, autoProtectionPolicyId);
  }

  public static void listAutoProtectionPolicyBindings(
      String projectId, String locationId, String autoProtectionPolicyId) throws Exception {
    try (BackupDRClient client = BackupDRClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/autoProtectionPolicies/%s",
              projectId, locationId, autoProtectionPolicyId);

      for (AutoProtectionPolicyBinding binding :
          client.listAutoProtectionPolicyBindings(parent).iterateAll()) {
        System.out.println("AutoProtectionPolicyBinding: " + binding.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListAutoProtectionPolicyBindings request failed for policy "
              + autoProtectionPolicyId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END backupdr_v1beta_backupdr_autoprotectionpolicybindings_list]