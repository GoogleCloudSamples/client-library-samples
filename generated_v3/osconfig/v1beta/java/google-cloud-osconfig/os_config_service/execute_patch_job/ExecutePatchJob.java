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

package com.google.cloud.osconfig.v1beta;

// [START osconfig_v1beta_osconfigservice_execute_patch_job]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.osconfig.v1beta.OsConfigServiceClient;
import com.google.cloud.osconfig.v1beta.PatchJobs.ExecutePatchJobRequest;
import com.google.cloud.osconfig.v1beta.PatchJobs.PatchInstanceFilter;
import com.google.cloud.osconfig.v1beta.PatchJobs.PatchJob;
import java.io.IOException;

public class ExecutePatchJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    executePatchJob(projectId);
  }

  public static void executePatchJob(String projectId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (OsConfigServiceClient client = OsConfigServiceClient.create()) {
      String parent = "projects/" + projectId;
      PatchInstanceFilter instanceFilter = PatchInstanceFilter.newBuilder().setAll(true).build();

      ExecutePatchJobRequest request =
          ExecutePatchJobRequest.newBuilder()
              .setParent(parent)
              .setInstanceFilter(instanceFilter)
              .setDescription("Execute patch job on all instances")
              .build();

      PatchJob response = client.executePatchJob(request);
      System.out.println("Patch job started successfully: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: ExecutePatchJob request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END osconfig_v1beta_osconfigservice_execute_patch_job]