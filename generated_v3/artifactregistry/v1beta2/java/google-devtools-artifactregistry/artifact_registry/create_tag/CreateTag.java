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

// [START artifactregistry_v1beta2_artifactregistry_tag_create]
import com.google.api.gax.rpc.ApiException;
import com.google.devtools.artifactregistry.v1beta2.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1beta2.CreateTagRequest;
import com.google.devtools.artifactregistry.v1beta2.Tag;
import java.io.IOException;

public class CreateTag {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String packageId = "example-package-id";
    String tagId = "example-tag-id";
    String versionId = "example-version-id";
    createTag(projectId, locationId, repositoryId, packageId, tagId, versionId);
  }

  public static void createTag(
      String projectId,
      String locationId,
      String repositoryId,
      String packageId,
      String tagId,
      String versionId)
      throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/repositories/%s/packages/%s",
              projectId, locationId, repositoryId, packageId);
      String versionName =
          String.format(
              "projects/%s/locations/%s/repositories/%s/packages/%s/versions/%s",
              projectId, locationId, repositoryId, packageId, versionId);

      Tag tag = Tag.newBuilder().setVersion(versionName).build();

      CreateTagRequest request =
          CreateTagRequest.newBuilder()
              .setParent(parent)
              .setTagId(tagId)
              .setTag(tag)
              .build();

      Tag createdTag = client.createTag(request);
      System.out.println("Created tag: " + createdTag.getName());
      System.out.println("Points to version: " + createdTag.getVersion());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateTag request failed for tag %s on package %s in repository %s (project: %s, location: %s): %s",
              tagId, packageId, repositoryId, projectId, locationId, e.getMessage()));
    }
  }
}
// [END artifactregistry_v1beta2_artifactregistry_tag_create]