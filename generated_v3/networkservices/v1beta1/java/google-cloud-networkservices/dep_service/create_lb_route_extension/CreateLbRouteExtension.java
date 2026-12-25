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

// [START networkservices_v1beta1_depservice_lbrouteextension_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.networkservices.v1beta1.DepServiceClient;
import com.google.cloud.networkservices.v1beta1.ExtensionChain;
import com.google.cloud.networkservices.v1beta1.LbRouteExtension;
import com.google.cloud.networkservices.v1beta1.LoadBalancingScheme;
import com.google.protobuf.Duration;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateLbRouteExtension {

  public static void main(String[] args) {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String lbRouteExtensionId = "example-lb_route_extension_id";
    String forwardingRuleId = "example-forwarding_rule_id";
    String backendServiceId = "example-backend_service_id";
    createLbRouteExtension(
        projectId, locationId, lbRouteExtensionId, forwardingRuleId, backendServiceId);
  }

  public static void createLbRouteExtension(
      String projectId,
      String locationId,
      String lbRouteExtensionId,
      String forwardingRuleId,
      String backendServiceId) {
    try (DepServiceClient client = DepServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ExtensionChain.Extension extension =
          ExtensionChain.Extension.newBuilder()
              .setName("callout-ext")
              .setAuthority("ext.example.com")
              .setService(
                  String.format(
                      "https://www.googleapis.com/compute/v1/projects/%s/regions/%s/backendServices/%s",
                      projectId, locationId, backendServiceId))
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

      String forwardingRule =
          String.format(
              "projects/%s/regions/%s/forwardingRules/%s",
              projectId, locationId, forwardingRuleId);

      LbRouteExtension lbRouteExtension =
          LbRouteExtension.newBuilder()
              .setLoadBalancingScheme(LoadBalancingScheme.INTERNAL_MANAGED)
              .addForwardingRules(forwardingRule)
              .addExtensionChains(extensionChain)
              .build();

      // Wait for the long-running operation to complete.
      LbRouteExtension response =
          client
              .createLbRouteExtensionAsync(parent, lbRouteExtension, lbRouteExtensionId)
              .get(3, TimeUnit.MINUTES);

      System.out.println("Created route extension: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateLbRouteExtension request failed for route extension %s in project %s"
                  + " and location %s: %s",
              lbRouteExtensionId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          String.format(
              "Error: CreateLbRouteExtension operation interrupted for route extension %s in"
                  + " project %s and location %s: %s",
              lbRouteExtensionId, projectId, locationId, e.getMessage()));
    } catch (ExecutionException | TimeoutException e) {
      System.err.println(
          String.format(
              "Error: CreateLbRouteExtension operation failed for route extension %s in project %s"
                  + " and location %s: %s",
              lbRouteExtensionId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create DepServiceClient for project %s and location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END networkservices_v1beta1_depservice_lbrouteextension_create]