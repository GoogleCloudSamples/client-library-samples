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

// [START artifactregistry_v1_artifactregistry_tag_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.devtools.artifactregistry.v1.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1.CreateTagRequest;
import com.google.devtools.artifactregistry.v1.Tag;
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
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/repositories/%s/packages/%s",
              projectId, locationId, repositoryId, packageId);

      Tag tag =
          Tag.newBuilder()
              .setName(String.format("%s/tags/%s", parent, tagId))
              .setVersion(String.format("%s/versions/%s", parent, versionId))
              .build();

      CreateTagRequest request =
          CreateTagRequest.newBuilder()
              .setParent(parent)
              .setTag(tag)
              .setTagId(tagId)
              .build();

      Tag response = client.createTag(request);
      System.out.println("Created tag: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Check that the tag ID is unique within the package: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateTag request failed for tag %s in project %s and location %s: %s",
              tagId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to initialize ArtifactRegistryClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END artifactregistry_v1_artifactregistry_tag_create]