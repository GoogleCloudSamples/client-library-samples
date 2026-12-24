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

// [START backupdr_v1beta_backupdr_autoprotectionpolicy_update]
import com.google.cloud.backupdr.v1beta.AutoProtectionPolicy;
import com.google.cloud.backupdr.v1beta.BackupDRClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateAutoProtectionPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String autoProtectionPolicyId = "example-auto-protection-policy-id";
    updateAutoProtectionPolicy(projectId, locationId, autoProtectionPolicyId);
  }

  public static void updateAutoProtectionPolicy(
      String projectId, String locationId, String autoProtectionPolicyId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (BackupDRClient client = BackupDRClient.create()) {
      AutoProtectionPolicy autoProtectionPolicy =
          AutoProtectionPolicy.newBuilder()
              .setName(
                  String.format(
                      "projects/%s/locations/%s/autoProtectionPolicies/%s",
                      projectId, locationId, autoProtectionPolicyId))
              .setDescription("Updated auto protection policy description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Wait for the long-running operation to complete.
      AutoProtectionPolicy response =
          client
              .updateAutoProtectionPolicyAsync(autoProtectionPolicy, updateMask)
              .get(5, TimeUnit.MINUTES);

      System.out.println("Updated auto protection policy: " + response.getName());
    }
  }
}
// [END backupdr_v1beta_backupdr_autoprotectionpolicy_update]