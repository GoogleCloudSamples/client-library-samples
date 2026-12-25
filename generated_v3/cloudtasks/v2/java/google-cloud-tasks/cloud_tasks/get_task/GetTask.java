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

package com.google.cloud.tasks.v2;

// [START cloudtasks_v2_cloudtasks_task_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.tasks.v2.CloudTasksClient;
import com.google.cloud.tasks.v2.GetTaskRequest;
import com.google.cloud.tasks.v2.Task;
import com.google.cloud.tasks.v2.TaskName;
import java.io.IOException;

public class GetTask {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String queueId = "example-queue_id";
    String taskId = "example-task_id";
    getTask(projectId, locationId, queueId, taskId);
  }

  public static void getTask(String projectId, String locationId, String queueId, String taskId)
      throws Exception {
    try (CloudTasksClient client = CloudTasksClient.create()) {
      String name = TaskName.of(projectId, locationId, queueId, taskId).toString();
      Task.View responseView = Task.View.BASIC;

      GetTaskRequest request =
          GetTaskRequest.newBuilder()
              .setName(name)
              .setResponseView(responseView)
              .build();

      Task task = client.getTask(request);
      System.out.println("Task retrieved successfully: " + task.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the task exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetTask request failed for task "
              + taskId
              + " in queue "
              + queueId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create CloudTasksClient: " + e.getMessage());
    }
  }
}
// [END cloudtasks_v2_cloudtasks_task_get]