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

package com.google.devtools.artifactregistry.v1;

// [START artifactregistry_v1_artifactregistry_projectsettings_update]
import com.google.api.gax.rpc.ApiException;
import com.google.devtools.artifactregistry.v1.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1.ProjectSettings;
import com.google.protobuf.FieldMask;

public class UpdateProjectSettings {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    updateProjectSettings(projectId);
  }

  public static void updateProjectSettings(String projectId) throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      ProjectSettings projectSettings =
          ProjectSettings.newBuilder()
              .setName("projects/" + projectId + "/projectSettings")
              .setLegacyRedirectionState(
                  ProjectSettings.RedirectionState.REDIRECTION_FROM_GCR_IO_ENABLED)
              .build();
      FieldMask updateMask =
          FieldMask.newBuilder().addPaths("legacy_redirection_state").build();

      ProjectSettings response = client.updateProjectSettings(projectSettings, updateMask);
      System.out.println("Updated project settings: " + response.getName());
      System.out.println("Legacy redirection state: " + response.getLegacyRedirectionState());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateProjectSettings request failed for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END artifactregistry_v1_artifactregistry_projectsettings_update]