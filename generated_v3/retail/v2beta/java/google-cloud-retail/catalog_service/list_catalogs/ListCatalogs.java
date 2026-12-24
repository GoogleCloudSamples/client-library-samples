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

package com.google.cloud.retail.v2beta;

// [START retail_v2beta_catalogservice_catalogs_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2beta.Catalog;
import com.google.cloud.retail.v2beta.CatalogServiceClient;
import com.google.cloud.retail.v2beta.ListCatalogsRequest;
import java.io.IOException;

public class ListCatalogs {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    listCatalogs(projectId, locationId);
  }

  public static void listCatalogs(String projectId, String locationId) throws Exception {
    // Initialize the client once and reuse across requests to conserve resources.
    try (CatalogServiceClient client = CatalogServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      ListCatalogsRequest request = ListCatalogsRequest.newBuilder()
          .setParent(parent)
          .build();

      for (Catalog catalog : client.listCatalogs(request).iterateAll()) {
        System.out.println("Catalog: " + catalog.getName());
        System.out.println("Display name: " + catalog.getDisplayName());
      }
    } catch (ApiException e) {
      System.err.println("Error: ListCatalogs request failed for location " + locationId
          + " in project " + projectId + ": " + e.getMessage());
    }
  }
}
// [END retail_v2beta_catalogservice_catalogs_list]