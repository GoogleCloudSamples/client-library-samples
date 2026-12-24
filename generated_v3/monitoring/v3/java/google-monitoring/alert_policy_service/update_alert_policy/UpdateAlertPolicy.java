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

package com.google.cloud.monitoring.v3;

// [START monitoring_v3_alertpolicyservice_alertpolicy_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.monitoring.v3.AlertPolicyServiceClient;
import com.google.monitoring.v3.AlertPolicy;
import com.google.monitoring.v3.AlertPolicyName;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateAlertPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String alertPolicyId = "example-alert_policy_id";
    updateAlertPolicy(projectId, alertPolicyId);
  }

  public static void updateAlertPolicy(String projectId, String alertPolicyId) throws Exception {
    try (AlertPolicyServiceClient client = AlertPolicyServiceClient.create()) {
      // Build the policy with updated attributes and target resource name
      AlertPolicy alertPolicy =
          AlertPolicy.newBuilder()
              .setName(AlertPolicyName.of(projectId, alertPolicyId).toString())
              .setDisplayName("Updated Alert Policy Display Name")
              .build();

      // Specify which fields to overwrite in the alert policy
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      AlertPolicy updatedPolicy = client.updateAlertPolicy(updateMask, alertPolicy);
      System.out.println("Updated alert policy: " + updatedPolicy.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the alert policy exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateAlertPolicy request failed for alert policy "
              + alertPolicyId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END monitoring_v3_alertpolicyservice_alertpolicy_update]