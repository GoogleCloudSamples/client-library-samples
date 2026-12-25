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

// [START translate_v3_translationservice_import_data]
import com.google.api.gax.longrunning.OperationSnapshot;
import com.google.api.gax.rpc.StatusCode;
import com.google.cloud.translate.v3.DatasetInputConfig;
import com.google.cloud.translate.v3.GcsInputSource;
import com.google.cloud.translate.v3.TranslationServiceClient;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class ImportData {

  public static void main(String[] args)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String datasetId = "example-dataset_id";
    importData(projectId, locationId, datasetId);
  }

  /** Imports sentence pairs from Cloud Storage into a translation dataset. */
  public static void importData(String projectId, String locationId, String datasetId)
      throws IOException, ExecutionException, InterruptedException, TimeoutException {
    try (TranslationServiceClient client = TranslationServiceClient.create()) {
      String dataset =
          String.format("projects/%s/locations/%s/datasets/%s", projectId, locationId, datasetId);

      GcsInputSource gcsInputSource =
          GcsInputSource.newBuilder()
              .setInputUri("gs://cloud-samples-data/translation/en_es.tsv")
              .build();

      DatasetInputConfig.InputFile inputFile =
          DatasetInputConfig.InputFile.newBuilder()
              .setUsage("UNASSIGNED")
              .setGcsSource(gcsInputSource)
              .build();

      DatasetInputConfig inputConfig =
          DatasetInputConfig.newBuilder()
              .addInputFiles(inputFile)
              .build();

      System.out.println("Waiting for the import data operation to complete...");
      OperationSnapshot snapshot =
          client.importDataAsync(dataset, inputConfig).getPollingFuture().get(30, TimeUnit.MINUTES);
      if (snapshot.getErrorCode() != null
          && snapshot.getErrorCode().getCode() != StatusCode.Code.OK) {
        throw new IOException(
            "ImportData operation failed ("
                + snapshot.getErrorCode().getCode()
                + "): "
                + snapshot.getErrorMessage());
      }
      System.out.println("Operation Name: " + snapshot.getName());
      System.out.println("Data imported successfully: " + dataset);
    }
  }
}
// [END translate_v3_translationservice_import_data]