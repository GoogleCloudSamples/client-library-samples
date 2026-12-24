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

// [START dataproc_v1_sessiontemplatecontroller_sessiontemplate_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataproc.v1.SessionTemplateControllerClient;
import com.google.cloud.dataproc.v1.SessionTemplateControllerSettings;
import java.io.IOException;

public class DeleteSessionTemplate {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String sessionTemplateId = "example-session_template_id";
    deleteSessionTemplate(projectId, locationId, sessionTemplateId);
  }

  public static void deleteSessionTemplate(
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

      client.deleteSessionTemplate(name);
      System.out.printf("Session template deleted: %s%n", name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.printf(
          "Error: DeleteSessionTemplate request failed for session template %s in project %s and"
              + " location %s: %s%n",
          sessionTemplateId, projectId, locationId, e.getMessage());
    }
  }
}
// [END dataproc_v1_sessiontemplatecontroller_sessiontemplate_delete]