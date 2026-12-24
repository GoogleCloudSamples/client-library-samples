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

// [START cloudbuild_v1_cloudbuild_retry_build]
import com.google.cloud.devtools.cloudbuild.v1.CloudBuildClient;
import com.google.cloudbuild.v1.Build;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class RetryBuild {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String buildId = "example-build-id";
    retryBuild(projectId, buildId);
  }

  public static void retryBuild(String projectId, String buildId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (CloudBuildClient client = CloudBuildClient.create()) {
      // Retry the specified build and wait for the long-running operation to complete.
      Build retriedBuild = client.retryBuildAsync(projectId, buildId).get(5, TimeUnit.MINUTES);

      System.out.println("Retried build ID: " + retriedBuild.getId());
      System.out.println("Build status: " + retriedBuild.getStatus());
    }
  }
}
// [END cloudbuild_v1_cloudbuild_retry_build]