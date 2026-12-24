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

package com.google.cloud.dlp.v2;

// [START dlp_v2_dlpservice_hybrid_inspect_job_trigger]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dlp.v2.DlpServiceClient;
import com.google.privacy.dlp.v2.ActivateJobTriggerRequest;
import com.google.privacy.dlp.v2.Container;
import com.google.privacy.dlp.v2.ContentItem;
import com.google.privacy.dlp.v2.HybridContentItem;
import com.google.privacy.dlp.v2.HybridFindingDetails;
import com.google.privacy.dlp.v2.HybridInspectJobTriggerRequest;
import java.io.IOException;

public class HybridInspectJobTrigger {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String jobTriggerId = "example-job-trigger-id";
    hybridInspectJobTrigger(projectId, locationId, jobTriggerId);
  }

  public static void hybridInspectJobTrigger(
      String projectId, String locationId, String jobTriggerId) throws IOException {
    try (DlpServiceClient client = DlpServiceClient.create()) {
      // Construct the full resource name for the hybrid job trigger.
      String name =
          String.format(
              "projects/%s/locations/%s/jobTriggers/%s", projectId, locationId, jobTriggerId);

      // Activate the hybrid job trigger if no active DLP job is currently running.
      try {
        client.activateJobTrigger(
            ActivateJobTriggerRequest.newBuilder().setName(name).build());
      } catch (ApiException e) {
        // An active DLP job is already running for this trigger or activation is in progress.
      }

      // Specify container details containing the resource location for findings.
      Container container =
          Container.newBuilder().setFullPath("gs://example-bucket/sample.txt").build();
      HybridFindingDetails findingDetails =
          HybridFindingDetails.newBuilder().setContainerDetails(container).build();

      // Construct the hybrid content item containing inline data and finding details.
      ContentItem contentItem =
          ContentItem.newBuilder().setValue("Customer email: test@example.com").build();
      HybridContentItem hybridItem =
          HybridContentItem.newBuilder()
              .setItem(contentItem)
              .setFindingDetails(findingDetails)
              .build();

      HybridInspectJobTriggerRequest request =
          HybridInspectJobTriggerRequest.newBuilder()
              .setName(name)
              .setHybridItem(hybridItem)
              .build();

      client.hybridInspectJobTrigger(request);
      System.out.println("Hybrid inspect job trigger request processed successfully.");
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the job trigger exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: HybridInspectJobTrigger request failed for job trigger %s in location %s in"
                  + " project %s: %s",
              jobTriggerId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END dlp_v2_dlpservice_hybrid_inspect_job_trigger]