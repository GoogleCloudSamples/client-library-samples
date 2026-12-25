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

// [START cloudtasks_v2beta3_cloudtasks_tasks_batchcreate]
import com.google.cloud.tasks.v2beta3.BatchCreateTasksRequest;
import com.google.cloud.tasks.v2beta3.BatchCreateTasksResponse;
import com.google.cloud.tasks.v2beta3.CloudTasksClient;
import com.google.cloud.tasks.v2beta3.CreateTaskRequest;
import com.google.cloud.tasks.v2beta3.HttpMethod;
import com.google.cloud.tasks.v2beta3.HttpRequest;
import com.google.cloud.tasks.v2beta3.Task;
import com.google.protobuf.ByteString;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class BatchCreateTasks {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String queueId = "example-queue-id";
    batchCreateTasks(projectId, locationId, queueId);
  }

  public static void batchCreateTasks(String projectId, String locationId, String queueId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (CloudTasksClient client = CloudTasksClient.create()) {
      String parent =
          String.format("projects/%s/locations/%s/queues/%s", projectId, locationId, queueId);

      HttpRequest httpRequest1 =
          HttpRequest.newBuilder()
              .setHttpMethod(HttpMethod.POST)
              .setUrl("https://example.com/taskhandler")
              .setBody(ByteString.copyFromUtf8("example-payload-1"))
              .build();
      Task task1 = Task.newBuilder().setHttpRequest(httpRequest1).build();
      CreateTaskRequest request1 =
          CreateTaskRequest.newBuilder().setParent(parent).setTask(task1).build();

      HttpRequest httpRequest2 =
          HttpRequest.newBuilder()
              .setHttpMethod(HttpMethod.POST)
              .setUrl("https://example.com/taskhandler")
              .setBody(ByteString.copyFromUtf8("example-payload-2"))
              .build();
      Task task2 = Task.newBuilder().setHttpRequest(httpRequest2).build();
      CreateTaskRequest request2 =
          CreateTaskRequest.newBuilder().setParent(parent).setTask(task2).build();

      List<CreateTaskRequest> requests = Arrays.asList(request1, request2);

      BatchCreateTasksRequest batchCreateTasksRequest =
          BatchCreateTasksRequest.newBuilder()
              .setParent(parent)
              .addAllRequests(requests)
              .build();

      // BatchCreateTasks is a long-running operation; wait for operation completion.
      BatchCreateTasksResponse response =
          client.batchCreateTasksAsync(batchCreateTasksRequest).get(2, TimeUnit.MINUTES);

      System.out.printf("Batch create tasks operation completed: %s%n", response);
    }
  }
}
// [END cloudtasks_v2beta3_cloudtasks_tasks_batchcreate]