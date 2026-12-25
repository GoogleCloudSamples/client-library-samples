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

// [START artifactregistry_v1_artifactregistry_dockerimage_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.devtools.artifactregistry.v1.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1.DockerImage;
import com.google.devtools.artifactregistry.v1.GetDockerImageRequest;

public class GetDockerImage {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String dockerImageId = "example-docker_image_id";
    getDockerImage(projectId, locationId, repositoryId, dockerImageId);
  }

  public static void getDockerImage(
      String projectId, String locationId, String repositoryId, String dockerImageId)
      throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/repositories/%s/dockerImages/%s",
              projectId, locationId, repositoryId, dockerImageId);

      GetDockerImageRequest request = GetDockerImageRequest.newBuilder().setName(name).build();
      DockerImage response = client.getDockerImage(request);

      System.out.println("Retrieved Docker image: " + response.getName());
      System.out.println("URI: " + response.getUri());
      System.out.println("Media type: " + response.getMediaType());
      System.out.println("Image size (bytes): " + response.getImageSizeBytes());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the Docker image exists and the identifier is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetDockerImage request failed for Docker image %s in repository %s, location %s, project %s: %s",
              dockerImageId, repositoryId, locationId, projectId, e.getMessage()));
    }
  }
}
// [END artifactregistry_v1_artifactregistry_dockerimage_get]