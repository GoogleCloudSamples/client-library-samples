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

// [START dataproc_v1_autoscalingpolicyservice_autoscalingpolicies_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataproc.v1.AutoscalingPolicy;
import com.google.cloud.dataproc.v1.AutoscalingPolicyServiceClient;
import com.google.cloud.dataproc.v1.AutoscalingPolicyServiceSettings;

public class ListAutoscalingPolicies {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listAutoscalingPolicies(projectId, locationId);
  }

  public static void listAutoscalingPolicies(String projectId, String locationId) throws Exception {
    String endpoint = String.format("%s-dataproc.googleapis.com:443", locationId);
    AutoscalingPolicyServiceSettings settings =
        AutoscalingPolicyServiceSettings.newBuilder().setEndpoint(endpoint).build();

    try (AutoscalingPolicyServiceClient client = AutoscalingPolicyServiceClient.create(settings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      for (AutoscalingPolicy policy : client.listAutoscalingPolicies(parent).iterateAll()) {
        System.out.println("Autoscaling policy ID: " + policy.getId());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListAutoscalingPolicies request failed for location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataproc_v1_autoscalingpolicyservice_autoscalingpolicies_list]