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

package com.google.cloud.dataform.v1beta1;

// [START dataform_v1beta1_dataform_releaseconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataform.v1beta1.DataformClient;
import com.google.cloud.dataform.v1beta1.ReleaseConfig;
import com.google.cloud.dataform.v1beta1.ReleaseConfigName;
import com.google.protobuf.FieldMask;

public class UpdateReleaseConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String releaseConfigId = "example-release-config-id";
    updateReleaseConfig(projectId, locationId, repositoryId, releaseConfigId);
  }

  public static void updateReleaseConfig(
      String projectId, String locationId, String repositoryId, String releaseConfigId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      ReleaseConfig releaseConfig =
          ReleaseConfig.newBuilder()
              .setName(
                  ReleaseConfigName.of(projectId, locationId, repositoryId, releaseConfigId)
                      .toString())
              // The API requires git_commitish to be present in the ReleaseConfig request payload.
              .setGitCommitish("main")
              .setDisabled(true)
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("disabled").build();

      ReleaseConfig response = client.updateReleaseConfig(releaseConfig, updateMask);
      System.out.println("Updated release config: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateReleaseConfig failed for release config "
              + releaseConfigId
              + " in repository "
              + repositoryId
              + ", location "
              + locationId
              + ", project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataform_v1beta1_dataform_releaseconfig_update]