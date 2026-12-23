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

// [START networkservices_v1_networkservices_mesh_update]
import com.google.api.gax.rpc.ApiException;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateMesh {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String meshId = "example-mesh_id";
    updateMesh(projectId, locationId, meshId);
  }

  public static void updateMesh(String projectId, String locationId, String meshId)
      throws Exception {
    try (NetworkServicesClient client = NetworkServicesClient.create()) {
      Mesh mesh =
          Mesh.newBuilder()
              .setName(MeshName.of(projectId, locationId, meshId).toString())
              .setDescription("Updated mesh description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Wait for the long-running operation to complete.
      Mesh response = client.updateMeshAsync(mesh, updateMask).get();
      System.out.println("Updated mesh: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateMesh request failed for mesh "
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
// [END networkservices_v1_networkservices_mesh_update]