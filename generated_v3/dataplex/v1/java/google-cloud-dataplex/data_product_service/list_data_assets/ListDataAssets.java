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

// [START dataplex_v1_dataproductservice_dataassets_list]
import com.google.cloud.dataplex.v1.DataAsset;
import com.google.cloud.dataplex.v1.DataProductServiceClient;
import com.google.cloud.dataplex.v1.DataProductServiceSettings;

public class ListDataAssets {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String dataProductId = "example-data_product_id";
    String projectId = "example-project_id";
    listDataAssets(locationId, dataProductId, projectId);
  }

  /** Lists data assets belonging to a Dataplex data product. */
  public static void listDataAssets(String locationId, String dataProductId, String projectId)
      throws Exception {
    DataProductServiceSettings settings = DataProductServiceSettings.newHttpJsonBuilder().build();
    try (DataProductServiceClient client = DataProductServiceClient.create(settings)) {
      String parent =
          String.format(
              "projects/%s/locations/%s/dataProducts/%s", projectId, locationId, dataProductId);

      for (DataAsset dataAsset : client.listDataAssets(parent).iterateAll()) {
        System.out.println("Create time: " + dataAsset.getCreateTime());
        System.out.println("Name: " + dataAsset.getName());
        System.out.println("Resource: " + dataAsset.getResource());
        System.out.println("UID: " + dataAsset.getUid());
      }
    }
  }
}
// [END dataplex_v1_dataproductservice_dataassets_list]