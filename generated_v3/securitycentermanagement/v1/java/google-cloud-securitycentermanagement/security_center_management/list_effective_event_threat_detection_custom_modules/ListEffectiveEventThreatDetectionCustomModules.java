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

// [START securitycentermanagement_v1_securitycentermanagement_effectiveeventthreatdetectioncustommodules_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.securitycentermanagement.v1.EffectiveEventThreatDetectionCustomModule;
import com.google.cloud.securitycentermanagement.v1.ListEffectiveEventThreatDetectionCustomModulesRequest;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;
import java.io.IOException;

public class ListEffectiveEventThreatDetectionCustomModules {

  public static void main(String[] args) throws Exception {
    // Provide the Google Cloud project ID and location.
    String projectId = "example-project-id";
    String locationId = "global";
    listEffectiveEventThreatDetectionCustomModules(projectId, locationId);
  }

  public static void listEffectiveEventThreatDetectionCustomModules(
      String projectId, String locationId) throws Exception {
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      ListEffectiveEventThreatDetectionCustomModulesRequest request =
          ListEffectiveEventThreatDetectionCustomModulesRequest.newBuilder()
              .setParent(parent)
              .build();

      for (EffectiveEventThreatDetectionCustomModule module :
          client.listEffectiveEventThreatDetectionCustomModules(request).iterateAll()) {
        System.out.println("Custom module name: " + module.getName());
        System.out.println("Display name: " + module.getDisplayName());
        System.out.println("Enablement state: " + module.getEnablementState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListEffectiveEventThreatDetectionCustomModules request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_effectiveeventthreatdetectioncustommodules_list]