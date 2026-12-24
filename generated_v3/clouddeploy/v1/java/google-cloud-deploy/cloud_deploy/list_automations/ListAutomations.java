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

// [START clouddeploy_v1_clouddeploy_automations_list]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.deploy.v1.Automation;
import com.google.cloud.deploy.v1.CloudDeployClient;
import java.io.IOException;

public class ListAutomations {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String deliveryPipelineId = "example-delivery-pipeline-id";
    listAutomations(projectId, locationId, deliveryPipelineId);
  }

  public static void listAutomations(
      String projectId, String locationId, String deliveryPipelineId) throws Exception {
    try (CloudDeployClient client = CloudDeployClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/deliveryPipelines/%s",
              projectId, locationId, deliveryPipelineId);

      for (Automation automation : client.listAutomations(parent).iterateAll()) {
        System.out.println("Automation: " + automation.getName());
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the delivery pipeline exists and the identifier is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ListAutomations request failed for delivery pipeline "
              + deliveryPipelineId
              + " in location "
              + locationId
              + " under project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize CloudDeployClient: " + e.getMessage());
    }
  }
}
// [END clouddeploy_v1_clouddeploy_automations_list]