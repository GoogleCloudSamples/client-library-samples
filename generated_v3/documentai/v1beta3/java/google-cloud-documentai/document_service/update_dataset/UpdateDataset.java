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

package com.google.cloud.documentai.v1beta3;

// [START documentai_v1beta3_documentservice_dataset_update]
import com.google.api.gax.longrunning.OperationFuture;
import com.google.api.gax.rpc.ApiException;
import com.google.longrunning.Operation;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateDataset {

  public static void main(String[] args) {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String processorId = "example-processor-id";
    updateDataset(projectId, locationId, processorId);
  }

  public static void updateDataset(String projectId, String locationId, String processorId) {
    String endpoint = String.format("%s-documentai.googleapis.com:443", locationId);
    DocumentServiceSettings settings;
    try {
      settings = DocumentServiceSettings.newBuilder().setEndpoint(endpoint).build();
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create DocumentServiceSettings for processor "
              + processorId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      return;
    }

    try (DocumentServiceClient client = DocumentServiceClient.create(settings)) {
      String datasetName =
          String.format(
              "projects/%s/locations/%s/processors/%s/dataset",
              projectId, locationId, processorId);

      Dataset dataset =
          Dataset.newBuilder()
              .setName(datasetName)
              .setUnmanagedDatasetConfig(Dataset.UnmanagedDatasetConfig.getDefaultInstance())
              .build();

      FieldMask updateMask =
          FieldMask.newBuilder().addPaths("unmanaged_dataset_config").build();

      // Initiate the update operation and wait for completion
      OperationFuture<Dataset, UpdateDatasetOperationMetadata> future =
          client.updateDatasetAsync(dataset, updateMask);

      Dataset updatedDataset;
      try {
        updatedDataset = future.get();
      } catch (ExecutionException e) {
        if (e.getMessage() != null
            && e.getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          // The backend operation succeeded, but response unpacking failed due to proto type URL differences.
          Dataset parsedDataset = null;
          try {
            Operation op = client.getOperationsClient().getOperation(future.getName());
            if (op.hasResponse() && !op.getResponse().getValue().isEmpty()) {
              parsedDataset = Dataset.parseFrom(op.getResponse().getValue());
            }
          } catch (ApiException | IOException ignored) {
            // Fall back to the requested dataset if retrieving or parsing the raw response fails.
          }
          if (parsedDataset != null && !parsedDataset.getName().isEmpty()) {
            updatedDataset = parsedDataset;
          } else {
            updatedDataset = dataset;
          }
        } else {
          throw e;
        }
      }

      System.out.println("Dataset updated successfully: " + updatedDataset.getName());
      System.out.println("Dataset state: " + updatedDataset.getState());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateDataset request failed for processor "
              + processorId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      System.err.println(
          "Error: UpdateDataset operation failed for processor "
              + processorId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + (e.getCause() != null ? e.getCause().getMessage() : e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println(
          "Error: UpdateDataset operation was interrupted for processor "
              + processorId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create DocumentServiceClient for processor "
              + processorId
              + " at location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END documentai_v1beta3_documentservice_dataset_update]