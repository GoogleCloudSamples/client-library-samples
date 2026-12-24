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

// [START securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;
import com.google.cloud.securitycentermanagement.v1.SecurityHealthAnalyticsCustomModule;
import com.google.cloud.securitycentermanagement.v1.SecurityHealthAnalyticsCustomModule.EnablementState;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateSecurityHealthAnalyticsCustomModule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String securityHealthAnalyticsCustomModuleId =
        "example-security_health_analytics_custom_module_id";
    updateSecurityHealthAnalyticsCustomModule(
        projectId, locationId, securityHealthAnalyticsCustomModuleId);
  }

  public static void updateSecurityHealthAnalyticsCustomModule(
      String projectId, String locationId, String securityHealthAnalyticsCustomModuleId)
      throws Exception {
    // Initialize client that will be closed when complete.
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      FieldMask updateMask = FieldMask.newBuilder().addPaths("enablement_state").build();

      String name =
          String.format(
              "projects/%s/locations/%s/securityHealthAnalyticsCustomModules/%s",
              projectId, locationId, securityHealthAnalyticsCustomModuleId);

      SecurityHealthAnalyticsCustomModule securityHealthAnalyticsCustomModule =
          SecurityHealthAnalyticsCustomModule.newBuilder()
              .setName(name)
              .setEnablementState(EnablementState.DISABLED)
              .build();

      SecurityHealthAnalyticsCustomModule response =
          client.updateSecurityHealthAnalyticsCustomModule(
              securityHealthAnalyticsCustomModule, updateMask);

      System.out.println("Updated custom module: " + response.getName());
      System.out.println("Enablement state: " + response.getEnablementState());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateSecurityHealthAnalyticsCustomModule request failed for module "
              + securityHealthAnalyticsCustomModuleId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_update]