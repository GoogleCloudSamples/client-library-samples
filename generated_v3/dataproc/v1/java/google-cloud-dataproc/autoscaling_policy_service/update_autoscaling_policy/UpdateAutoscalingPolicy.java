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

package com.google.cloud.dataproc.v1;

// [START dataproc_v1_autoscalingpolicyservice_autoscalingpolicy_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataproc.v1.AutoscalingPolicy;
import com.google.cloud.dataproc.v1.AutoscalingPolicyServiceClient;
import com.google.cloud.dataproc.v1.AutoscalingPolicyServiceSettings;
import com.google.cloud.dataproc.v1.InstanceGroupAutoscalingPolicyConfig;
import java.io.IOException;

public class UpdateAutoscalingPolicy {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String autoscalingPolicyId = "example-autoscaling-policy-id";
    updateAutoscalingPolicy(projectId, locationId, autoscalingPolicyId);
  }

  public static void updateAutoscalingPolicy(
      String projectId, String locationId, String autoscalingPolicyId) throws Exception {
    // Configure regional endpoint for Dataproc resources.
    String endpoint =
        "global".equals(locationId)
            ? "dataproc.googleapis.com:443"
            : String.format("%s-dataproc.googleapis.com:443", locationId);
    AutoscalingPolicyServiceSettings settings =
        AutoscalingPolicyServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (AutoscalingPolicyServiceClient client = AutoscalingPolicyServiceClient.create(settings)) {
      String policyPath =
          String.format(
              "projects/%s/locations/%s/autoscalingPolicies/%s",
              projectId, locationId, autoscalingPolicyId);

      // Retrieve existing policy to perform a full update without overwriting unspecified fields.
      AutoscalingPolicy existingPolicy = client.getAutoscalingPolicy(policyPath);

      // Modify mutable fields while preserving remaining configuration.
      InstanceGroupAutoscalingPolicyConfig workerConfig =
          existingPolicy.getWorkerConfig().toBuilder().setMaxInstances(10).build();

      AutoscalingPolicy policy =
          existingPolicy.toBuilder()
              .setName(policyPath)
              .setWorkerConfig(workerConfig)
              .build();

      AutoscalingPolicy updatedPolicy = client.updateAutoscalingPolicy(policy);
      System.out.println("Updated autoscaling policy: " + updatedPolicy.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateAutoscalingPolicy request failed for policy %s in location %s of project %s: %s",
              autoscalingPolicyId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to initialize AutoscalingPolicyServiceClient for location %s of project %s: %s",
              locationId, projectId, e.getMessage()));
    }
  }
}
// [END dataproc_v1_autoscalingpolicyservice_autoscalingpolicy_update]