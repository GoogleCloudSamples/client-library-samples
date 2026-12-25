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

// [START cloudbuild_v1_cloudbuild_workerpools_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient;
import com.google.cloudbuild.v1.WorkerPool;
import java.io.IOException;

public class ListWorkerPools {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listWorkerPools(projectId, locationId);
  }

  public static void listWorkerPools(String projectId, String locationId) throws Exception {
    try (CloudBuildClient client = CloudBuildClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      for (WorkerPool workerPool : client.listWorkerPools(parent).iterateAll()) {
        System.out.println("Worker pool: " + workerPool.getName());
        System.out.println("State: " + workerPool.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListWorkerPools request failed for project "
              + projectId
              + " in location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create CloudBuildClient: " + e.getMessage());
    }
  }
}
// [END cloudbuild_v1_cloudbuild_workerpools_list]