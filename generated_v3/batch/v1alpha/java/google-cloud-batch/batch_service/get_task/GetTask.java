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

package com.google.cloud.batch.v1alpha;

// [START batch_v1alpha_batchservice_task_get]
import com.google.cloud.batch.v1alpha.BatchServiceClient;
import com.google.cloud.batch.v1alpha.Task;
import com.google.cloud.batch.v1alpha.TaskName;
import java.io.IOException;

public class GetTask {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String jobId = "example-job-id";
    String taskGroupId = "example-task-group-id";
    String taskId = "example-task-id";
    getTask(projectId, locationId, jobId, taskGroupId, taskId);
  }

  public static void getTask(
      String projectId, String locationId, String jobId, String taskGroupId, String taskId)
      throws IOException {
    // Initialize the Batch service client using Application Default Credentials.
    try (BatchServiceClient client = BatchServiceClient.create()) {
      String name =
          TaskName.of(projectId, locationId, jobId, taskGroupId, taskId).toString();

      Task task = client.getTask(name);
      System.out.println("Task name: " + task.getName());
      System.out.println("Task state: " + task.getStatus().getState());
    }
  }
}
// [END batch_v1alpha_batchservice_task_get]