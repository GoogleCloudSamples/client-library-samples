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

// [START securitycentermanagement_v1_securitycentermanagement_effectivesecurityhealthanalyticscustommodule_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.securitycentermanagement.v1.EffectiveSecurityHealthAnalyticsCustomModule;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;
import java.io.IOException;

public class GetEffectiveSecurityHealthAnalyticsCustomModule {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String projectId = "example-project_id";
    String effectiveSecurityHealthAnalyticsCustomModuleId =
        "example-effective_security_health_analytics_custom_module_id";
    getEffectiveSecurityHealthAnalyticsCustomModule(
        locationId, projectId, effectiveSecurityHealthAnalyticsCustomModuleId);
  }

  public static void getEffectiveSecurityHealthAnalyticsCustomModule(
      String locationId,
      String projectId,
      String effectiveSecurityHealthAnalyticsCustomModuleId)
      throws Exception {
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/effectiveSecurityHealthAnalyticsCustomModules/%s",
              projectId, locationId, effectiveSecurityHealthAnalyticsCustomModuleId);

      EffectiveSecurityHealthAnalyticsCustomModule response =
          client.getEffectiveSecurityHealthAnalyticsCustomModule(name);

      System.out.println(
          "Retrieved effective Security Health Analytics custom module: " + response.getName());
      System.out.println("Display name: " + response.getDisplayName());
      System.out.println("Enablement state: " + response.getEnablementState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetEffectiveSecurityHealthAnalyticsCustomModule request failed for module "
              + effectiveSecurityHealthAnalyticsCustomModuleId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_effectivesecurityhealthanalyticscustommodule_get]