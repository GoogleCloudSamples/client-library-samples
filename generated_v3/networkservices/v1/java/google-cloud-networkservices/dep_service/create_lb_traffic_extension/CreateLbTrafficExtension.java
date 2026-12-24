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

// [START networkservices_v1_depservice_lbtrafficextension_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.Duration;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateLbTrafficExtension {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String lbTrafficExtensionId = "example-lb_traffic_extension_id";
    String backendServiceId = "example-backend_service_id";
    createLbTrafficExtension(projectId, locationId, lbTrafficExtensionId, backendServiceId);
  }

  public static void createLbTrafficExtension(
      String projectId,
      String locationId,
      String lbTrafficExtensionId,
      String backendServiceId)
      throws Exception {
    try (DepServiceClient client = DepServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ExtensionChain.Extension extension =
          ExtensionChain.Extension.newBuilder()
              .setName("ext1")
              .setService(
                  String.format(
                      "https://www.googleapis.com/compute/v1/projects/%s/regions/%s/backendServices/%s",
                      projectId, locationId, backendServiceId))
              .setAuthority("ext.example.com")
              .setTimeout(Duration.newBuilder().setNanos(100_000_000).build())
              .addSupportedEvents(EventType.REQUEST_HEADERS)
              .setFailOpen(false)
              .build();

      ExtensionChain extensionChain =
          ExtensionChain.newBuilder()
              .setName("chain1")
              .setMatchCondition(
                  ExtensionChain.MatchCondition.newBuilder()
                      .setCelExpression("request.host == \"example.com\"")
                      .build())
              .addExtensions(extension)
              .build();

      String forwardingRule =
          String.format(
              "https://www.googleapis.com/compute/v1/projects/%s/regions/%s/forwardingRules/%s",
              projectId, locationId, "example-forwarding-rule");

      LbTrafficExtension lbTrafficExtension =
          LbTrafficExtension.newBuilder()
              .setLoadBalancingScheme(LoadBalancingScheme.INTERNAL_MANAGED)
              .addForwardingRules(forwardingRule)
              .addExtensionChains(extensionChain)
              .build();

      // Block until extension creation completes
      LbTrafficExtension response =
          client
              .createLbTrafficExtensionAsync(parent, lbTrafficExtension, lbTrafficExtensionId)
              .get();
      System.out.println("Created LB traffic extension: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Check that the extension ID is unique within the location: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateLbTrafficExtension request failed for traffic extension "
              + lbTrafficExtensionId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: CreateLbTrafficExtension operation failed for traffic extension "
              + lbTrafficExtensionId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: CreateLbTrafficExtension operation was interrupted for traffic extension "
              + lbTrafficExtensionId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    }
  }
}
// [END networkservices_v1_depservice_lbtrafficextension_create]