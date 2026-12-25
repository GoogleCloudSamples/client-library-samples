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

package com.google.cloud.retail.v2beta;

// [START retail_v2beta_controlservice_controls_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.Control;
import com.google.cloud.retail.v2beta.ControlServiceClient;
import com.google.cloud.retail.v2beta.ListControlsRequest;
import java.io.IOException;

public class ListControls {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String projectId = "example-project_id";
    listControls(locationId, catalogId, projectId);
  }

  public static void listControls(String locationId, String catalogId, String projectId)
      throws Exception {
    // Construct the parent catalog resource name
    String parent =
        String.format("projects/%s/locations/%s/catalogs/%s", projectId, locationId, catalogId);

    try (ControlServiceClient client = ControlServiceClient.create()) {
      ListControlsRequest request = ListControlsRequest.newBuilder().setParent(parent).build();

      for (Control control : client.listControls(request).iterateAll()) {
        System.out.println("Control name: " + control.getName());
        System.out.println("Display name: " + control.getDisplayName());
        System.out.println("Solution types: " + control.getSolutionTypesList());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListControls request failed for catalog %s in project %s, location %s: %s",
              catalogId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END retail_v2beta_controlservice_controls_list]