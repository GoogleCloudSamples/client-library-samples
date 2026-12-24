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

package com.google.cloud.dataflow.v1beta3;

// [START dataflow_v1beta3_templatesservice_jobfromtemplate_create]
import com.google.dataflow.v1beta3.CreateJobFromTemplateRequest;
import com.google.dataflow.v1beta3.Job;
import com.google.dataflow.v1beta3.RuntimeEnvironment;
import com.google.dataflow.v1beta3.TemplatesServiceClient;
import java.io.IOException;

public class CreateJobFromTemplate {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String jobName = "example-job-name";
    String gcsPath = "gs://example-bucket/example-template";
    String bucketName = "example-bucket";
    createJobFromTemplate(projectId, locationId, jobName, gcsPath, bucketName);
  }

  /** Creates a Cloud Dataflow job from a template in Cloud Storage. */
  public static void createJobFromTemplate(
      String projectId, String locationId, String jobName, String gcsPath, String bucketName)
      throws IOException {
    try (TemplatesServiceClient client = TemplatesServiceClient.create()) {
      RuntimeEnvironment environment =
          RuntimeEnvironment.newBuilder()
              .setTempLocation("gs://" + bucketName + "/temp")
              .build();

      CreateJobFromTemplateRequest request =
          CreateJobFromTemplateRequest.newBuilder()
              .setProjectId(projectId)
              .setLocation(locationId)
              .setJobName(jobName)
              .setGcsPath(gcsPath)
              .putParameters("inputFile", "gs://dataflow-samples/shakespeare/kinglear.txt")
              .putParameters("output", "gs://" + bucketName + "/output/wordcount")
              .setEnvironment(environment)
              .build();

      Job response = client.createJobFromTemplate(request);
      System.out.println("Resource ID: " + response.getId());
      System.out.println("Display Name: " + response.getName());
      if (response.hasCreateTime()) {
        System.out.println("Creation Date: " + response.getCreateTime().getSeconds());
      }
      System.out.println("Current State: " + response.getCurrentState());
      System.out.println("Location: " + response.getLocation());
      System.out.println("Type: " + response.getType());
    }
  }
}
// [END dataflow_v1beta3_templatesservice_jobfromtemplate_create]