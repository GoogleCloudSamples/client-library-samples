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

package com.google.cloud.storagebatchoperations.v1;

// [START storagebatchoperations_v1_storagebatchoperations_job_get]
import com.google.cloud.storagebatchoperations.v1.GetJobRequest;
import com.google.cloud.storagebatchoperations.v1.Job;
import com.google.cloud.storagebatchoperations.v1.StorageBatchOperationsClient;
import java.io.IOException;

public class GetJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String jobId = "example-job_id";
    String locationId = "example-location_id";
    getJob(projectId, jobId, locationId);
  }

  public static void getJob(String projectId, String jobId, String locationId) throws Exception {
    try (StorageBatchOperationsClient client = StorageBatchOperationsClient.create()) {
      String name = String.format("projects/%s/locations/%s/jobs/%s", projectId, locationId, jobId);
      GetJobRequest request = GetJobRequest.newBuilder().setName(name).build();
      Job response = client.getJob(request);

      System.out.println("Job name: " + response.getName());
      System.out.println("Job state: " + response.getState());
    }
  }
}
// [END storagebatchoperations_v1_storagebatchoperations_job_get]