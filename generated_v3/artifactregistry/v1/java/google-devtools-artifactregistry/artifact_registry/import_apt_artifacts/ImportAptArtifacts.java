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

// [START artifactregistry_v1_artifactregistry_import_apt_artifacts]
import com.google.api.gax.rpc.ApiException;
import com.google.devtools.artifactregistry.v1.AptArtifact;
import com.google.devtools.artifactregistry.v1.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1.ImportAptArtifactsGcsSource;
import com.google.devtools.artifactregistry.v1.ImportAptArtifactsRequest;
import com.google.devtools.artifactregistry.v1.ImportAptArtifactsResponse;
import com.google.devtools.artifactregistry.v1.RepositoryName;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ImportAptArtifacts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String gcsInputUri = "gs://example-bucket/example-package.deb";
    importAptArtifacts(projectId, locationId, repositoryId, gcsInputUri);
  }

  public static void importAptArtifacts(
      String projectId, String locationId, String repositoryId, String gcsInputUri)
      throws Exception {
    // Construct the repository resource identifier.
    String parent = RepositoryName.of(projectId, locationId, repositoryId).toString();

    // Configure the Cloud Storage source containing the Debian package.
    ImportAptArtifactsGcsSource gcsSource =
        ImportAptArtifactsGcsSource.newBuilder()
            .addUris(gcsInputUri)
            .setUseWildcards(false)
            .build();

    ImportAptArtifactsRequest request =
        ImportAptArtifactsRequest.newBuilder()
            .setParent(parent)
            .setGcsSource(gcsSource)
            .build();

    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      ImportAptArtifactsResponse response = client.importAptArtifactsAsync(request).get();
      System.out.println("Imported APT artifacts count: " + response.getAptArtifactsCount());
      for (AptArtifact artifact : response.getAptArtifactsList()) {
        System.out.println("Imported artifact: " + artifact.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ImportAptArtifacts request failed for repository "
              + repositoryId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: ImportAptArtifacts operation interrupted for repository "
              + repositoryId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      System.err.println(
          "Error: ImportAptArtifacts operation execution failed for repository "
              + repositoryId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to initialize ArtifactRegistryClient: " + e.getMessage());
    }
  }
}
// [END artifactregistry_v1_artifactregistry_import_apt_artifacts]