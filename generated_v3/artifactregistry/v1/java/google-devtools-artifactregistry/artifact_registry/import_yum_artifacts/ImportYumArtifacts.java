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

// [START artifactregistry_v1_artifactregistry_import_yum_artifacts]
import com.google.api.gax.rpc.ApiException;
import com.google.devtools.artifactregistry.v1.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1.ImportYumArtifactsGcsSource;
import com.google.devtools.artifactregistry.v1.ImportYumArtifactsRequest;
import com.google.devtools.artifactregistry.v1.ImportYumArtifactsResponse;
import com.google.devtools.artifactregistry.v1.RepositoryName;
import com.google.devtools.artifactregistry.v1.YumArtifact;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ImportYumArtifacts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String gcsInputUri = "gs://example-bucket/example-package.rpm";
    importYumArtifacts(projectId, locationId, repositoryId, gcsInputUri);
  }

  public static void importYumArtifacts(
      String projectId, String locationId, String repositoryId, String gcsInputUri)
      throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      ImportYumArtifactsGcsSource gcsSource =
          ImportYumArtifactsGcsSource.newBuilder()
              .addUris(gcsInputUri)
              .setUseWildcards(false)
              .build();

      String parent = RepositoryName.of(projectId, locationId, repositoryId).toString();
      ImportYumArtifactsRequest request =
          ImportYumArtifactsRequest.newBuilder()
              .setParent(parent)
              .setGcsSource(gcsSource)
              .build();

      ImportYumArtifactsResponse response = client.importYumArtifactsAsync(request).get();
      System.out.println("Imported Yum artifacts successfully:");
      for (YumArtifact artifact : response.getYumArtifactsList()) {
        System.out.println("Artifact: " + artifact.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ImportYumArtifacts request failed for repository "
              + repositoryId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (InterruptedException | ExecutionException e) {
      System.err.println(
          "Error: ImportYumArtifacts operation failed for repository "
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
// [END artifactregistry_v1_artifactregistry_import_yum_artifacts]