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

package com.google.cloud.retail.v2alpha;

// [START retail_v2alpha_controlservice_controls_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2alpha.CatalogName;
import com.google.cloud.retail.v2alpha.Control;
import com.google.cloud.retail.v2alpha.ControlServiceClient;
import com.google.cloud.retail.v2alpha.ListControlsRequest;

public class ListControls {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String projectId = "example-project_id";
    listControls(locationId, catalogId, projectId);
  }

  public static void listControls(String locationId, String catalogId, String projectId)
      throws Exception {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();
      ListControlsRequest request = ListControlsRequest.newBuilder().setParent(parent).build();

      for (Control control : client.listControls(request).iterateAll()) {
        System.out.println("Control name: " + control.getName());
        System.out.println("Display name: " + control.getDisplayName());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ListControls request failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_controlservice_controls_list]