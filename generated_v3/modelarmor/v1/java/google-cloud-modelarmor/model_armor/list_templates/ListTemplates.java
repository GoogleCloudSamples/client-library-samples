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

// [START modelarmor_v1_modelarmor_templates_list]
import com.google.cloud.modelarmor.v1.ListTemplatesRequest;
import com.google.cloud.modelarmor.v1.ModelArmorClient;
import com.google.cloud.modelarmor.v1.ModelArmorSettings;
import com.google.cloud.modelarmor.v1.Template;

public class ListTemplates {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listTemplates(projectId, locationId);
  }

  /** Lists Model Armor templates in the specified project and location. */
  public static void listTemplates(String projectId, String locationId) throws Exception {
    String apiEndpoint = String.format("modelarmor.%s.rep.googleapis.com:443", locationId);
    ModelArmorSettings modelArmorSettings =
        ModelArmorSettings.newBuilder().setEndpoint(apiEndpoint).build();
    try (ModelArmorClient client = ModelArmorClient.create(modelArmorSettings)) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListTemplatesRequest request =
          ListTemplatesRequest.newBuilder().setParent(parent).build();

      for (Template template : client.listTemplates(request).iterateAll()) {
        System.out.println("Template: " + template.getName());
        if (template.hasCreateTime()) {
          System.out.println("Create Time: " + template.getCreateTime().getSeconds());
        }
      }
    }
  }
}
// [END modelarmor_v1_modelarmor_templates_list]