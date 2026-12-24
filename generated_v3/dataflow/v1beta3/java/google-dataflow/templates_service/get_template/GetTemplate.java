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

package com.google.dataflow.v1beta3;

// [START dataflow_v1beta3_templatesservice_template_get]
import com.google.api.gax.rpc.ApiException;
import com.google.dataflow.v1beta3.GetTemplateRequest;
import com.google.dataflow.v1beta3.GetTemplateResponse;
import com.google.dataflow.v1beta3.TemplatesServiceClient;
import java.io.IOException;

public class GetTemplate {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String gcsInputUri = "example-gcs_input_uri";
    getTemplate(projectId, locationId, gcsInputUri);
  }

  public static void getTemplate(String projectId, String locationId, String gcsInputUri)
      throws IOException {
    try (TemplatesServiceClient client = TemplatesServiceClient.create()) {
      GetTemplateRequest request =
          GetTemplateRequest.newBuilder()
              .setProjectId(projectId)
              .setLocation(locationId)
              .setGcsPath(gcsInputUri)
              .setView(GetTemplateRequest.TemplateView.METADATA_ONLY)
              .build();

      GetTemplateResponse response = client.getTemplate(request);
      System.out.println("Template retrieved successfully: " + gcsInputUri);
      System.out.println("Template description: " + response.getMetadata().getDescription());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetTemplate request failed for template "
              + gcsInputUri
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataflow_v1beta3_templatesservice_template_get]