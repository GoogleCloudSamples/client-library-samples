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

package com.google.devtools.cloudprofiler.v2;

// [START cloudprofiler_v2_profilerservice_profile_create]
import com.google.api.gax.rpc.ApiException;
import java.io.IOException;
import java.util.Arrays;

public class CreateProfile {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    createProfile(projectId);
  }

  public static void createProfile(String projectId) throws Exception {
    try (ProfilerServiceClient client = ProfilerServiceClient.create()) {
      Deployment deployment =
          Deployment.newBuilder()
              .setProjectId(projectId)
              .setTarget("example-service")
              .putLabels("language", "go")
              .build();

      ProfileType[] profileType = new ProfileType[] {ProfileType.CPU};

      CreateProfileRequest request =
          CreateProfileRequest.newBuilder()
              .setParent("projects/" + projectId)
              .setDeployment(deployment)
              .addAllProfileType(Arrays.asList(profileType))
              .build();

      Profile profile = client.createProfile(request);
      System.out.println("Created profile: " + profile.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateProfile request failed for project " + projectId + ": " + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize ProfilerServiceClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END cloudprofiler_v2_profilerservice_profile_create]