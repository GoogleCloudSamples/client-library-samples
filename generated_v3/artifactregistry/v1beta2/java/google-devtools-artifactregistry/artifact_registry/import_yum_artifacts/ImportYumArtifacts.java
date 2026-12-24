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

// [START artifactregistry_v1beta2_artifactregistry_import_yum_artifacts]
import com.google.api.gax.rpc.ApiException;
import com.google.devtools.artifactregistry.v1beta2.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1beta2.ImportYumArtifactsGcsSource;
import com.google.devtools.artifactregistry.v1beta2.ImportYumArtifactsRequest;
import com.google.devtools.artifactregistry.v1beta2.ImportYumArtifactsResponse;
import com.google.devtools.artifactregistry.v1beta2.RepositoryName;
import com.google.devtools.artifactregistry.v1beta2.YumArtifact;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ImportYumArtifacts {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String repositoryId = "example-repository-id";
    String gcsInputUri = "example-gcs-input-uri";
    importYumArtifacts(projectId, locationId, repositoryId, gcsInputUri);
  }

  public static void importYumArtifacts(
      String projectId, String locationId, String repositoryId, String gcsInputUri)
      throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String parent = RepositoryName.of(projectId, locationId, repositoryId).toString();
      ImportYumArtifactsGcsSource gcsSource =
          ImportYumArtifactsGcsSource.newBuilder()
              .addUris(gcsInputUri)
              .setUseWildcards(false)
              .build();

      ImportYumArtifactsRequest request =
          ImportYumArtifactsRequest.newBuilder()
              .setParent(parent)
              .setGcsSource(gcsSource)
              .build();

      // Initiate the long-running operation and block until completed
      ImportYumArtifactsResponse response = client.importYumArtifactsAsync(request).get();

      for (YumArtifact yumArtifact : response.getYumArtifactsList()) {
        System.out.println("Imported Yum artifact: " + yumArtifact.getName());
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
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: Operation was interrupted while waiting for import to complete: "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: Import operation execution failed for repository "
              + repositoryId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize ArtifactRegistryClient: " + e.getMessage());
    }
  }
}
// [END artifactregistry_v1beta2_artifactregistry_import_yum_artifacts]