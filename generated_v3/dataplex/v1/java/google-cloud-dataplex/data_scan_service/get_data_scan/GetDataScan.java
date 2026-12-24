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

// [START dataplex_v1_datascanservice_datascan_get]
import com.google.cloud.dataplex.v1.DataScan;
import com.google.cloud.dataplex.v1.DataScanName;
import com.google.cloud.dataplex.v1.DataScanServiceClient;
import java.io.IOException;

public class GetDataScan {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dataScanId = "example-data-scan-id";
    getDataScan(projectId, locationId, dataScanId);
  }

  public static void getDataScan(String projectId, String locationId, String dataScanId)
      throws Exception {
    try (DataScanServiceClient client = DataScanServiceClient.create()) {
      String name = DataScanName.of(projectId, locationId, dataScanId).toString();
      DataScan response = client.getDataScan(name);
      System.out.println("Retrieved data scan: " + response.getName());
      System.out.println("Data scan state: " + response.getState());
    }
  }
}
// [END dataplex_v1_datascanservice_datascan_get]