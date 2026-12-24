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

package com.google.cloud.dataform.v1;

// [START dataform_v1_dataform_releaseconfig_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataform.v1.DataformClient;
import com.google.cloud.dataform.v1.GetReleaseConfigRequest;
import com.google.cloud.dataform.v1.ReleaseConfig;
import com.google.cloud.dataform.v1.ReleaseConfigName;
import java.io.IOException;

public class GetReleaseConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String repositoryId = "example-repository-id";
    String releaseConfigId = "example-release-config-id";
    getReleaseConfig(projectId, locationId, repositoryId, releaseConfigId);
  }

  public static void getReleaseConfig(
      String projectId, String locationId, String repositoryId, String releaseConfigId)
      throws Exception {
    try (DataformClient client = DataformClient.create()) {
      String name =
          ReleaseConfigName.of(projectId, locationId, repositoryId, releaseConfigId).toString();

      GetReleaseConfigRequest request =
          GetReleaseConfigRequest.newBuilder().setName(name).build();

      ReleaseConfig response = client.getReleaseConfig(request);

      System.out.println("Release config: " + response.getName());
      System.out.println("Git commitish: " + response.getGitCommitish());
      System.out.println("Cron schedule: " + response.getCronSchedule());
      System.out.println("Time zone: " + response.getTimeZone());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the release configuration exists and the ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetReleaseConfig request failed for release config "
              + releaseConfigId
              + " in repository "
              + repositoryId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize Dataform client for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataform_v1_dataform_releaseconfig_get]