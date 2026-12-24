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

// [START networkservices_v1_networkservices_meshrouteviews_list]
import com.google.cloud.networkservices.v1.ListMeshRouteViewsRequest;
import com.google.cloud.networkservices.v1.MeshRouteView;
import com.google.cloud.networkservices.v1.NetworkServicesClient;

public class ListMeshRouteViews {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String meshId = "example-mesh_id";
    listMeshRouteViews(projectId, locationId, meshId);
  }

  public static void listMeshRouteViews(String projectId, String locationId, String meshId)
      throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/meshes/%s", projectId, locationId, meshId);
      ListMeshRouteViewsRequest request =
          ListMeshRouteViewsRequest.newBuilder().setParent(parent).build();

      int count = 0;
      for (MeshRouteView meshRouteView : client.listMeshRouteViews(request).iterateAll()) {
        System.out.println("Mesh route view: " + meshRouteView.getName());
        count++;
      }
      System.out.println("Listed " + count + " mesh route view(s) for mesh: " + parent);
    }
  }
}
// [END networkservices_v1_networkservices_meshrouteviews_list]