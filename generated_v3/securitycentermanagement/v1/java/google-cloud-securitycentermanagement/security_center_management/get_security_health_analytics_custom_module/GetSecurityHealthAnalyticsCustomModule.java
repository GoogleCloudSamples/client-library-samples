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

// [START securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;
import com.google.cloud.securitycentermanagement.v1.SecurityHealthAnalyticsCustomModule;
import java.io.IOException;

public class GetSecurityHealthAnalyticsCustomModule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String securityHealthAnalyticsCustomModuleId = "example-module-id";
    getSecurityHealthAnalyticsCustomModule(projectId, locationId, securityHealthAnalyticsCustomModuleId);
  }

  public static void getSecurityHealthAnalyticsCustomModule(
      String projectId, String locationId, String securityHealthAnalyticsCustomModuleId)
      throws Exception {
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/securityHealthAnalyticsCustomModules/%s",
              projectId, locationId, securityHealthAnalyticsCustomModuleId);

      SecurityHealthAnalyticsCustomModule response =
          client.getSecurityHealthAnalyticsCustomModule(name);

      System.out.println("Retrieved custom module: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: getSecurityHealthAnalyticsCustomModule failed for module %s at location %s in project %s: %s",
              securityHealthAnalyticsCustomModuleId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_get]