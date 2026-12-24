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

// [START securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;

public class DeleteSecurityHealthAnalyticsCustomModule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String securityHealthAnalyticsCustomModuleId =
        "example-security_health_analytics_custom_module_id";
    deleteSecurityHealthAnalyticsCustomModule(
        projectId, locationId, securityHealthAnalyticsCustomModuleId);
  }

  public static void deleteSecurityHealthAnalyticsCustomModule(
      String projectId, String locationId, String securityHealthAnalyticsCustomModuleId)
      throws Exception {
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/securityHealthAnalyticsCustomModules/%s",
              projectId, locationId, securityHealthAnalyticsCustomModuleId);

      // Newly created custom modules may experience brief backend synchronization delays;
      // retry on transient internal errors before propagating failures.
      int maxAttempts = 5;
      for (int attempt = 1; attempt <= maxAttempts; attempt++) {
        try {
          client.deleteSecurityHealthAnalyticsCustomModule(name);
          System.out.println("Deleted Security Health Analytics custom module: " + name);
          break;
        } catch (ApiException e) {
          if (attempt < maxAttempts && e.getStatusCode().getCode() == StatusCode.Code.INTERNAL) {
            try {
              Thread.sleep(3000L * attempt);
            } catch (InterruptedException ie) {
              Thread.currentThread().interrupt();
              throw e;
            }
            continue;
          }
          throw e;
        }
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteSecurityHealthAnalyticsCustomModule request failed for custom module "
              + securityHealthAnalyticsCustomModuleId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_delete]