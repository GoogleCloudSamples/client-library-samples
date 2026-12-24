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

package com.google.cloud.clouddeploy.v1;

// [START clouddeploy_v1_clouddeploy_automation_create]
import com.google.cloud.deploy.v1.AdvanceRolloutRule;
import com.google.cloud.deploy.v1.Automation;
import com.google.cloud.deploy.v1.AutomationResourceSelector;
import com.google.cloud.deploy.v1.AutomationRule;
import com.google.cloud.deploy.v1.CloudDeployClient;
import com.google.cloud.deploy.v1.TargetAttribute;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateAutomation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String automationId = "example-automation-id";
    String locationId = "us-central1";
    String deliveryPipelineId = "example-delivery-pipeline-id";
    String serviceAccount = "example-sa@example-project-id.iam.gserviceaccount.com";
    createAutomation(projectId, automationId, locationId, deliveryPipelineId, serviceAccount);
  }

  /**
   * Creates a Cloud Deploy automation for the specified delivery pipeline.
   */
  public static void createAutomation(
      String projectId,
      String automationId,
      String locationId,
      String deliveryPipelineId,
      String serviceAccount)
      throws Exception {
    // Initialize client that will be used to send requests.
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/deliveryPipelines/%s",
              projectId, locationId, deliveryPipelineId);

      TargetAttribute targetAttribute = TargetAttribute.newBuilder().setId("*").build();
      AutomationResourceSelector selector =
          AutomationResourceSelector.newBuilder().addTargets(targetAttribute).build();

      AdvanceRolloutRule advanceRolloutRule =
          AdvanceRolloutRule.newBuilder().setId("advance-rule").build();
      AutomationRule rule =
          AutomationRule.newBuilder().setAdvanceRolloutRule(advanceRolloutRule).build();

      Automation automation =
          Automation.newBuilder()
              .setDescription("Automation created by Cloud Deploy")
              .setServiceAccount(serviceAccount)
              .setSelector(selector)
              .addRules(rule)
              .build();

      // Initiate the long-running operation to create the automation.
      Automation response =
          client.createAutomationAsync(parent, automation, automationId).get(5, TimeUnit.MINUTES);

      System.out.println("Automation created successfully:");
      System.out.println("Create Time: " + response.getCreateTime().getSeconds());
      System.out.println("Name: " + response.getName());
      System.out.println("Service Account: " + response.getServiceAccount());
      System.out.println("UID: " + response.getUid());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_automation_create]