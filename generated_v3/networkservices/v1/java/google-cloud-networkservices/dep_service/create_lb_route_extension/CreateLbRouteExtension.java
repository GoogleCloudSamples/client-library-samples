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

package com.google.cloud.networkservices.v1;

// [START networkservices_v1_depservice_lbrouteextension_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkservices.v1.DepServiceClient;
import com.google.cloud.networkservices.v1.ExtensionChain;
import com.google.cloud.networkservices.v1.LbRouteExtension;
import com.google.cloud.networkservices.v1.LoadBalancingScheme;
import com.google.protobuf.Duration;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateLbRouteExtension {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String lbRouteExtensionId = "example-lb-route-extension-id";
    String forwardingRuleId = "example-forwarding-rule-id";
    String backendServiceId = "example-backend-service-id";
    createLbRouteExtension(
        projectId, locationId, lbRouteExtensionId, forwardingRuleId, backendServiceId);
  }

  public static void createLbRouteExtension(
      String projectId,
      String locationId,
      String lbRouteExtensionId,
      String forwardingRuleId,
      String backendServiceId)
      throws Exception {
    try (DepServiceClient client = DepServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      String forwardingRule =
          "global".equalsIgnoreCase(locationId)
              ? String.format(
                  "projects/%s/global/forwardingRules/%s", projectId, forwardingRuleId)
              : String.format(
                  "projects/%s/regions/%s/forwardingRules/%s",
                  projectId, locationId, forwardingRuleId);

      String backendService =
          "global".equalsIgnoreCase(locationId)
              ? String.format(
                  "https://www.googleapis.com/compute/v1/projects/%s/global/backendServices/%s",
                  projectId, backendServiceId)
              : String.format(
                  "https://www.googleapis.com/compute/v1/projects/%s/regions/%s/backendServices/%s",
                  projectId, locationId, backendServiceId);

      ExtensionChain.Extension extension =
          ExtensionChain.Extension.newBuilder()
              .setName("default-extension")
              .setAuthority("ext.example.com")
              .setService(backendService)
              .setTimeout(Duration.newBuilder().setSeconds(0).setNanos(100_000_000).build())
              .build();

      ExtensionChain extensionChain =
          ExtensionChain.newBuilder()
              .setName("default-chain")
              .setMatchCondition(
                  ExtensionChain.MatchCondition.newBuilder()
                      .setCelExpression("true")
                      .build())
              .addExtensions(extension)
              .build();

      LbRouteExtension lbRouteExtension =
          LbRouteExtension.newBuilder()
              .setLoadBalancingScheme(LoadBalancingScheme.INTERNAL_MANAGED)
              .addForwardingRules(forwardingRule)
              .addExtensionChains(extensionChain)
              .build();

      LbRouteExtension response =
          client
              .createLbRouteExtensionAsync(parent, lbRouteExtension, lbRouteExtensionId)
              .get(5, TimeUnit.MINUTES);

      System.out.println("Created route extension: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Check that the ID is not already in use or choose a different ID: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateLbRouteExtension request failed for route extension "
              + lbRouteExtensionId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | ExecutionException | TimeoutException e) {
      System.err.println(
          "Error: CreateLbRouteExtension operation failed for route extension "
              + lbRouteExtensionId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      if (e instanceof InterruptedException) {
        Thread.currentThread().interrupt();
      }
    }
  }
}
// [END networkservices_v1_depservice_lbrouteextension_create]