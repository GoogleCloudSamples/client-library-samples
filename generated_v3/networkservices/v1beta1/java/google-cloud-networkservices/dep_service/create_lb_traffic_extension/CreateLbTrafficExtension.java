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

package com.google.cloud.networkservices.v1beta1;

// [START networkservices_v1beta1_depservice_lbtrafficextension_create]
import com.google.cloud.networkservices.v1beta1.DepServiceClient;
import com.google.cloud.networkservices.v1beta1.EventType;
import com.google.cloud.networkservices.v1beta1.ExtensionChain;
import com.google.cloud.networkservices.v1beta1.LbTrafficExtension;
import com.google.cloud.networkservices.v1beta1.LoadBalancingScheme;
import com.google.protobuf.Duration;
import java.util.concurrent.TimeUnit;

public class CreateLbTrafficExtension {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String lbTrafficExtensionId = "example-lb-traffic-extension-id";
    createLbTrafficExtension(projectId, locationId, lbTrafficExtensionId);
  }

  /**
   * Creates an LbTrafficExtension resource in the specified project and location.
   */
  public static void createLbTrafficExtension(
      String projectId, String locationId, String lbTrafficExtensionId) throws Exception {
    try (DepServiceClient client = DepServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ExtensionChain.Extension extension =
          ExtensionChain.Extension.newBuilder()
              .setName("example-extension")
              .setAuthority("example.com")
              .setService(
                  String.format(
                      "https://www.googleapis.com/compute/v1/projects/%s/regions/%s/backendServices/example-backend-service",
                      projectId, locationId))
              .addSupportedEvents(EventType.REQUEST_HEADERS)
              .setTimeout(Duration.newBuilder().setNanos(100_000_000).build())
              .build();

      ExtensionChain extensionChain =
          ExtensionChain.newBuilder()
              .setName("example-chain")
              .setMatchCondition(
                  ExtensionChain.MatchCondition.newBuilder()
                      .setCelExpression("true")
                      .build())
              .addExtensions(extension)
              .build();

      LbTrafficExtension lbTrafficExtension =
          LbTrafficExtension.newBuilder()
              .setLoadBalancingScheme(LoadBalancingScheme.INTERNAL_MANAGED)
              .addForwardingRules(
                  String.format(
                      "https://www.googleapis.com/compute/v1/projects/%s/regions/%s/forwardingRules/example-forwarding-rule",
                      projectId, locationId))
              .addExtensionChains(extensionChain)
              .build();

      // CreateLbTrafficExtension is a long-running operation; wait for completion.
      LbTrafficExtension response =
          client
              .createLbTrafficExtensionAsync(parent, lbTrafficExtension, lbTrafficExtensionId)
              .get(5, TimeUnit.MINUTES);

      System.out.println("Created LbTrafficExtension: " + response.getName());
    }
  }
}
// [END networkservices_v1beta1_depservice_lbtrafficextension_create]