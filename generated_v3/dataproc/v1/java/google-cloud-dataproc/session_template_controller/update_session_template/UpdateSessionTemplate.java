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

package com.google.cloud.dataproc.v1;

// [START dataproc_v1_sessiontemplatecontroller_sessiontemplate_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataproc.v1.SessionTemplate;
import com.google.cloud.dataproc.v1.SessionTemplateControllerClient;
import com.google.cloud.dataproc.v1.SessionTemplateControllerSettings;

public class UpdateSessionTemplate {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String sessionTemplateId = "example-session-template-id";
    updateSessionTemplate(projectId, locationId, sessionTemplateId);
  }

  public static void updateSessionTemplate(
      String projectId, String locationId, String sessionTemplateId) throws Exception {
    // Dataproc requires regional endpoints for non-global resources.
    SessionTemplateControllerSettings settings =
        SessionTemplateControllerSettings.newBuilder()
            .setEndpoint(String.format("%s-dataproc.googleapis.com:443", locationId))
            .build();

    try (SessionTemplateControllerClient client =
        SessionTemplateControllerClient.create(settings)) {
      String templateName =
          String.format(
              "projects/%s/locations/%s/sessionTemplates/%s",
              projectId, locationId, sessionTemplateId);

      SessionTemplate existingTemplate = client.getSessionTemplate(templateName);

      SessionTemplate sessionTemplate =
          existingTemplate.toBuilder()
              .setDescription("Updated session template description")
              .build();

      SessionTemplate response = client.updateSessionTemplate(sessionTemplate);

      System.out.println("Updated session template: " + response.getName());
      System.out.println("Description: " + response.getDescription());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateSessionTemplate request failed for session template %s in project %s"
                  + " (location: %s): %s",
              sessionTemplateId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END dataproc_v1_sessiontemplatecontroller_sessiontemplate_update]