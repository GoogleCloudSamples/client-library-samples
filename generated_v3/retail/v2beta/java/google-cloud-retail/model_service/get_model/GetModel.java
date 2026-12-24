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

// [START retail_v2beta_modelservice_model_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2beta.Model;
import com.google.cloud.retail.v2beta.ModelName;
import com.google.cloud.retail.v2beta.ModelServiceClient;
import java.io.IOException;

public class GetModel {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String modelId = "example-model_id";
    String projectId = "example-project_id";
    getModel(locationId, catalogId, modelId, projectId);
  }

  public static void getModel(String locationId, String catalogId, String modelId, String projectId)
      throws Exception {
    try (ModelServiceClient client = ModelServiceClient.create()) {
      String name = ModelName.of(projectId, locationId, catalogId, modelId).toString();

      Model response = client.getModel(name);
      System.out.println("Model retrieved: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("Type: " + response.getType());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetModel request failed for model "
              + modelId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2beta_modelservice_model_get]