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

// [START dataplex_v1_datascanservice_datascan_update]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataplex.v1.DataScan;
import com.google.cloud.dataplex.v1.DataScanName;
import com.google.cloud.dataplex.v1.DataScanServiceClient;
import com.google.cloud.dataplex.v1.GetDataScanRequest;
import com.google.protobuf.FieldMask;
import java.io.IOException;
import java.util.concurrent.ExecutionException;

public class UpdateDataScan {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataScanId = "example-data-scan-id";
    updateDataScan(projectId, locationId, dataScanId);
  }

  public static void updateDataScan(String projectId, String locationId, String dataScanId)
      throws Exception {
    try (DataScanServiceClient client = DataScanServiceClient.create()) {
      // Retrieve the existing data scan with FULL view to retain required scan specs
      GetDataScanRequest getRequest =
          GetDataScanRequest.newBuilder()
              .setName(DataScanName.of(projectId, locationId, dataScanId).toString())
              .setView(GetDataScanRequest.DataScanView.FULL)
              .build();
      DataScan existingScan = client.getDataScan(getRequest);

      DataScan dataScan =
          existingScan.toBuilder()
              .setName(DataScanName.of(projectId, locationId, dataScanId).toString())
              .setDescription("Updated data scan description")
              .build();
      FieldMask updateMask = FieldMask.newBuilder().addPaths("description").build();

      // Initiate the long-running update operation and wait for completion
      DataScan response = client.updateDataScanAsync(dataScan, updateMask).get();
      System.out.println("Data scan updated successfully: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateDataScan request failed for data scan "
              + dataScanId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (ExecutionException e) {
      Throwable cause = e.getCause();
      if (cause instanceof NotFoundException) {
        System.err.println(
            "Error: Check that the resource exists and the ID is correct: " + cause.getMessage());
      } else if (cause instanceof ApiException) {
        System.err.println(
            "Error: UpdateDataScan request failed for data scan "
                + dataScanId
                + " in location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + cause.getMessage());
      } else {
        System.err.println(
            "Error: UpdateDataScan operation failed for data scan "
                + dataScanId
                + " in location "
                + locationId
                + " in project "
                + projectId
                + ": "
                + (cause != null ? cause.getMessage() : e.getMessage()));
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      System.err.println(
          "Error: UpdateDataScan operation was interrupted for data scan "
              + dataScanId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create DataScanServiceClient for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END dataplex_v1_datascanservice_datascan_update]