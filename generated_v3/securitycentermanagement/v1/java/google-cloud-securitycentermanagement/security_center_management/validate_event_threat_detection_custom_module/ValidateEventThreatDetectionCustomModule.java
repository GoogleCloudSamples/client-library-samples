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

// [START securitycentermanagement_v1_securitycentermanagement_validate_event_threat_detection_custom_module]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;
import com.google.cloud.securitycentermanagement.v1.ValidateEventThreatDetectionCustomModuleRequest;
import com.google.cloud.securitycentermanagement.v1.ValidateEventThreatDetectionCustomModuleResponse;
import java.io.IOException;

public class ValidateEventThreatDetectionCustomModule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    validateEventThreatDetectionCustomModule(projectId, locationId);
  }

  public static void validateEventThreatDetectionCustomModule(String projectId, String locationId)
      throws Exception {
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      String type = "CONFIGURABLE_BAD_IP";
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      String rawText = "{\"ips\":[\"192.0.2.1\"]}";

      ValidateEventThreatDetectionCustomModuleRequest request =
          ValidateEventThreatDetectionCustomModuleRequest.newBuilder()
              .setParent(parent)
              .setType(type)
              .setRawText(rawText)
              .build();

      ValidateEventThreatDetectionCustomModuleResponse response =
          client.validateEventThreatDetectionCustomModule(request);

      System.out.println("Validation completed for parent: " + parent);
      if (response.getErrorsCount() > 0) {
        System.out.println("Validation errors: " + response.getErrorsList());
      } else {
        System.out.println("The custom module configuration is valid.");
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ValidateEventThreatDetectionCustomModule failed for project %s in location %s: %s",
              projectId, locationId, e.getMessage()));
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_validate_event_threat_detection_custom_module]