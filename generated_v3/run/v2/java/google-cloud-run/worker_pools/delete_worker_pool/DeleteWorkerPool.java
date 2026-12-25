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

package com.google.cloud.run.v2;

// [START run_v2_workerpools_workerpool_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.run.v2.WorkerPoolName;
import com.google.cloud.run.v2.WorkerPoolsClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class DeleteWorkerPool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String workerPoolId = "example-worker_pool_id";
    deleteWorkerPool(projectId, locationId, workerPoolId);
  }

  public static void deleteWorkerPool(String projectId, String locationId, String workerPoolId)
      throws Exception {
    try (WorkerPoolsClient client = WorkerPoolsClient.create()) {
      String name = WorkerPoolName.of(projectId, locationId, workerPoolId).toString();
      // Wait for the long-running operation to complete.
      client.deleteWorkerPoolAsync(name).get();
      System.out.println("Deleted worker pool: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the worker pool exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteWorkerPool request failed for worker pool "
              + workerPoolId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END run_v2_workerpools_workerpool_delete]