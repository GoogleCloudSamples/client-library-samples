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

package com.google.devtools.artifactregistry.v1beta2;

// [START artifactregistry_v1beta2_artifactregistry_tag_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.devtools.artifactregistry.v1beta2.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1beta2.Tag;
import com.google.protobuf.FieldMask;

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
      // Construct the resource paths for the tag and the target version.
      String tagName =
          String.format(
              "projects/%s/locations/%s/repositories/%s/packages/%s/tags/%s",
              projectId, locationId, repositoryId, packageId, tagId);
      String versionName =
          String.format(
              "projects/%s/locations/%s/repositories/%s/packages/%s/versions/%s",
              projectId, locationId, repositoryId, packageId, versionId);

      Tag tag = Tag.newBuilder().setName(tagName).setVersion(versionName).build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("version").build();

      Tag response = client.updateTag(tag, updateMask);
      System.out.println("Updated tag: " + response.getName());
      System.out.println("Tag points to version: " + response.getVersion());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the tag and target version exist and the IDs are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateTag request failed for tag "
              + tagId
              + " in repository "
              + repositoryId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END artifactregistry_v1beta2_artifactregistry_tag_update]