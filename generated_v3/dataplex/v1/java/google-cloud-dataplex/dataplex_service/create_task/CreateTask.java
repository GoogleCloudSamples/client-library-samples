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

package com.google.cloud.dataplex.v1;

// [START dataplex_v1_dataplexservice_task_create]
import com.google.cloud.dataplex.v1.DataplexServiceClient;
import com.google.cloud.dataplex.v1.LakeName;
import com.google.cloud.dataplex.v1.Task;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class CreateTask {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location-id";
    String lakeId = "example-lake-id";
    String taskId = "example-task-id";
    String projectId = "example-project-id";
    String projectNumber = "123456789012";
    createTask(locationId, lakeId, taskId, projectId, projectNumber);
  }

  /** Creates an on-demand Spark SQL task in a Dataplex lake. */
  public static void createTask(
      String locationId, String lakeId, String taskId, String projectId, String projectNumber)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (DataplexServiceClient client = DataplexServiceClient.create()) {
      String parent = LakeName.of(projectId, locationId, lakeId).toString();

      Task.TriggerSpec triggerSpec =
          Task.TriggerSpec.newBuilder()
              .setType(Task.TriggerSpec.Type.ON_DEMAND)
              .build();

      Task.ExecutionSpec executionSpec =
          Task.ExecutionSpec.newBuilder()
              .setServiceAccount(
                  String.format("%s-compute@developer.gserviceaccount.com", projectNumber))
              .putArgs("TASK_ARGS", "--output_location, gs://example-bucket/output")
              .build();

      Task.SparkTaskConfig sparkTaskConfig =
          Task.SparkTaskConfig.newBuilder()
              .setSqlScript("SHOW TABLES;")
              .build();

      Task task =
          Task.newBuilder()
              .setTriggerSpec(triggerSpec)
              .setExecutionSpec(executionSpec)
              .setSpark(sparkTaskConfig)
              .build();

      Task response = client.createTaskAsync(parent, task, taskId).get(5, TimeUnit.MINUTES);
      System.out.println("Created task: " + response.getName());
    }
  }
}
// [END dataplex_v1_dataplexservice_task_create]