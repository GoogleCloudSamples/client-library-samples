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

// [START dataproc_v1_sessiontemplatecontroller_sessiontemplate_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataproc.v1.SessionTemplate;
import com.google.cloud.dataproc.v1.SessionTemplateControllerClient;
import com.google.cloud.dataproc.v1.SessionTemplateControllerSettings;
import java.io.IOException;

public class GetSessionTemplate {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String sessionTemplateId = "example-session-template-id";
    getSessionTemplate(projectId, locationId, sessionTemplateId);
  }

  public static void getSessionTemplate(
      String projectId, String locationId, String sessionTemplateId) throws Exception {
    String endpoint = String.format("%s-dataproc.googleapis.com:443", locationId);
    SessionTemplateControllerSettings settings =
        SessionTemplateControllerSettings.newBuilder().setEndpoint(endpoint).build();

    try (SessionTemplateControllerClient client =
        SessionTemplateControllerClient.create(settings)) {
      String name =
          String.format(
              "projects/%s/locations/%s/sessionTemplates/%s",
              projectId, locationId, sessionTemplateId);

      SessionTemplate sessionTemplate = client.getSessionTemplate(name);
      System.out.println("Session template retrieved successfully: " + sessionTemplate.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the session template exists and the identifier is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetSessionTemplate failed for session template %s in location %s and project %s: %s",
              sessionTemplateId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create client for project %s in location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END dataproc_v1_sessiontemplatecontroller_sessiontemplate_get]