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

package com.google.cloud.osconfig.v1;

// [START osconfig_v1_osconfigzonalservice_ospolicyassignment_create]
import com.google.cloud.osconfig.v1.OSPolicy;
import com.google.cloud.osconfig.v1.OSPolicyAssignment;
import com.google.cloud.osconfig.v1.OsConfigZonalServiceClient;
import com.google.protobuf.Duration;

public class CreateOsPolicyAssignment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1-a";
    String osPolicyAssignmentId = "example-assignment-id";
    createOsPolicyAssignment(projectId, locationId, osPolicyAssignmentId);
  }

  public static void createOsPolicyAssignment(
      String projectId, String locationId, String osPolicyAssignmentId) throws Exception {
    try (OsConfigZonalServiceClient client = OsConfigZonalServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      OSPolicy.Resource.FileResource fileResource =
          OSPolicy.Resource.FileResource.newBuilder()
              .setPath("/tmp/example.txt")
              .setState(OSPolicy.Resource.FileResource.DesiredState.PRESENT)
              .setContent("configured")
              .build();

      OSPolicy.Resource resource =
          OSPolicy.Resource.newBuilder()
              .setId("example-resource")
              .setFile(fileResource)
              .build();

      OSPolicy.ResourceGroup resourceGroup =
          OSPolicy.ResourceGroup.newBuilder()
              .addResources(resource)
              .build();

      OSPolicy osPolicy =
          OSPolicy.newBuilder()
              .setId("example-policy")
              .setMode(OSPolicy.Mode.VALIDATION)
              .addResourceGroups(resourceGroup)
              .build();

      OSPolicyAssignment.InstanceFilter instanceFilter =
          OSPolicyAssignment.InstanceFilter.newBuilder()
              .addInclusionLabels(
                  OSPolicyAssignment.LabelSet.newBuilder()
                      .putLabels("env", "example")
                      .build())
              .build();

      OSPolicyAssignment.Rollout.Builder rolloutBuilder =
          OSPolicyAssignment.Rollout.newBuilder()
              .setMinWaitDuration(Duration.newBuilder().setSeconds(60).build());
      rolloutBuilder.getDisruptionBudgetBuilder().setPercent(100);
      OSPolicyAssignment.Rollout rollout = rolloutBuilder.build();

      OSPolicyAssignment osPolicyAssignment =
          OSPolicyAssignment.newBuilder()
              .addOsPolicies(osPolicy)
              .setInstanceFilter(instanceFilter)
              .setRollout(rollout)
              .build();

      OSPolicyAssignment response =
          client
              .createOSPolicyAssignmentAsync(parent, osPolicyAssignment, osPolicyAssignmentId)
              .get();

      System.out.println("OS Policy Assignment created: " + response.getName());
    }
  }
}
// [END osconfig_v1_osconfigzonalservice_ospolicyassignment_create]