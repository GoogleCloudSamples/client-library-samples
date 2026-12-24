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

// [START networkservices_v1_depservice_lbrouteextension_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class UpdateLbRouteExtension {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String lbRouteExtensionId = "example-lb-route-extension-id";
    updateLbRouteExtension(projectId, locationId, lbRouteExtensionId);
  }

  public static void updateLbRouteExtension(
      String projectId, String locationId, String lbRouteExtensionId) throws Exception {
    try (DepServiceClient client = DepServiceClient.create()) {
      String routeExtensionName =
          String.format(
              "projects/%s/locations/%s/lbRouteExtensions/%s",
              projectId, locationId, lbRouteExtensionId);

      LbRouteExtension lbRouteExtension =
          LbRouteExtension.newBuilder()
              .setName(routeExtensionName)
              .setDescription("Updated description for the route extension")
              .build();

      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // UpdateLbRouteExtension is a long-running operation; wait for it to complete.
      LbRouteExtension response =
          client.updateLbRouteExtensionAsync(lbRouteExtension, updateMask).get(3, TimeUnit.MINUTES);

      System.out.println("Updated LbRouteExtension: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateLbRouteExtension request failed for route extension %s in location %s"
                  + " in project %s: %s",
              lbRouteExtensionId, locationId, projectId, e.getMessage()));
    } catch (InterruptedException | ExecutionException | TimeoutException e) {
      System.err.println(
          String.format(
              "Error: Operation failed while updating route extension %s in location %s in project"
                  + " %s: %s",
              lbRouteExtensionId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create DepServiceClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END networkservices_v1_depservice_lbrouteextension_update]