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

// [START modelarmor_v1_modelarmor_template_get]
import com.google.cloud.modelarmor.v1.ModelArmorClient;
import com.google.cloud.modelarmor.v1.ModelArmorSettings;
import com.google.cloud.modelarmor.v1.Template;
import com.google.cloud.modelarmor.v1.TemplateName;
import java.io.IOException;

public class GetTemplate {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String templateId = "example-template_id";
    getTemplate(projectId, locationId, templateId);
  }

  /** Retrieves an existing Model Armor template from the specified project and location. */
  public static void getTemplate(String projectId, String locationId, String templateId)
      throws IOException {
    String apiEndpoint = String.format("modelarmor.%s.rep.googleapis.com:443", locationId);
    ModelArmorSettings settings =
        ModelArmorSettings.newBuilder().setEndpoint(apiEndpoint).build();
    try (ModelArmorClient client = ModelArmorClient.create(settings)) {
      String name = TemplateName.of(projectId, locationId, templateId).toString();
      Template response = client.getTemplate(name);

      System.out.println("Retrieved template: " + response.getName());
    }
  }
}
// [END modelarmor_v1_modelarmor_template_get]