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

// [START retail_v2beta_modelservice_resume_model]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.retail.v2beta.Model;
import com.google.cloud.retail.v2beta.ModelServiceClient;
import com.google.cloud.retail.v2beta.ResumeModelRequest;
import java.io.IOException;

public class ResumeModel {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String modelId = "example-model_id";
    String projectId = "example-project_id";
    resumeModel(locationId, catalogId, modelId, projectId);
  }

  public static void resumeModel(
      String locationId, String catalogId, String modelId, String projectId) throws Exception {
    try (ModelServiceClient client = ModelServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/models/%s",
              projectId, locationId, catalogId, modelId);

      ResumeModelRequest request = ResumeModelRequest.newBuilder().setName(name).build();

      Model response = client.resumeModel(request);
      System.out.println("Resumed model: " + response.getName());
      System.out.println("Model training state: " + response.getTrainingState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the model exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ResumeModel request failed for model "
              + modelId
              + " in project "
              + projectId
              + " (location: "
              + locationId
              + "): "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create ModelServiceClient: " + e.getMessage());
    }
  }
}
// [END retail_v2beta_modelservice_resume_model]