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

package com.google.cloud.devtools.cloudbuild.v1;

// [START cloudbuild_v1_cloudbuild_buildtrigger_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient;
import java.io.IOException;

public class DeleteBuildTrigger {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String triggerId = "example-trigger_id";
    deleteBuildTrigger(projectId, triggerId);
  }

  public static void deleteBuildTrigger(String projectId, String triggerId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (CloudBuildClient client = CloudBuildClient.create()) {
      client.deleteBuildTrigger(projectId, triggerId);
      System.out.println("Build trigger deleted successfully: " + triggerId);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteBuildTrigger request failed for trigger "
              + triggerId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudbuild_v1_cloudbuild_buildtrigger_delete]