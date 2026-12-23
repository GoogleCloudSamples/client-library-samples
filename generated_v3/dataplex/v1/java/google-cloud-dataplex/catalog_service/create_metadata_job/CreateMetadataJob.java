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

package com.google.cloud.dataplex.v1;

// [START dataplex_v1_catalogservice_metadatajob_create]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataplex.v1.CatalogServiceClient;
import com.google.cloud.dataplex.v1.MetadataJob;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class CreateMetadataJob {

  public static void main(String[] args) throws Exception {
    // Provide the Google Cloud location where the metadata job runs.
    String locationId = "us-central1";
    // Provide an identifier for the metadata job using lowercase letters, numbers, and hyphens.
    String metadataJobId = "example-metadata-job";
    // Provide a Cloud Storage URI ending in '/' to receive the exported metadata.
    String gcsOutputUri = "gs://example-bucket/export/";
    // Provide the Google Cloud project ID.
    String projectId = "example-project-id";

    createMetadataJob(locationId, metadataJobId, gcsOutputUri, projectId);
  }

  public static void createMetadataJob(
      String locationId, String metadataJobId, String gcsOutputUri, String projectId)
      throws Exception {
    // Initialize client with Application Default Credentials.
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);

      // Define export scope and destination specification.
      MetadataJob.ExportJobSpec.Builder exportSpecBuilder =
          MetadataJob.ExportJobSpec.newBuilder().setOutputPath(gcsOutputUri);
      exportSpecBuilder.getScopeBuilder().addProjects(String.format("projects/%s", projectId));
      MetadataJob.ExportJobSpec exportSpec = exportSpecBuilder.build();

      MetadataJob metadataJob =
          MetadataJob.newBuilder()
              .setType(MetadataJob.Type.EXPORT)
              .setExportSpec(exportSpec)
              .build();

      // Submit the metadata job request and wait for the long-running operation to complete.
      MetadataJob response =
          client.createMetadataJobAsync(parent, metadataJob, metadataJobId).get();

      System.out.println("Metadata job created successfully: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateMetadataJob request failed for metadata job "
              + metadataJobId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataplex_v1_catalogservice_metadatajob_create]