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

// [START dlp_v2_dlpservice_jobtrigger_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dlp.v2.DlpServiceClient;
import com.google.privacy.dlp.v2.DeleteJobTriggerRequest;
import java.io.IOException;

public class DeleteJobTrigger {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String jobTriggerId = "example-job-trigger-id";
    deleteJobTrigger(projectId, jobTriggerId);
  }

  public static void deleteJobTrigger(String projectId, String jobTriggerId) throws Exception {
    try (DlpServiceClient client = DlpServiceClient.create()) {
      String name = String.format("projects/%s/jobTriggers/%s", projectId, jobTriggerId);

      DeleteJobTriggerRequest request = DeleteJobTriggerRequest.newBuilder().setName(name).build();

      client.deleteJobTrigger(request);
      System.out.println("Deleted job trigger: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteJobTrigger request failed for job trigger %s in project %s: %s",
              jobTriggerId, projectId, e.getMessage()));
    }
  }
}
// [END dlp_v2_dlpservice_jobtrigger_delete]