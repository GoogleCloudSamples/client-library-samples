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

// [START dataplex_v1_dataplexservice_jobs_list]
import com.google.cloud.dataplex.v1.DataplexServiceClient;
import com.google.cloud.dataplex.v1.DataplexServiceSettings;
import com.google.cloud.dataplex.v1.Job;
import com.google.cloud.dataplex.v1.TaskName;
import java.io.IOException;

public class ListJobs {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String lakeId = "example-lake_id";
    String taskId = "example-task_id";
    String projectId = "example-project_id";
    listJobs(locationId, lakeId, taskId, projectId);
  }

  public static void listJobs(
      String locationId, String lakeId, String taskId, String projectId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DataplexServiceClient client =
        DataplexServiceClient.create(DataplexServiceSettings.newHttpJsonBuilder().build())) {
      String parent = TaskName.of(projectId, locationId, lakeId, taskId).toString();
      int count = 0;
      for (Job job : client.listJobs(parent).iterateAll()) {
        System.out.println("Job name: " + job.getName());
        System.out.println("Job state: " + job.getState());
        System.out.println("Job start time: " + job.getStartTime());
        count++;
      }
      System.out.println("Listed " + count + " job(s) for task: " + parent);
    }
  }
}
// [END dataplex_v1_dataplexservice_jobs_list]