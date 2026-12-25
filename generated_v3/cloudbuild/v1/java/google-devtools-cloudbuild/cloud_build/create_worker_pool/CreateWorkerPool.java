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

// [START cloudbuild_v1_cloudbuild_workerpool_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient;
import com.google.cloudbuild.v1.WorkerPool;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateWorkerPool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String workerPoolId = "example-worker-pool-id";
    createWorkerPool(projectId, locationId, workerPoolId);
  }

  public static void createWorkerPool(String projectId, String locationId, String workerPoolId)
      throws Exception {
    try (CloudBuildClient client = CloudBuildClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      WorkerPool workerPool =
          WorkerPool.newBuilder().setDisplayName("example-worker-pool").build();

      // CreateWorkerPool is a long-running operation; wait for the operation to complete.
      WorkerPool response = client.createWorkerPoolAsync(parent, workerPool, workerPoolId).get();
      System.out.println("Worker pool created: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateWorkerPool request failed for worker pool %s in project %s and location %s: %s",
              workerPoolId, projectId, locationId, e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: CreateWorkerPool operation interrupted for worker pool %s in project %s and location %s: %s",
              workerPoolId, projectId, locationId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: CreateWorkerPool execution failed for worker pool %s in project %s and location %s: %s",
              workerPoolId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: CloudBuildClient creation failed for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END cloudbuild_v1_cloudbuild_workerpool_create]