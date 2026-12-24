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

package com.google.cloud.modelarmor.v1beta;

// [START modelarmor_v1beta_modelarmor_template_delete]
import com.google.cloud.modelarmor.v1beta.ModelArmorClient;
import com.google.cloud.modelarmor.v1beta.ModelArmorSettings;
import com.google.cloud.modelarmor.v1beta.TemplateName;

public class DeleteTemplate {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String templateId = "example-template_id";
    deleteTemplate(projectId, locationId, templateId);
  }

  /** Deletes a Model Armor template in the specified project and location. */
  public static void deleteTemplate(String projectId, String locationId, String templateId)
      throws Exception {
    String endpoint = String.format("modelarmor.%s.rep.googleapis.com:443", locationId);
    ModelArmorSettings settings = ModelArmorSettings.newBuilder().setEndpoint(endpoint).build();
    // Initialize the client. This client can be reused for multiple requests.
    try (ModelArmorClient client = ModelArmorClient.create(settings)) {
      String name = TemplateName.of(projectId, locationId, templateId).toString();
      client.deleteTemplate(name);
      System.out.println("Deleted template: " + name);
    }
  }
}
// [END modelarmor_v1beta_modelarmor_template_delete]