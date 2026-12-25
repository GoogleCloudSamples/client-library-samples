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

package com.google.cloud.dataproc.v1;

// [START dataproc_v1_jobcontroller_submit_job_as_operation]
import com.google.cloud.dataproc.v1.Job;
import com.google.cloud.dataproc.v1.JobControllerClient;
import com.google.cloud.dataproc.v1.JobControllerSettings;
import com.google.cloud.dataproc.v1.JobPlacement;
import com.google.cloud.dataproc.v1.QueryList;
import com.google.cloud.dataproc.v1.SparkSqlJob;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class SubmitJobAsOperation {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String region = "example-region";
    submitJobAsOperation(projectId, region);
  }

  public static void submitJobAsOperation(String projectId, String region) throws Exception {
    JobPlacement jobPlacement =
        JobPlacement.newBuilder().setClusterName("example-cluster").build();
    SparkSqlJob sparkSqlJob =
        SparkSqlJob.newBuilder()
            .setQueryList(QueryList.newBuilder().addQueries("SHOW TABLES;").build())
            .build();
    Job job =
        Job.newBuilder()
            .setPlacement(jobPlacement)
            .setSparkSqlJob(sparkSqlJob)
            .build();

    // Regional Dataproc calls require setting the regional endpoint.
    String endpoint = String.format("%s-dataproc.googleapis.com:443", region);
    JobControllerSettings jobControllerSettings =
        JobControllerSettings.newBuilder().setEndpoint(endpoint).build();

    try (JobControllerClient client = JobControllerClient.create(jobControllerSettings)) {
      Job finishedJob =
          client.submitJobAsOperationAsync(projectId, region, job).get(10, TimeUnit.MINUTES);
      System.out.println("Job ID: " + finishedJob.getReference().getJobId());
      System.out.println("Job state: " + finishedJob.getStatus().getState());
    }
  }
}
// [END dataproc_v1_jobcontroller_submit_job_as_operation]