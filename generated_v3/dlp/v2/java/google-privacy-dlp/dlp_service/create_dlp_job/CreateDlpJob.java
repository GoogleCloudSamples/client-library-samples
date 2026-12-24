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

package com.google.cloud.dlp.v2;

// [START dlp_v2_dlpservice_dlpjob_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dlp.v2.DlpServiceClient;
import com.google.privacy.dlp.v2.CloudStorageOptions;
import com.google.privacy.dlp.v2.CreateDlpJobRequest;
import com.google.privacy.dlp.v2.DlpJob;
import com.google.privacy.dlp.v2.InfoType;
import com.google.privacy.dlp.v2.InspectConfig;
import com.google.privacy.dlp.v2.InspectJobConfig;
import com.google.privacy.dlp.v2.Likelihood;
import com.google.privacy.dlp.v2.StorageConfig;

public class CreateDlpJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String gcsInputUri = "gs://example-bucket/example-data.csv";
    createDlpJob(projectId, gcsInputUri);
  }

  public static void createDlpJob(String projectId, String gcsInputUri) throws Exception {
    try (DlpServiceClient client = DlpServiceClient.create()) {
      // Construct the parent resource path
      String parent = String.format("projects/%s", projectId);

      // Configure the Cloud Storage input file location
      CloudStorageOptions cloudStorageOptions =
          CloudStorageOptions.newBuilder()
              .setFileSet(CloudStorageOptions.FileSet.newBuilder().setUrl(gcsInputUri))
              .build();

      StorageConfig storageConfig =
          StorageConfig.newBuilder()
              .setCloudStorageOptions(cloudStorageOptions)
              .build();

      // Configure the inspection detectors and minimum likelihood threshold
      InspectConfig inspectConfig =
          InspectConfig.newBuilder()
              .addInfoTypes(InfoType.newBuilder().setName("EMAIL_ADDRESS"))
              .addInfoTypes(InfoType.newBuilder().setName("PERSON_NAME"))
              .setMinLikelihood(Likelihood.POSSIBLE)
              .setIncludeQuote(true)
              .build();

      // Assemble the inspection job configuration
      InspectJobConfig inspectJob =
          InspectJobConfig.newBuilder()
              .setStorageConfig(storageConfig)
              .setInspectConfig(inspectConfig)
              .build();

      CreateDlpJobRequest request =
          CreateDlpJobRequest.newBuilder()
              .setParent(parent)
              .setInspectJob(inspectJob)
              .build();

      DlpJob response = client.createDlpJob(request);
      System.out.println("Created DLP job: " + response.getName());
      System.out.println("Job state: " + response.getState());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateDlpJob request failed for project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END dlp_v2_dlpservice_dlpjob_create]