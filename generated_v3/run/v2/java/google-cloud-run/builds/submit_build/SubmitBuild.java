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

package com.google.cloud.run.v2;

// [START run_v2_builds_submit_build]
import com.google.cloud.run.v2.BuildsClient;
import com.google.cloud.run.v2.StorageSource;
import com.google.cloud.run.v2.SubmitBuildRequest;
import com.google.cloud.run.v2.SubmitBuildResponse;

public class SubmitBuild {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    submitBuild(projectId, locationId);
  }

  public static void submitBuild(String projectId, String locationId) throws Exception {
    try (BuildsClient client = BuildsClient.create()) {
      String imageUri =
          String.format(
              "%s-docker.pkg.dev/%s/example-repo/example-image:latest", locationId, projectId);
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      StorageSource storageSource =
          StorageSource.newBuilder()
              .setBucket(String.format("%s-run-build-source", projectId))
              .setObject("source.tar.gz")
              .build();
      SubmitBuildRequest.DockerBuild dockerBuild =
          SubmitBuildRequest.DockerBuild.newBuilder().build();

      SubmitBuildRequest request =
          SubmitBuildRequest.newBuilder()
              .setParent(parent)
              .setImageUri(imageUri)
              .setStorageSource(storageSource)
              .setDockerBuild(dockerBuild)
              .build();

      SubmitBuildResponse response = client.submitBuild(request);

      System.out.println("Build submitted: " + response.getBuildOperation().getName());
      System.out.println("Base image URI: " + response.getBaseImageUri());
    }
  }
}
// [END run_v2_builds_submit_build]