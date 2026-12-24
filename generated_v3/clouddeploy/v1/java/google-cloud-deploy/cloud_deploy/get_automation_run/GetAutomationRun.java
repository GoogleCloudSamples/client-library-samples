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

package com.google.cloud.deploy.v1;

// [START clouddeploy_v1_clouddeploy_automationrun_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.deploy.v1.AutomationRun;
import com.google.cloud.deploy.v1.AutomationRunName;
import com.google.cloud.deploy.v1.CloudDeployClient;
import java.io.IOException;

public class GetAutomationRun {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String deliveryPipelineId = "example-delivery_pipeline_id";
    String automationRunId = "example-automation_run_id";
    getAutomationRun(projectId, locationId, deliveryPipelineId, automationRunId);
  }

  public static void getAutomationRun(
      String projectId, String locationId, String deliveryPipelineId, String automationRunId)
      throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String name =
          AutomationRunName.of(projectId, locationId, deliveryPipelineId, automationRunId)
              .toString();

      AutomationRun automationRun = client.getAutomationRun(name);
      System.out.println("Automation run name: " + automationRun.getName());
      System.out.println("Automation run state: " + automationRun.getState());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetAutomationRun request failed for automation run "
              + automationRunId
              + " in delivery pipeline "
              + deliveryPipelineId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_automationrun_get]