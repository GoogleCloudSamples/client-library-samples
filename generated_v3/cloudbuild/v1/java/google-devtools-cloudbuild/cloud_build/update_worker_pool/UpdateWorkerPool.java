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

package com.google.cloud.cloudbuild.v1;

// [START cloudbuild_v1_cloudbuild_workerpool_update]
import com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient;
import com.google.cloudbuild.v1.WorkerPool;
import com.google.cloudbuild.v1.WorkerPoolName;
import com.google.protobuf.FieldMask;
import java.util.concurrent.TimeUnit;

public class UpdateWorkerPool {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String workerPoolId = "example-worker-pool-id";
    updateWorkerPool(projectId, locationId, workerPoolId);
  }

  public static void updateWorkerPool(String projectId, String locationId, String workerPoolId)
      throws Exception {
    try (CloudBuildClient client = CloudBuildClient.create()) {
      WorkerPool workerPool =
          WorkerPool.newBuilder()
              .setName(WorkerPoolName.of(projectId, locationId, workerPoolId).toString())
              .setDisplayName("Updated Worker Pool")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("display_name").build();

      WorkerPool response =
          client.updateWorkerPoolAsync(workerPool, updateMask).get(5, TimeUnit.MINUTES);

      System.out.println("Updated worker pool: " + response.getName());
    }
  }
}
// [END cloudbuild_v1_cloudbuild_workerpool_update]