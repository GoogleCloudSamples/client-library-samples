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

// [START securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.securitycentermanagement.v1.EventThreatDetectionCustomModule;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;
import java.io.IOException;

public class GetEventThreatDetectionCustomModule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String eventThreatDetectionCustomModuleId = "example-event-threat-detection-custom-module-id";
    getEventThreatDetectionCustomModule(projectId, locationId, eventThreatDetectionCustomModuleId);
  }

  public static void getEventThreatDetectionCustomModule(
      String projectId, String locationId, String eventThreatDetectionCustomModuleId)
      throws Exception {
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/eventThreatDetectionCustomModules/%s",
              projectId, locationId, eventThreatDetectionCustomModuleId);

      EventThreatDetectionCustomModule response = client.getEventThreatDetectionCustomModule(name);
      System.out.println("Retrieved Event Threat Detection custom module: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetEventThreatDetectionCustomModule request failed for module %s in location"
                  + " %s and project %s: %s",
              eventThreatDetectionCustomModuleId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create SecurityCenterManagementClient: %s", e.getMessage()));
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_eventthreatdetectioncustommodule_get]