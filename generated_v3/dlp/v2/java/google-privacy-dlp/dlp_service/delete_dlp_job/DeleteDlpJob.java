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

// [START dlp_v2_dlpservice_dlpjob_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dlp.v2.DlpServiceClient;

public class DeleteDlpJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String dlpJobId = "example-dlp_job_id";
    deleteDlpJob(projectId, dlpJobId);
  }

  public static void deleteDlpJob(String projectId, String dlpJobId) throws Exception {
    try (DlpServiceClient client = DlpServiceClient.create()) {
      String name = String.format("projects/%s/dlpJobs/%s", projectId, dlpJobId);

      client.deleteDlpJob(name);
      System.out.println("Job deleted successfully: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteDlpJob request failed for job "
              + dlpJobId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dlp_v2_dlpservice_dlpjob_delete]