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

package com.google.cloud.modelarmor.v1;

// [START modelarmor_v1_modelarmor_sanitize_model_response]
import com.google.cloud.modelarmor.v1.DataItem;
import com.google.cloud.modelarmor.v1.ModelArmorClient;
import com.google.cloud.modelarmor.v1.ModelArmorSettings;
import com.google.cloud.modelarmor.v1.SanitizeModelResponseRequest;
import com.google.cloud.modelarmor.v1.SanitizeModelResponseResponse;

public class SanitizeModelResponse {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String templateId = "example-template-id";
    sanitizeModelResponse(projectId, locationId, templateId);
  }

  public static void sanitizeModelResponse(String projectId, String locationId, String templateId)
      throws Exception {
    String apiEndpoint = String.format("modelarmor.%s.rep.googleapis.com:443", locationId);
    ModelArmorSettings modelArmorSettings =
        ModelArmorSettings.newBuilder().setEndpoint(apiEndpoint).build();
    try (ModelArmorClient client = ModelArmorClient.create(modelArmorSettings)) {
      String name =
          String.format("projects/%s/locations/%s/templates/%s", projectId, locationId, templateId);
      DataItem modelResponseData =
          DataItem.newBuilder().setText("Sample model response content to inspect.").build();

      SanitizeModelResponseRequest request =
          SanitizeModelResponseRequest.newBuilder()
              .setName(name)
              .setModelResponseData(modelResponseData)
              .build();

      SanitizeModelResponseResponse response = client.sanitizeModelResponse(request);
      System.out.println("Sanitization result: " + response.getSanitizationResult());
    }
  }
}
// [END modelarmor_v1_modelarmor_sanitize_model_response]