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

// [START retail_v2_modelservice_resume_model]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2.Model;
import com.google.cloud.retail.v2.ModelName;
import com.google.cloud.retail.v2.ModelServiceClient;
import com.google.cloud.retail.v2.ResumeModelRequest;
import java.io.IOException;

public class ResumeModel {

  public static void main(String[] args) throws Exception {
    String locationId = "global";
    String catalogId = "default_catalog";
    String modelId = "example-model-id";
    String projectId = "example-project-id";
    resumeModel(locationId, catalogId, modelId, projectId);
  }

  public static void resumeModel(
      String locationId, String catalogId, String modelId, String projectId) throws Exception {
    try (ModelServiceClient client = ModelServiceClient.create()) {
      String name = ModelName.of(projectId, locationId, catalogId, modelId).toString();
      ResumeModelRequest request = ResumeModelRequest.newBuilder().setName(name).build();

      Model response = client.resumeModel(request);
      System.out.println("Resumed model: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: ResumeModel request failed for model "
              + modelId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create ModelServiceClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2_modelservice_resume_model]