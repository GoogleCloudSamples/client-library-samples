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

package com.google.cloud.cloudbuild.v1;

// [START cloudbuild_v1_cloudbuild_build_get]
import com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient;
import com.google.cloudbuild.v1.Build;
import com.google.cloudbuild.v1.GetBuildRequest;
import java.io.IOException;

public class GetBuild {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String buildId = "example-build-id";
    getBuild(projectId, buildId);
  }

  public static void getBuild(String projectId, String buildId) throws IOException {
    // Initialize client that will be closed when the block exits.
    try (CloudBuildClient client = CloudBuildClient.create()) {
      GetBuildRequest request =
          GetBuildRequest.newBuilder()
              .setProjectId(projectId)
              .setId(buildId)
              .build();

      Build build = client.getBuild(request);

      System.out.println("Build ID: " + build.getId());
      System.out.println("Status: " + build.getStatus());
      System.out.println("Log URL: " + build.getLogUrl());
    }
  }
}
// [END cloudbuild_v1_cloudbuild_build_get]