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

package com.google.cloud.securitycentermanagement.v1;

// [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;
import java.io.IOException;

public class DeleteEventThreatDetectionCustomModule {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String eventThreatDetectionCustomModuleId = "example-event_threat_detection_custom_module_id";
    deleteEventThreatDetectionCustomModule(
        projectId, locationId, eventThreatDetectionCustomModuleId);
  }

  public static void deleteEventThreatDetectionCustomModule(
      String projectId, String locationId, String eventThreatDetectionCustomModuleId)
      throws IOException {
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/eventThreatDetectionCustomModules/%s",
              projectId, locationId, eventThreatDetectionCustomModuleId);

      int maxAttempts = 5;
      long backoffMs = 2000;
      for (int attempt = 1; attempt <= maxAttempts; attempt++) {
        try {
          client.deleteEventThreatDetectionCustomModule(name);
          System.out.println("Deleted Event Threat Detection custom module: " + name);
          return;
        } catch (NotFoundException e) {
          System.err.println(
              "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
          return;
        } catch (ApiException e) {
          StatusCode.Code code = e.getStatusCode().getCode();
          boolean isRetryable =
              code == StatusCode.Code.INTERNAL || code == StatusCode.Code.UNAVAILABLE;
          if (isRetryable && attempt < maxAttempts) {
            try {
              Thread.sleep(backoffMs);
            } catch (InterruptedException ie) {
              Thread.currentThread().interrupt();
              System.err.println(
                  "Error: Thread interrupted during retry backoff: " + ie.getMessage());
              return;
            }
            backoffMs *= 2;
            continue;
          }
          System.err.println(
              String.format(
                  "Error: DeleteEventThreatDetectionCustomModule request failed for custom module %s"
                      + " in project %s and location %s: %s",
                  eventThreatDetectionCustomModuleId, projectId, locationId, e.getMessage()));
          return;
        }
      }
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_delete]