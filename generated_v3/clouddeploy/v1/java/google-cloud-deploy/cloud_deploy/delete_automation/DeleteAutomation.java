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

// [START clouddeploy_v1_clouddeploy_automation_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.deploy.v1.AutomationName;
import com.google.cloud.deploy.v1.CloudDeployClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteAutomation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String automationId = "example-automation_id";
    String deliveryPipelineId = "example-delivery_pipeline_id";
    String locationId = "example-location_id";
    deleteAutomation(projectId, automationId, deliveryPipelineId, locationId);
  }

  public static void deleteAutomation(
      String projectId, String automationId, String deliveryPipelineId, String locationId)
      throws Exception {
    // Construct the resource name for the automation
    String name =
        AutomationName.of(projectId, locationId, deliveryPipelineId, automationId).toString();

    try (CloudDeployClient client = CloudDeployClient.create()) {
      // DeleteAutomation is a long-running operation; wait for it to complete
      client.deleteAutomationAsync(name).get(5, TimeUnit.MINUTES);
      System.out.println("Automation deleted successfully: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteAutomation request failed for automation "
              + automationId
              + " in delivery pipeline "
              + deliveryPipelineId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | ExecutionException | TimeoutException e) {
      System.err.println(
          "Error: DeleteAutomation operation failed for automation "
              + automationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_automation_delete]