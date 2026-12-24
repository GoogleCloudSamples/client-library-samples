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

// [START networksecurity_v1_intercept_interceptdeployment_create]
import com.google.cloud.networksecurity.v1.InterceptClient;
import com.google.cloud.networksecurity.v1.InterceptDeployment;
import com.google.cloud.networksecurity.v1.InterceptSettings;

public class CreateInterceptDeployment {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String interceptDeploymentId = "example-intercept_deployment_id";
    String forwardingRuleId = "example-forwarding_rule_id";
    String interceptDeploymentGroupId = "example-intercept_deployment_group_id";
    createInterceptDeployment(
        projectId,
        locationId,
        interceptDeploymentId,
        forwardingRuleId,
        interceptDeploymentGroupId);
  }

  public static void createInterceptDeployment(
      String projectId,
      String locationId,
      String interceptDeploymentId,
      String forwardingRuleId,
      String interceptDeploymentGroupId)
      throws Exception {
    InterceptSettings settings =
        InterceptSettings.newBuilder()
            .setTransportChannelProvider(
                InterceptSettings.defaultGrpcTransportProviderBuilder()
                    .setMaxInboundMetadataSize(65536)
                    .build())
            .build();
    try (InterceptClient client = InterceptClient.create(settings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      int lastDash = locationId.lastIndexOf('-');
      String region =
          locationId.matches(".*-[a-z]$") && lastDash > 0
              ? locationId.substring(0, lastDash)
              : locationId;
      String forwardingRule =
          String.format(
              "projects/%s/regions/%s/forwardingRules/%s",
              projectId, region, forwardingRuleId);
      String interceptDeploymentGroup =
          String.format(
              "projects/%s/locations/global/interceptDeploymentGroups/%s",
              projectId, interceptDeploymentGroupId);

      InterceptDeployment interceptDeployment =
          InterceptDeployment.newBuilder()
              .setForwardingRule(forwardingRule)
              .setInterceptDeploymentGroup(interceptDeploymentGroup)
              .setDescription("Sample Intercept Deployment")
              .build();

      InterceptDeployment response =
          client
              .createInterceptDeploymentAsync(parent, interceptDeployment, interceptDeploymentId)
              .get();

      System.out.println("Intercept Deployment created: " + response.getName());
    }
  }
}
// [END networksecurity_v1_intercept_interceptdeployment_create]