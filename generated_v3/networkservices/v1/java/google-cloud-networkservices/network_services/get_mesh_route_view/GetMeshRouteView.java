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

// [START networkservices_v1_networkservices_meshrouteview_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networkservices.v1.GetMeshRouteViewRequest;
import com.google.cloud.networkservices.v1.MeshRouteView;
import com.google.cloud.networkservices.v1.NetworkServicesClient;
import java.io.IOException;

public class GetMeshRouteView {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String meshId = "example-mesh_id";
    String routeViewId = "example-route_view_id";
    getMeshRouteView(projectId, locationId, meshId, routeViewId);
  }

  public static void getMeshRouteView(
      String projectId, String locationId, String meshId, String routeViewId) throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/meshes/%s/routeViews/%s",
              projectId, locationId, meshId, routeViewId);

      GetMeshRouteViewRequest request =
          GetMeshRouteViewRequest.newBuilder().setName(name).build();

      MeshRouteView response = client.getMeshRouteView(request);
      System.out.println("Retrieved mesh route view: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetMeshRouteView request failed for route view "
              + routeViewId
              + " in mesh "
              + meshId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END networkservices_v1_networkservices_meshrouteview_get]