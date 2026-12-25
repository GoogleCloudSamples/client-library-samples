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

// [START networkservices_v1beta1_depservice_lbrouteextension_get]
import com.google.cloud.networkservices.v1beta1.DepServiceClient;
import com.google.cloud.networkservices.v1beta1.LbRouteExtension;
import com.google.cloud.networkservices.v1beta1.LbRouteExtensionName;
import java.io.IOException;
import java.time.Instant;

public class GetLbRouteExtension {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String lbRouteExtensionId = "example-lb-route-extension-id";
    getLbRouteExtension(projectId, locationId, lbRouteExtensionId);
  }

  /** Retrieves details of an LbRouteExtension resource in a project and location. */
  public static void getLbRouteExtension(
      String projectId, String locationId, String lbRouteExtensionId) throws IOException {
    try (DepServiceClient client = DepServiceClient.create()) {
      String name = LbRouteExtensionName.of(projectId, locationId, lbRouteExtensionId).toString();
      LbRouteExtension response = client.getLbRouteExtension(name);
      System.out.println("Resource ID: " + response.getName());
      if (response.hasCreateTime()) {
        Instant createTime =
            Instant.ofEpochSecond(
                response.getCreateTime().getSeconds(), response.getCreateTime().getNanos());
        System.out.println("Creation Date: " + createTime);
      }
      System.out.println("Extension Chains Count: " + response.getExtensionChainsCount());
      System.out.println("Forwarding Rules Count: " + response.getForwardingRulesCount());
      System.out.println("Load Balancing Scheme: " + response.getLoadBalancingScheme());
    }
  }
}
// [END networkservices_v1beta1_depservice_lbrouteextension_get]