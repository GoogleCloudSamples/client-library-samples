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

// [START dlp_v2_dlpservice_dlpjob_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dlp.v2.DlpServiceClient;
import com.google.privacy.dlp.v2.DlpJob;
import com.google.privacy.dlp.v2.GetDlpJobRequest;
import java.io.IOException;

public class GetDlpJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String dlpJobId = "example-dlp-job-id";
    getDlpJob(projectId, dlpJobId);
  }

  public static void getDlpJob(String projectId, String dlpJobId) throws Exception {
    String name = String.format("projects/%s/dlpJobs/%s", projectId, dlpJobId);

    try (DlpServiceClient client = DlpServiceClient.create()) {
      GetDlpJobRequest request = GetDlpJobRequest.newBuilder()
          .setName(name)
          .build();
      DlpJob response = client.getDlpJob(request);

      System.out.println("Job name: " + response.getName());
      System.out.println("Job state: " + response.getState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: getDlpJob failed for job " + dlpJobId + " in project " + projectId + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create DlpServiceClient: " + e.getMessage());
    }
  }
}
// [END dlp_v2_dlpservice_dlpjob_get]