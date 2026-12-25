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

package com.google.cloud.retail.v2;

// [START retail_v2_controlservice_controls_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.CatalogName;
import com.google.cloud.retail.v2.Control;
import com.google.cloud.retail.v2.ControlServiceClient;

public class ListControls {

  public static void main(String[] args) throws Exception {
    // Retail controls are typically created in the 'global' location.
    String locationId = "global";
    // Specify the catalog ID, typically 'default_catalog'.
    String catalogId = "default_catalog";
    String projectId = "example-project-id";

    listControls(locationId, catalogId, projectId);
  }

  public static void listControls(String locationId, String catalogId, String projectId)
      throws Exception {
    try (ControlServiceClient client = ControlServiceClient.create()) {
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();

      for (Control control : client.listControls(parent).iterateAll()) {
        System.out.println("Control name: " + control.getName());
        System.out.println("Display name: " + control.getDisplayName());
        System.out.println("Solution types: " + control.getSolutionTypesList());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListControls request failed for catalog "
              + catalogId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_controlservice_controls_list]