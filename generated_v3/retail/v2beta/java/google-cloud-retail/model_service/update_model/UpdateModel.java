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

// [START retail_v2beta_modelservice_model_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2beta.Model;
import com.google.cloud.retail.v2beta.ModelName;
import com.google.cloud.retail.v2beta.ModelServiceClient;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateModel {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String modelId = "example-model_id";
    updateModel(projectId, locationId, catalogId, modelId);
  }

  public static void updateModel(
      String projectId, String locationId, String catalogId, String modelId) throws Exception {
    try (ModelServiceClient client = ModelServiceClient.create()) {
      Model model =
          Model.newBuilder()
              .setName(ModelName.of(projectId, locationId, catalogId, modelId).toString())
              .setPeriodicTuningState(Model.PeriodicTuningState.PERIODIC_TUNING_DISABLED)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("periodic_tuning_state").build();

      Model updatedModel = client.updateModel(model, updateMask);

      System.out.println("Updated model: " + updatedModel.getName());
      System.out.println("Periodic tuning state: " + updatedModel.getPeriodicTuningState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the model exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateModel request failed for model %s in catalog %s, location %s,"
                  + " project %s: %s",
              modelId, catalogId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to create ModelServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2beta_modelservice_model_update]