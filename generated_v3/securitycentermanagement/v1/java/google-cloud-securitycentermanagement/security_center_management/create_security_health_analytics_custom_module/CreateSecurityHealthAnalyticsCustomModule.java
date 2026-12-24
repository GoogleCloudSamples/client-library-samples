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

// [START securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.securitycentermanagement.v1.CustomConfig;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;
import com.google.cloud.securitycentermanagement.v1.SecurityHealthAnalyticsCustomModule;
import com.google.type.Expr;
import java.io.IOException;

public class CreateSecurityHealthAnalyticsCustomModule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    createSecurityHealthAnalyticsCustomModule(projectId, locationId);
  }

  public static void createSecurityHealthAnalyticsCustomModule(
      String projectId, String locationId) throws Exception {
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      CustomConfig customConfig =
          CustomConfig.newBuilder()
              .setPredicate(
                  Expr.newBuilder()
                      .setExpression("resource.status == \"RUNNING\"")
                      .build())
              .setResourceSelector(
                  CustomConfig.ResourceSelector.newBuilder()
                      .addResourceTypes("compute.googleapis.com/Instance")
                      .build())
              .setSeverity(CustomConfig.Severity.HIGH)
              .setDescription("Identifies running Compute Engine instances.")
              .setRecommendation("Stop the instance if it is not in use.")
              .build();

      SecurityHealthAnalyticsCustomModule securityHealthAnalyticsCustomModule =
          SecurityHealthAnalyticsCustomModule.newBuilder()
              .setDisplayName("custom_high_severity_module")
              .setEnablementState(SecurityHealthAnalyticsCustomModule.EnablementState.ENABLED)
              .setCustomConfig(customConfig)
              .build();

      SecurityHealthAnalyticsCustomModule response =
          client.createSecurityHealthAnalyticsCustomModule(
              parent, securityHealthAnalyticsCustomModule);

      System.out.println("Created Security Health Analytics custom module: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateSecurityHealthAnalyticsCustomModule request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize SecurityCenterManagementClient: " + e.getMessage());
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_create]