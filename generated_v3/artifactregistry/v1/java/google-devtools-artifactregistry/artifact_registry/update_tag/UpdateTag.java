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

// [START artifactregistry_v1_artifactregistry_tag_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.devtools.artifactregistry.v1.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1.Tag;
import com.google.devtools.artifactregistry.v1.TagName;
import com.google.devtools.artifactregistry.v1.VersionName;
import com.google.protobuf.FieldMask;
import java.io.IOException;

public class UpdateTag {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String packageId = "example-package_id";
    String tagId = "example-tag_id";
    String versionId = "example-version_id";
    updateTag(projectId, locationId, repositoryId, packageId, tagId, versionId);
  }

  public static void updateTag(
      String projectId,
      String locationId,
      String repositoryId,
      String packageId,
      String tagId,
      String versionId)
      throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      Tag tag =
          Tag.newBuilder()
              .setName(
                  TagName.of(projectId, locationId, repositoryId, packageId, tagId).toString())
              .setVersion(
                  VersionName.of(projectId, locationId, repositoryId, packageId, versionId)
                      .toString())
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("version").build();

      Tag response = client.updateTag(tag, updateMask);
      System.out.println("Updated tag: " + response.getName());
      System.out.println("Referenced version: " + response.getVersion());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the tag and version exist and the IDs are correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: UpdateTag request failed for tag %s in location %s and project %s: %s",
              tagId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END artifactregistry_v1_artifactregistry_tag_update]