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

package com.google.cloud.bigquery.biglake.v1alpha1;

// [START biglake_v1alpha1_metastoreservice_catalog_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.bigquery.biglake.v1alpha1.Catalog;
import com.google.cloud.bigquery.biglake.v1alpha1.CatalogName;
import com.google.cloud.bigquery.biglake.v1alpha1.MetastoreServiceClient;

public class DeleteCatalog {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location_id";
    String catalogId = "example-catalog_id";
    String projectId = "example-project_id";
    deleteCatalog(locationId, catalogId, projectId);
  }

  public static void deleteCatalog(String locationId, String catalogId, String projectId)
      throws Exception {
    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      String name = CatalogName.of(projectId, locationId, catalogId).toString();
      Catalog response = client.deleteCatalog(name);
      System.out.println("Deleted catalog: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: DeleteCatalog request failed for catalog "
              + catalogId
              + " in project "
              + projectId
              + " and location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END biglake_v1alpha1_metastoreservice_catalog_delete]