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

// [START networkservices_v1_depservice_lbrouteextension_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networkservices.v1.DepServiceClient;
import com.google.cloud.networkservices.v1.LbRouteExtension;

public class GetLbRouteExtension {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String lbRouteExtensionId = "example-lb_route_extension_id";
    getLbRouteExtension(projectId, locationId, lbRouteExtensionId);
  }

  public static void getLbRouteExtension(
      String projectId, String locationId, String lbRouteExtensionId) throws Exception {
    try (DepServiceClient client = DepServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/lbRouteExtensions/%s",
              projectId, locationId, lbRouteExtensionId);
      LbRouteExtension response = client.getLbRouteExtension(name);
      System.out.println("Retrieved route extension: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetLbRouteExtension request failed for route extension %s at location %s in"
                  + " project %s: %s",
              lbRouteExtensionId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END networkservices_v1_depservice_lbrouteextension_get]