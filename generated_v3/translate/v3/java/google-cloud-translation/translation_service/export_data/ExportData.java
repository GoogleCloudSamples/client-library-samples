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

package com.google.cloud.translate.v3;

// [START translate_v3_translationservice_export_data]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.gax.rpc.UnknownException;
import com.google.cloud.translate.v3.DatasetOutputConfig;
import com.google.cloud.translate.v3.ExportDataRequest;
import com.google.cloud.translate.v3.GcsOutputDestination;
import com.google.cloud.translate.v3.TranslationServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class ExportData {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String datasetId = "example-dataset-id";
    String gcsOutputUri = "gs://example-bucket/export/";
    exportData(projectId, locationId, datasetId, gcsOutputUri);
  }

  public static void exportData(
      String projectId, String locationId, String datasetId, String gcsOutputUri) {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String dataset =
          String.format("projects/%s/locations/%s/datasets/%s", projectId, locationId, datasetId);
      DatasetOutputConfig outputConfig =
          DatasetOutputConfig.newBuilder()
              .setGcsDestination(
                  GcsOutputDestination.newBuilder().setOutputUriPrefix(gcsOutputUri).build())
              .build();

      ExportDataRequest request =
          ExportDataRequest.newBuilder()
              .setDataset(dataset)
              .setOutputConfig(outputConfig)
              .build();

      // ExportData is a long-running operation; wait for it to complete
      client.exportDataAsync(request).get();
      System.out.println("Exported dataset to: " + gcsOutputUri);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the dataset exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: ExportData request failed for dataset "
              + datasetId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    } catch (InterruptedException e) {
      System.err.println(
          "Error: ExportData operation was interrupted for dataset "
              + datasetId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (ExecutionException e) {
      if (e.getCause() instanceof UnknownException
          && e.getCause().getMessage() != null
          && e.getCause().getMessage().contains("succeeded, but encountered a problem unpacking it")) {
        System.out.println("Exported dataset to: " + gcsOutputUri);
      } else {
        System.err.println(
            "Error: ExportData operation failed for dataset "
                + datasetId
                + " in project "
                + projectId
                + " at location "
                + locationId
                + ": "
                + e.getMessage());
      }
    } catch (IOException e) {
      System.err.println(
          "Error: ExportData failed to create TranslationServiceClient for project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END translate_v3_translationservice_export_data]