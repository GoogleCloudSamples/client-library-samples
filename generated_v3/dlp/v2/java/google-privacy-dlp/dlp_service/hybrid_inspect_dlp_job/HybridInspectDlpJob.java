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

// [START dlp_v2_dlpservice_hybrid_inspect_dlp_job]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dlp.v2.DlpServiceClient;
import com.google.privacy.dlp.v2.Container;
import com.google.privacy.dlp.v2.ContentItem;
import com.google.privacy.dlp.v2.HybridContentItem;
import com.google.privacy.dlp.v2.HybridFindingDetails;
import com.google.privacy.dlp.v2.HybridInspectDlpJobRequest;
import com.google.privacy.dlp.v2.HybridInspectResponse;
import java.io.IOException;

public class HybridInspectDlpJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dlpJobId = "example-dlp-job-id";
    hybridInspectDlpJob(projectId, locationId, dlpJobId);
  }

  public static void hybridInspectDlpJob(String projectId, String locationId, String dlpJobId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DlpServiceClient client = DlpServiceClient.create()) {
      String name =
          String.format("projects/%s/locations/%s/dlpJobs/%s", projectId, locationId, dlpJobId);

      Container container =
          Container.newBuilder().setFullPath("example-container/example-file.txt").build();
      HybridFindingDetails findingDetails =
          HybridFindingDetails.newBuilder().setContainerDetails(container).build();
      ContentItem contentItem =
          ContentItem.newBuilder().setValue("Email address: employee@example.com").build();
      HybridContentItem hybridItem =
          HybridContentItem.newBuilder()
              .setItem(contentItem)
              .setFindingDetails(findingDetails)
              .build();

      HybridInspectDlpJobRequest request =
          HybridInspectDlpJobRequest.newBuilder()
              .setName(name)
              .setHybridItem(hybridItem)
              .build();

      HybridInspectResponse response = client.hybridInspectDlpJob(request);
      System.out.println("Hybrid inspection completed successfully for job: " + dlpJobId);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the DLP job exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: HybridInspectDlpJob request failed for job "
              + dlpJobId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize DlpServiceClient: " + e.getMessage());
    }
  }
}
// [END dlp_v2_dlpservice_hybrid_inspect_dlp_job]