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

// [START backupdr_v1beta_backupdr_autoprotectionpolicies_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.backupdr.v1beta.AutoProtectionPolicy;
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import java.io.IOException;

public class ListAutoProtectionPolicies {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listAutoProtectionPolicies(projectId, locationId);
  }

  public static void listAutoProtectionPolicies(String projectId, String locationId) throws Exception {
    try (BackupDRClient client = BackupDRClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (AutoProtectionPolicy policy : client.listAutoProtectionPolicies(parent).iterateAll()) {
        System.out.println("Auto protection policy: " + policy.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListAutoProtectionPolicies request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END backupdr_v1beta_backupdr_autoprotectionpolicies_list]