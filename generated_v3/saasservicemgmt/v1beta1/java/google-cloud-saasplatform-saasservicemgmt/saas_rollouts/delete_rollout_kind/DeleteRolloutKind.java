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

package com.google.cloud.saasservicemgmt.v1beta1;

// [START saasservicemgmt_v1beta1_saasrollouts_rolloutkind_delete]
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasRolloutsClient;
import com.google.cloud.saasplatform.saasservicemgmt.v1beta1.SaasRolloutsSettings;

public class DeleteRolloutKind {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String rolloutKindId = "example-rollout-kind-id";
    deleteRolloutKind(projectId, locationId, rolloutKindId);
  }

  /** Deletes a RolloutKind resource. */
  public static void deleteRolloutKind(
      String projectId, String locationId, String rolloutKindId) throws Exception {
    SaasRolloutsSettings settings = SaasRolloutsSettings.newHttpJsonBuilder().build();
    try (SaasRolloutsClient client = SaasRolloutsClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/rolloutKinds/%s", projectId, locationId, rolloutKindId);

      client.deleteRolloutKind(name);
      System.out.println("Deleted RolloutKind: " + name);
    }
  }
}
// [END saasservicemgmt_v1beta1_saasrollouts_rolloutkind_delete]