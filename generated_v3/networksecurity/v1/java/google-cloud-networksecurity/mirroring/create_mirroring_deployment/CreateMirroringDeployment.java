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

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_mirroring_mirroringdeployment_create]
import com.google.cloud.networksecurity.v1.CreateMirroringDeploymentRequest;
import com.google.cloud.networksecurity.v1.MirroringClient;
import com.google.cloud.networksecurity.v1.MirroringDeployment;
import com.google.cloud.networksecurity.v1.MirroringSettings;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateMirroringDeployment {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException {
    String projectId = "example-project-id";
    String locationId = "us-central1-a";
    String mirroringDeploymentId = "example-mirroring-deployment-id";
    String mirroringDeploymentGroupId = "example-mirroring-deployment-group-id";
    String forwardingRuleId = "example-forwarding-rule-id";
    createMirroringDeployment(
        projectId, locationId, mirroringDeploymentId, mirroringDeploymentGroupId, forwardingRuleId);
  }

  /**
   * Creates a mirroring deployment in the specified project and zone.
   */
  public static void createMirroringDeployment(
      String projectId,
      String locationId,
      String mirroringDeploymentId,
      String mirroringDeploymentGroupId,
      String forwardingRuleId)
      throws IOException, ExecutionException, InterruptedException {
    MirroringSettings settings =
        MirroringSettings.newBuilder()
            .setTransportChannelProvider(
                MirroringSettings.defaultGrpcTransportProviderBuilder()
                    .setMaxInboundMetadataSize(65536)
                    .build())
            .build();
    try (MirroringClient client = MirroringClient.create(settings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      // Forwarding rules are regional; derive the region from the zone when applicable.
      String region =
          locationId.contains("-") && locationId.lastIndexOf('-') > locationId.indexOf('-')
              ? locationId.substring(0, locationId.lastIndexOf('-'))
              : locationId;
      String forwardingRule =
          forwardingRuleId.startsWith("projects/")
              ? forwardingRuleId
              : String.format(
                  "projects/%s/regions/%s/forwardingRules/%s", projectId, region, forwardingRuleId);

      String mirroringDeploymentGroup =
          mirroringDeploymentGroupId.startsWith("projects/")
              ? mirroringDeploymentGroupId
              : String.format(
                  "projects/%s/locations/global/mirroringDeploymentGroups/%s",
                  projectId, mirroringDeploymentGroupId);

      MirroringDeployment mirroringDeployment =
          MirroringDeployment.newBuilder()
              .setMirroringDeploymentGroup(mirroringDeploymentGroup)
              .setForwardingRule(forwardingRule)
              .build();

      CreateMirroringDeploymentRequest request =
          CreateMirroringDeploymentRequest.newBuilder()
              .setParent(parent)
              .setMirroringDeploymentId(mirroringDeploymentId)
              .setMirroringDeployment(mirroringDeployment)
              .build();

      // CreateMirroringDeployment is a long-running operation; wait for completion.
      MirroringDeployment response = client.createMirroringDeploymentAsync(request).get();
      System.out.printf("Created mirroring deployment: %s%n", response.getName());
      if (response.hasCreateTime()) {
        System.out.printf("Create time: %s%n", response.getCreateTime().getSeconds());
      }
      System.out.printf("Forwarding rule: %s%n", response.getForwardingRule());
      System.out.printf("Mirroring deployment group: %s%n", response.getMirroringDeploymentGroup());
      System.out.printf("State: %s%n", response.getState());
    }
  }
}
// [END networksecurity_v1_mirroring_mirroringdeployment_create]