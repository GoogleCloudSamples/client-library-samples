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

package com.google.cloud.translate.v3;

// [START translate_v3_translationservice_model_get]
import com.google.cloud.translate.v3.GetModelRequest;
import com.google.cloud.translate.v3.Model;
import com.google.cloud.translate.v3.ModelName;
import com.google.cloud.translate.v3.TranslationServiceClient;
import java.io.IOException;

public class GetModel {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String modelId = "example-model-id";
    getModel(projectId, locationId, modelId);
  }

  public static void getModel(String projectId, String locationId, String modelId)
      throws IOException {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String name = ModelName.of(projectId, locationId, modelId).toString();
      GetModelRequest request = GetModelRequest.newBuilder().setName(name).build();

      Model response = client.getModel(request);

      System.out.printf("Model name: %s%n", response.getName());
      System.out.printf("Display name: %s%n", response.getDisplayName());
    }
  }
}
// [END translate_v3_translationservice_model_get]