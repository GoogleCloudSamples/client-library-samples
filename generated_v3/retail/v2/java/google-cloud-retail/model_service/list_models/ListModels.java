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

// [START retail_v2_modelservice_models_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2.CatalogName;
import com.google.cloud.retail.v2.ListModelsRequest;
import com.google.cloud.retail.v2.Model;
import com.google.cloud.retail.v2.ModelServiceClient;

public class ListModels {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String projectId = "example-project_id";
    listModels(locationId, catalogId, projectId);
  }

  public static void listModels(String locationId, String catalogId, String projectId)
      throws Exception {
    try (ModelServiceClient client = ModelServiceClient.create()) {
      String parent = CatalogName.of(projectId, locationId, catalogId).toString();
      ListModelsRequest request = ListModelsRequest.newBuilder().setParent(parent).build();

      for (Model model : client.listModels(request).iterateAll()) {
        System.out.println("Model name: " + model.getName());
        System.out.println("Display name: " + model.getDisplayName());
        System.out.println("Type: " + model.getType());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the catalog exists and the IDs are correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ListModels request failed for catalog "
              + catalogId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_modelservice_models_list]