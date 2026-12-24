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

// [START retail_v2alpha_modelservice_pause_model]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.Model;
import com.google.cloud.retail.v2alpha.ModelServiceClient;
import com.google.cloud.retail.v2alpha.PauseModelRequest;
import java.io.IOException;

public class PauseModel {

  public static void main(String[] args) throws Exception {
    String locationId = "global";
    String catalogId = "default_catalog";
    String modelId = "example-model-id";
    String projectId = "example-project-id";
    pauseModel(locationId, catalogId, modelId, projectId);
  }

  public static void pauseModel(
      String locationId, String catalogId, String modelId, String projectId) throws Exception {
    try (ModelServiceClient client = ModelServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/catalogs/%s/models/%s",
              projectId, locationId, catalogId, modelId);

      PauseModelRequest request = PauseModelRequest.newBuilder().setName(name).build();
      Model response = client.pauseModel(request);

      System.out.println("Paused model: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: PauseModel request failed for model "
              + modelId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_modelservice_pause_model]