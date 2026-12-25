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

// [START dataproc_v1_jobcontroller_submit_job]
import com.google.cloud.dataproc.v1.Job;
import com.google.cloud.dataproc.v1.JobControllerClient;
import com.google.cloud.dataproc.v1.JobControllerSettings;
import com.google.cloud.dataproc.v1.JobPlacement;
import com.google.cloud.dataproc.v1.SparkJob;

public class SubmitJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String region = "example-region";
    String clusterName = "example-cluster-name";
    submitJob(projectId, region, clusterName);
  }

  public static void submitJob(String projectId, String region, String clusterName)
      throws Exception {
    // Configure regional endpoint as Dataproc does not support global endpoints
    JobControllerSettings jobControllerSettings =
        JobControllerSettings.newBuilder()
            .setEndpoint(region + "-dataproc.googleapis.com:443")
            .build();

    try (JobControllerClient client = JobControllerClient.create(jobControllerSettings)) {
      JobPlacement jobPlacement =
          JobPlacement.newBuilder().setClusterName(clusterName).build();
      SparkJob sparkJob =
          SparkJob.newBuilder()
              .setMainJarFileUri("file:///usr/lib/spark/examples/jars/spark-examples.jar")
              .addArgs("1000")
              .build();
      Job job =
          Job.newBuilder()
              .setPlacement(jobPlacement)
              .setSparkJob(sparkJob)
              .build();

      Job response = client.submitJob(projectId, region, job);
      System.out.printf("Submitted job ID: %s%n", response.getReference().getJobId());
    }
  }
}
// [END dataproc_v1_jobcontroller_submit_job]