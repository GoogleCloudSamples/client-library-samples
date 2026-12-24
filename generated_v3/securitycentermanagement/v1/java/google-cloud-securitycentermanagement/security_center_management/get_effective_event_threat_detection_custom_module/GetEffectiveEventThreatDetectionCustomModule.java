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

// [START securitycentermanagement_v1_securitycentermanagement_effectiveeventthreatdetectioncustommodule_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.securitycentermanagement.v1.EffectiveEventThreatDetectionCustomModule;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;
import java.io.IOException;

public class GetEffectiveEventThreatDetectionCustomModule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String effectiveEventThreatDetectionCustomModuleId =
        "example-effective-event-threat-detection-custom-module-id";
    getEffectiveEventThreatDetectionCustomModule(
        projectId, locationId, effectiveEventThreatDetectionCustomModuleId);
  }

  public static void getEffectiveEventThreatDetectionCustomModule(
      String projectId,
      String locationId,
      String effectiveEventThreatDetectionCustomModuleId)
      throws Exception {
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/effectiveEventThreatDetectionCustomModules/%s",
              projectId, locationId, effectiveEventThreatDetectionCustomModuleId);

      EffectiveEventThreatDetectionCustomModule response =
          client.getEffectiveEventThreatDetectionCustomModule(name);

      System.out.println(
          "Retrieved effective Event Threat Detection custom module: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("Enablement state: " + response.getEnablementState());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetEffectiveEventThreatDetectionCustomModule failed for module %s in location"
                  + " %s, project %s: %s",
              effectiveEventThreatDetectionCustomModuleId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create SecurityCenterManagementClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_effectiveeventthreatdetectioncustommodule_get]