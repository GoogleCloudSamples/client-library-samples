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

// [START dataplex_v1_datascanservice_datascanjob_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.dataplex.v1.DataScanJob;
import com.google.cloud.dataplex.v1.DataScanServiceClient;
import com.google.cloud.dataplex.v1.GetDataScanJobRequest;
import java.io.IOException;

public class GetDataScanJob {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "us-central1";
    String dataScanId = "example-data-scan-id";
    String dataScanJobId = "example-data-scan-job-id";
    getDataScanJob(projectId, locationId, dataScanId, dataScanJobId);
  }

  public static void getDataScanJob(
      String projectId, String locationId, String dataScanId, String dataScanJobId)
      throws Exception {
    try (DataScanServiceClient client = DataScanServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/dataScans/%s/jobs/%s",
              projectId, locationId, dataScanId, dataScanJobId);

      GetDataScanJobRequest request =
          GetDataScanJobRequest.newBuilder()
              .setName(name)
              .setView(GetDataScanJobRequest.DataScanJobView.FULL)
              .build();

      DataScanJob job = client.getDataScanJob(request);
      System.out.println("Data scan job retrieved: " + job.getName());
      System.out.println("Data scan job state: " + job.getState());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: GetDataScanJob request failed for job "
              + dataScanJobId
              + " under data scan "
              + dataScanId
              + " in location "
              + locationId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println("Error: Failed to create DataScanServiceClient: " + e.getMessage());
    }
  }
}
// [END dataplex_v1_datascanservice_datascanjob_get]