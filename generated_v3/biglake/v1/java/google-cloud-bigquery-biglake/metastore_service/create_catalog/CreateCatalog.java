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

package com.google.cloud.bigquery.biglake.v1;

// [START biglake_v1_metastoreservice_catalog_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import java.io.IOException;

public class CreateCatalog {

  public static void main(String[] args) throws Exception {
    String locationId = "example-location-id";
    String catalogId = "example-catalog-id";
    String projectId = "example-project-id";
    createCatalog(locationId, catalogId, projectId);
  }

  public static void createCatalog(String locationId, String catalogId, String projectId)
      throws Exception {
    try (MetastoreServiceClient client = MetastoreServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      // Catalog metadata fields such as name and timestamps are output-only.
      Catalog catalog = Catalog.newBuilder().build();

      Catalog createdCatalog = client.createCatalog(parent, catalog, catalogId);
      System.out.println("Created catalog: " + createdCatalog.getName());
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Verify the ID is unique and try again: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateCatalog request failed for catalog "
              + catalogId
              + " in project "
              + projectId
              + " at location "
              + locationId
              + ": "
              + e.getMessage());
    }
  }
}
// [END biglake_v1_metastoreservice_catalog_create]