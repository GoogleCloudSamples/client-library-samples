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

// [START dataplex_v1_dataplexservice_run_task]
import com.google.cloud.dataplex.v1.DataplexServiceClient;
import com.google.cloud.dataplex.v1.RunTaskRequest;
import com.google.cloud.dataplex.v1.RunTaskResponse;
import com.google.cloud.dataplex.v1.TaskName;
import java.io.IOException;

public class RunTask {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String lakeId = "example-lake_id";
    String taskId = "example-task_id";
    String projectId = "example-project_id";
    runTask(locationId, lakeId, taskId, projectId);
  }

  public static void runTask(String locationId, String lakeId, String taskId, String projectId)
      throws Exception {
    // Initialize client within try-with-resources to ensure automatic resource cleanup
    try (DataplexServiceClient client = DataplexServiceClient.create()) {
      String name = TaskName.of(projectId, locationId, lakeId, taskId).toString();
      RunTaskRequest request = RunTaskRequest.newBuilder().setName(name).build();

      RunTaskResponse response = client.runTask(request);
      System.out.println("Task execution triggered successfully.");
      System.out.println("Job name: " + response.getJob().getName());
      System.out.println("Job state: " + response.getJob().getState());
    }
  }
}
// [END dataplex_v1_dataplexservice_run_task]