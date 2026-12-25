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

package com.google.cloud.tasks.v2beta2;

// [START cloudtasks_v2beta2_cloudtasks_task_create]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.tasks.v2beta2.CloudTasksClient;
import com.google.cloud.tasks.v2beta2.HttpMethod;
import com.google.cloud.tasks.v2beta2.HttpRequest;
import com.google.cloud.tasks.v2beta2.QueueName;
import com.google.cloud.tasks.v2beta2.Task;
import com.google.protobuf.ByteString;

public class CreateTask {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String queueId = "example-queue_id";
    createTask(projectId, locationId, queueId);
  }

  public static void createTask(String projectId, String locationId, String queueId)
      throws Exception {
    try (CloudTasksClient client = CloudTasksClient.create()) {
      String parent = QueueName.of(projectId, locationId, queueId).toString();

      HttpRequest httpRequest =
          HttpRequest.newBuilder()
              .setHttpMethod(HttpMethod.POST)
              .setUrl("https://example.com/taskhandler")
              .setBody(ByteString.copyFromUtf8("Sample payload"))
              .build();

      Task task = Task.newBuilder().setHttpRequest(httpRequest).build();

      Task createdTask = client.createTask(parent, task);
      System.out.println("Created task: " + createdTask.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateTask request failed for queue "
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
// [END cloudtasks_v2beta2_cloudtasks_task_create]