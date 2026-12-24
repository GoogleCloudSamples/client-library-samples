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

// [START dataplex_v1_datascanservice_datascanjobs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.dataplex.v1.DataScanJob;
import com.google.cloud.dataplex.v1.DataScanServiceClient;
import com.google.cloud.dataplex.v1.ListDataScanJobsRequest;
import java.io.IOException;

public class ListDataScanJobs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String dataScanId = "example-data_scan_id";
    listDataScanJobs(projectId, locationId, dataScanId);
  }

  public static void listDataScanJobs(String projectId, String locationId, String dataScanId)
      throws Exception {
    try (DataScanServiceClient client = DataScanServiceClient.create()) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataScans/%s", projectId, locationId, dataScanId);

      ListDataScanJobsRequest request =
          ListDataScanJobsRequest.newBuilder().setParent(parent).build();

      for (DataScanJob job : client.listDataScanJobs(request).iterateAll()) {
        System.out.println("Data scan job name: " + job.getName());
        System.out.println("Data scan job state: " + job.getState());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListDataScanJobs request failed for data scan %s in location %s and project %s: %s",
              dataScanId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Client creation failed for project %s: %s", projectId, e.getMessage()));
    }
  }
}
// [END dataplex_v1_datascanservice_datascanjobs_list]