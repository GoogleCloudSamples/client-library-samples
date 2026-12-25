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

// [START cloudtasks_v2_cloudtasks_tasks_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.tasks.v2.CloudTasksClient;
import com.google.cloud.tasks.v2.QueueName;
import com.google.cloud.tasks.v2.Task;

public class ListTasks {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String queueId = "example-queue_id";
    listTasks(projectId, locationId, queueId);
  }

  public static void listTasks(String projectId, String locationId, String queueId) throws Exception {
    try (CloudTasksClient client = CloudTasksClient.create()) {
      String parent = QueueName.of(projectId, locationId, queueId).toString();

      for (Task task : client.listTasks(parent).iterateAll()) {
        System.out.println("Task: " + task.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListTasks request failed for queue "
              + queueId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudtasks_v2_cloudtasks_tasks_list]