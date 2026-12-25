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

package com.google.cloud.cloudtasks.v2beta3;

// [START cloudtasks_v2beta3_cloudtasks_tasks_batchdelete]
import com.google.cloud.tasks.v2beta3.BatchDeleteTasksRequest;
import com.google.cloud.tasks.v2beta3.CloudTasksClient;
import com.google.cloud.tasks.v2beta3.QueueName;
import com.google.cloud.tasks.v2beta3.TaskName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class BatchDeleteTasks {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String queueId = "example-queue-id";
    String taskId = "example-task-id";
    batchDeleteTasks(projectId, locationId, queueId, taskId);
  }

  public static void batchDeleteTasks(
      String projectId, String locationId, String queueId, String taskId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (CloudTasksClient client = CloudTasksClient.create()) {
      String names = TaskName.of(projectId, locationId, queueId, taskId).toString();
      String parent = QueueName.of(projectId, locationId, queueId).toString();

      BatchDeleteTasksRequest request =
          BatchDeleteTasksRequest.newBuilder()
              .setParent(parent)
              .addNames(names)
              .build();

      // Wait for the long-running operation to complete.
      client.batchDeleteTasksAsync(request).get(5, TimeUnit.MINUTES);
      System.out.println("Batch delete tasks completed successfully.");
    }
  }
}
// [END cloudtasks_v2beta3_cloudtasks_tasks_batchdelete]