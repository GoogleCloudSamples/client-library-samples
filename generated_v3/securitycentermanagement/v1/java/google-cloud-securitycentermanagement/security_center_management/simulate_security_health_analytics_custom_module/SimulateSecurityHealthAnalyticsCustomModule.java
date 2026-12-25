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

// [START securitycentermanagement_v1_securitycentermanagement_simulate_security_health_analytics_custom_module]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.securitycentermanagement.v1.CustomConfig;
import com.google.cloud.securitycentermanagement.v1.SecurityCenterManagementClient;
import com.google.cloud.securitycentermanagement.v1.SimulateSecurityHealthAnalyticsCustomModuleRequest;
import com.google.cloud.securitycentermanagement.v1.SimulateSecurityHealthAnalyticsCustomModuleRequest.SimulatedResource;
import com.google.cloud.securitycentermanagement.v1.SimulateSecurityHealthAnalyticsCustomModuleResponse;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;
import com.google.type.Expr;
import java.io.IOException;

public class SimulateSecurityHealthAnalyticsCustomModule {

  public static void main(String[] args) throws Exception {
    // TODO(developer): Replace these variables before running the sample.
    String projectId = "example-project-id";
    String locationId = "global";
    simulateSecurityHealthAnalyticsCustomModule(projectId, locationId);
  }

  public static void simulateSecurityHealthAnalyticsCustomModule(
      String projectId, String locationId) throws Exception {
    try (SecurityCenterManagementClient client = SecurityCenterManagementClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      CustomConfig.ResourceSelector resourceSelector =
          CustomConfig.ResourceSelector.newBuilder()
              .addResourceTypes("compute.googleapis.com/Disk")
              .build();

      Expr predicate =
          Expr.newBuilder().setExpression("resource.sizeGb > 200").build();

      CustomConfig customConfig =
          CustomConfig.newBuilder()
              .setPredicate(predicate)
              .setResourceSelector(resourceSelector)
              .setSeverity(CustomConfig.Severity.CRITICAL)
              .setDescription("The disk size exceeds 200 GB.")
              .build();

      Struct resourceData =
          Struct.newBuilder()
              .putFields(
                  "sizeGb", Value.newBuilder().setNumberValue(300).build())
              .build();

      SimulatedResource resource =
          SimulatedResource.newBuilder()
              .setResourceType("compute.googleapis.com/Disk")
              .setResourceData(resourceData)
              .build();

      SimulateSecurityHealthAnalyticsCustomModuleRequest request =
          SimulateSecurityHealthAnalyticsCustomModuleRequest.newBuilder()
              .setParent(parent)
              .setCustomConfig(customConfig)
              .setResource(resource)
              .build();

      SimulateSecurityHealthAnalyticsCustomModuleResponse response =
          client.simulateSecurityHealthAnalyticsCustomModule(request);

      System.out.println("Simulation completed successfully.");
      System.out.println("Simulation result: " + response.getResult());
    } catch (ApiException e) {
      System.err.println(
          "Error: SimulateSecurityHealthAnalyticsCustomModule request failed for parent projects/"
              + projectId
              + "/locations/"
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END securitycentermanagement_v1_securitycentermanagement_simulate_security_health_analytics_custom_module]